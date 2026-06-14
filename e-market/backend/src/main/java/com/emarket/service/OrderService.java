package com.emarket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.emarket.dto.CreateOrderRequest;
import com.emarket.entity.Order;

import java.util.List;

/**
 * 订单服务接口 —— 定义订单相关的业务操作
 *
 * 核心功能:
 *   create()    — 创建订单 (含库存扣减、订单项记录、事务管理)
 *   queryByUser() — 按用户分页查询订单
 *   getById()   — 查询单个订单详情
 */
public interface OrderService {
    /** 创建订单 (事务操作: 扣库存 + 写订单表 + 写订单项表) */
    Order create(Long userId, CreateOrderRequest request);

    /** 按用户ID分页查询订单列表 (按创建时间倒序) */
    Page<Order> queryByUser(Long userId, Integer page, Integer pageSize);

    /** 查询订单详情 (仅允许查询本人订单) */
    Order getById(Long id, Long userId);

    /** 查询所有订单 (管理用途) */
    List<Order> getAll();
}
