package com.emarket.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.dto.ProductQuery;
import com.emarket.entity.Product;
import com.emarket.exception.BusinessException;
import com.emarket.mapper.ProductMapper;
import com.emarket.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 商品服务实现类
 *
 * 核心功能:
 *   query()  — 支持关键词模糊搜索 + 分类精确筛选 + 分页
 *   add()    — 新增商品
 *   update() — 更新商品 (先校验存在性)
 *   delete() — 逻辑删除 (先校验存在性)
 */
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    /**
     * 条件分页查询商品
     *
     * 查询逻辑:
     *   - keyword 不为空时, 对商品名称做 LIKE 模糊匹配
     *   - category 不为空时, 精确匹配分类字段
     *   - 按创建时间倒序排列
     *
     * @param query 查询条件 (keyword, category, page, pageSize)
     * @return 分页结果
     */
    @Override
    public Page<Product> query(ProductQuery query) {
        Page<Product> page = new Page<>(query.getPage(), query.getPageSize());
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        // 关键词模糊搜索
        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.like(Product::getName, query.getKeyword());
        }
        // 分类精确匹配
        if (StringUtils.hasText(query.getCategory())) {
            wrapper.eq(Product::getCategory, query.getCategory());
        }
        wrapper.orderByDesc(Product::getCreateTime);
        return productMapper.selectPage(page, wrapper);
    }

    /**
     * 根据ID查询商品详情
     *
     * @param id 商品ID
     * @return 商品对象
     * @throws BusinessException 商品不存在时抛出404
     */
    @Override
    public Product getById(Long id) {
        Product product = productMapper.selectById(id);
        if (product == null) {
            throw new BusinessException(404, "商品不存在");
        }
        return product;
    }

    /**
     * 新增商品
     *
     * @param product 商品信息
     * @return 保存后的商品 (id 被自动回填)
     */
    @Override
    public Product add(Product product) {
        productMapper.insert(product);
        return product;
    }

    /**
     * 更新商品信息
     * 先调用 getById 确保商品存在, 再执行更新
     *
     * @param product 包含更新后字段的商品对象
     * @return 更新后的商品
     */
    @Override
    public Product update(Product product) {
        getById(product.getId()); // 校验存在性, 不存在则抛异常
        productMapper.updateById(product);
        return product;
    }

    /**
     * 逻辑删除商品
     * MyBatis-Plus 的 @TableLogic 会自动将 deleteById 转为 UPDATE deleted=1
     *
     * @param id 商品ID
     */
    @Override
    public void delete(Long id) {
        getById(id); // 校验存在性
        productMapper.deleteById(id);
    }

    /**
     * 批量查询商品 (用于下单时获取多件商品信息)
     *
     * @param ids 商品ID列表
     * @return 商品列表
     */
    @Override
    public List<Product> getByIds(List<Long> ids) {
        return productMapper.selectBatchIds(ids);
    }
}
