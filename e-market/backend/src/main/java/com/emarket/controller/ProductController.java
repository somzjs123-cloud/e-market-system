package com.emarket.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.common.PageInfo;
import com.emarket.common.Result;
import com.emarket.dto.ProductQuery;
import com.emarket.entity.Product;
import com.emarket.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 商品控制器 —— 处理商品 CRUD 请求
 *
 * 路径: /api/products
 *   商品列表:   GET    /api/products/query?keyword=&category=&page=1&pageSize=10 (公开)
 *   商品详情:   GET    /api/products/{id}     (公开)
 *   新增商品:   POST   /api/products/add      (需认证, 通过拦截器保护)
 *   更新商品:   PUT    /api/products/update   (需认证)
 *   删除商品:   DELETE /api/products/delete/{id} (需认证)
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * 条件分页查询商品列表 (公开接口)
     * GET /api/products/query?keyword=手机&category=手机数码&page=1&pageSize=8
     *
     * @param query 查询条件 (keyword, category, page, pageSize)
     * @return 分页商品数据 + 分页元信息
     */
    @GetMapping("/query")
    public Result<Page<Product>> query(ProductQuery query) {
        Page<Product> page = productService.query(query);
        PageInfo pageInfo = PageInfo.of(page.getTotal(), (int) page.getCurrent(), (int) page.getSize());
        return Result.success(page, pageInfo);
    }

    /**
     * 查询商品详情 (公开接口)
     * GET /api/products/{id}
     *
     * @param id 商品ID
     * @return 商品信息
     */
    @GetMapping("/{id}")
    public Result<Product> getById(@PathVariable Long id) {
        Product product = productService.getById(id);
        return Result.success(product);
    }

    /**
     * 新增商品
     * POST /api/products/add
     *
     * @param product 商品信息 (通过 @Valid 校验必填字段)
     * @return 保存后的商品
     */
    @PostMapping("/add")
    public Result<Product> add(@Valid @RequestBody Product product) {
        Product saved = productService.add(product);
        return Result.success(saved);
    }

    /**
     * 更新商品信息
     * PUT /api/products/update
     *
     * @param product 包含更新字段的商品对象 (通过 @Valid 校验)
     * @return 更新后的商品
     */
    @PutMapping("/update")
    public Result<Product> update(@Valid @RequestBody Product product) {
        Product updated = productService.update(product);
        return Result.success(updated);
    }

    /**
     * 删除商品 (逻辑删除)
     * DELETE /api/products/delete/{id}
     *
     * @param id 商品ID
     * @return 成功无数据返回
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return Result.success();
    }
}
