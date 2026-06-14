package com.emarket.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.dto.CreateOrderRequest;
import com.emarket.entity.Order;
import com.emarket.entity.OrderItem;
import com.emarket.entity.Product;
import com.emarket.exception.BusinessException;
import com.emarket.mapper.OrderItemMapper;
import com.emarket.mapper.OrderMapper;
import com.emarket.mapper.ProductMapper;
import com.emarket.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单服务实现类
 *
 * 核心业务流程 create():
 *   1. 遍历订单项, 校验商品存在性和库存充足性
 *   2. 计算每项价格 (优先使用未过期的促销价)
 *   3. 累加订单总金额
 *   4. 生成唯一订单编号 (16位 UUID 大写)
 *   5. 保存订单主表
 *   6. 保存每条订单项 (冗余存储商品名、单价)
 *   7. 扣减商品库存
 *
 * 全部操作在 @Transactional 事务中执行, 确保数据一致性
 */
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final ProductMapper productMapper;

    /** 构造器注入三个 Mapper */
    public OrderServiceImpl(OrderMapper orderMapper, OrderItemMapper orderItemMapper, ProductMapper productMapper) {
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
        this.productMapper = productMapper;
    }

    /**
     * 创建订单 (核心业务)
     *
     * 事务操作流程:
     *   - 校验所有商品是否存在
     *   - 校验库存是否充足
     *   - 活动价逻辑: 当促销价存在且促销未过期时, 使用促销价; 否则用原价
     *   - 生成订单编号 (16位大写UUID)
     *   - insert order 主表 → insert order_item 明细表 → 扣减 product.stock
     *
     * @param userId  下单用户ID
     * @param request 包含订单项列表的请求
     * @return 保存后的订单对象
     */
    @Override
    @Transactional
    public Order create(Long userId, CreateOrderRequest request) {
        // ====== 第一遍遍历: 校验 + 计算总价 ======
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CreateOrderRequest.OrderItemDTO item : request.getItems()) {
            Product product = productMapper.selectById(item.getProductId());
            if (product == null) {
                throw new BusinessException(404, "商品不存在: " + item.getProductId());
            }
            if (product.getStock() < item.getQuantity()) {
                throw new BusinessException(400, "商品库存不足: " + product.getName());
            }
            // 价格计算: 促销价存在且未过期 → 用促销价, 否则用原价
            BigDecimal price = product.getPromotionPrice() != null
                    && product.getPromotionEndTime() != null
                    && product.getPromotionEndTime().isAfter(LocalDateTime.now())
                    ? product.getPromotionPrice()
                    : product.getPrice();
            totalAmount = totalAmount.add(price.multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        // ====== 保存订单主表 ======
        Order order = new Order();
        order.setOrderNo(IdUtil.fastSimpleUUID().substring(0, 16).toUpperCase());
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING"); // 新订单状态: 待支付
        orderMapper.insert(order);

        // ====== 第二遍遍历: 保存订单项 + 扣减库存 ======
        for (CreateOrderRequest.OrderItemDTO item : request.getItems()) {
            Product product = productMapper.selectById(item.getProductId());
            BigDecimal price = product.getPromotionPrice() != null
                    && product.getPromotionEndTime() != null
                    && product.getPromotionEndTime().isAfter(LocalDateTime.now())
                    ? product.getPromotionPrice()
                    : product.getPrice();

            // 构建订单项 (冗余存储商品信息, 保证历史数据准确)
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setProductPrice(price);
            orderItem.setQuantity(item.getQuantity());
            orderItem.setSubtotal(price.multiply(BigDecimal.valueOf(item.getQuantity())));
            orderItemMapper.insert(orderItem);

            // 扣减库存
            product.setStock(product.getStock() - item.getQuantity());
            productMapper.updateById(product);
        }

        return order;
    }

    /**
     * 按用户分页查询订单 (按创建时间倒序排列)
     *
     * @param userId   用户ID
     * @param page     当前页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    @Override
    public Page<Order> queryByUser(Long userId, Integer page, Integer pageSize) {
        Page<Order> p = new Page<>(page, pageSize);
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId).orderByDesc(Order::getCreateTime);
        return orderMapper.selectPage(p, wrapper);
    }

    /**
     * 根据ID查询订单详情, 同时校验该订单是否属于当前用户
     *
     * @param id     订单ID
     * @param userId 用户ID (用于权限校验)
     * @return 订单对象
     * @throws BusinessException 订单不存在时抛出
     */
    @Override
    public Order getById(Long id, Long userId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getId, id).eq(Order::getUserId, userId);
        Order order = orderMapper.selectOne(wrapper);
        if (order == null) {
            throw new BusinessException(404, "订单不存在");
        }
        return order;
    }

    /**
     * 查询所有订单 (暂用于管理端, 不限制用户)
     */
    @Override
    public List<Order> getAll() {
        return orderMapper.selectList(null);
    }
}
