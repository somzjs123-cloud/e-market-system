package com.emarket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.dto.ProductQuery;
import com.emarket.entity.Product;

import java.util.List;

/**
 * 商品服务接口 —— 定义商品相关的业务操作
 *
 * 核心功能:
 *   query()   — 条件分页查询 (关键词、分类、分页)
 *   getById() — 查询商品详情
 *   add()     — 新增商品
 *   update()  — 更新商品信息
 *   delete()  — 逻辑删除商品
 */
public interface ProductService {
    /** 条件分页查询商品列表 */
    Page<Product> query(ProductQuery query);

    /** 根据ID查询商品详情 (不存在时抛异常) */
    Product getById(Long id);

    /** 新增商品 */
    Product add(Product product);

    /** 更新商品信息 (先检查是否存在) */
    Product update(Product product);

    /** 删除商品 (逻辑删除) */
    void delete(Long id);

    /** 批量查询商品 (用于下单时获取多件商品信息) */
    List<Product> getByIds(List<Long> ids);
}
