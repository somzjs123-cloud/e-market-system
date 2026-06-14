package com.emarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emarket.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单 Mapper 接口 —— Data Access Object for orders 表
 *
 * 继承 BaseMapper<Order>, 提供订单的 CRUD 操作
 * 配合 MyBatis-Plus 分页插件实现分页查询
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
