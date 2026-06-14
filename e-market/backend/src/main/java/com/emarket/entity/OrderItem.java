package com.emarket.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单项实体类 —— 映射 order_item 表
 *
 * 一条订单包含多条订单项 (一对多关系),
 * 每条订单项记录一个商品的购买数量、下单时单价和小计 (冗余存储, 保证历史数据准确性)
 */
@TableName("order_item")
public class OrderItem {
    /** 订单项ID, 自增主键 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 所属订单ID */
    private Long orderId;
    /** 商品ID */
    private Long productId;
    /** 商品名称 (冗余存储, 防止商品信息变更后历史订单数据丢失) */
    private String productName;
    /** 下单时的商品单价 (冗余存储) */
    private BigDecimal productPrice;
    /** 购买数量 */
    private Integer quantity;
    /** 小计金额 = productPrice × quantity */
    private BigDecimal subtotal;
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    public OrderItem() {}

    // ====== Getter / Setter ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public BigDecimal getProductPrice() { return productPrice; }
    public void setProductPrice(BigDecimal productPrice) { this.productPrice = productPrice; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}
