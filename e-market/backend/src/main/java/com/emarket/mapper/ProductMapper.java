package com.emarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emarket.entity.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品 Mapper 接口 —— Data Access Object for product 表
 *
 * 继承 BaseMapper<Product>, 提供商品的 CRUD 操作
 * 配合 LambdaQueryWrapper 实现条件查询 (关键词、分类筛选等)
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}
