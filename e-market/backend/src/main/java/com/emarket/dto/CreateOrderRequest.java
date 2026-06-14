package com.emarket.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * 创建订单请求 DTO —— 接收前端提交的订单信息
 *
 * 包含订单项列表, 每个订单项包含商品ID和购买数量
 */
public class CreateOrderRequest {
    /** 订单项列表, 至少包含一项 */
    @NotEmpty(message = "订单项不能为空")
    private List<OrderItemDTO> items;

    public List<OrderItemDTO> getItems() { return items; }
    public void setItems(List<OrderItemDTO> items) { this.items = items; }

    /**
     * 订单项内部 DTO —— 单个商品条目
     */
    public static class OrderItemDTO {
        /** 商品ID, 不能为空 */
        @NotNull(message = "商品ID不能为空")
        private Long productId;
        /** 购买数量, 不能为空 */
        @NotNull(message = "商品数量不能为空")
        private Integer quantity;

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}
