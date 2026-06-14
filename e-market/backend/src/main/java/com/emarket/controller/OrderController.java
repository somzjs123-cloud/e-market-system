package com.emarket.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.common.PageInfo;
import com.emarket.common.Result;
import com.emarket.dto.CreateOrderRequest;
import com.emarket.entity.Order;
import com.emarket.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 订单控制器 —— 处理订单相关请求
 *
 * 路径: /api/orders
 *   查询我的订单: GET  /api/orders?page=1&pageSize=10 (需认证)
 *   创建订单:     POST /api/orders                 (需认证)
 *   查看订单详情: GET  /api/orders/{id}             (需认证, 仅允许查看本人订单)
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * 查询当前用户的订单列表 (分页)
     * GET /api/orders?page=1&pageSize=10
     *
     * @param request  自动注入的请求对象, 由 JwtInterceptor 设置了 userId 属性
     * @param page     当前页码, 默认1
     * @param pageSize 每页数量, 默认10
     * @return 分页订单数据 + 分页元信息
     */
    @GetMapping
    public Result<Page<Order>> queryByUser(
            HttpServletRequest request,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Long userId = (Long) request.getAttribute("userId");
        Page<Order> result = orderService.queryByUser(userId, page, pageSize);
        PageInfo pageInfo = PageInfo.of(result.getTotal(), (int) result.getCurrent(), (int) result.getSize());
        return Result.success(result, pageInfo);
    }

    /**
     * 创建订单
     * POST /api/orders
     *
     * @param request        自动注入的请求对象, 包含 userId
     * @param createRequest  订单项列表
     * @return 创建成功的订单对象
     */
    @PostMapping
    public Result<Order> create(HttpServletRequest request, @Valid @RequestBody CreateOrderRequest createRequest) {
        Long userId = (Long) request.getAttribute("userId");
        Order order = orderService.create(userId, createRequest);
        return Result.success(order);
    }

    /**
     * 查看订单详情 (仅允许查看本人订单)
     * GET /api/orders/{id}
     *
     * @param request 包含 userId 属性
     * @param id      订单ID
     * @return 订单信息
     */
    @GetMapping("/{id}")
    public Result<Order> getById(HttpServletRequest request, @PathVariable Long id) {
        Long userId = (Long) request.getAttribute("userId");
        Order order = orderService.getById(id, userId);
        return Result.success(order);
    }
}
