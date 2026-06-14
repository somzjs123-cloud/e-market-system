package com.emarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emarket.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单项 Mapper 接口 —— Data Access Object for order_item 表
 *
 * 继承 MyBatis-Plus 的 BaseMapper<OrderItem>, 自动获得:
 *   insert, deleteById, updateById, selectById, selectList, selectPage 等方法
 * 无需编写 XML 映射文件即可完成 CRUD 操作
 */
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {
}
