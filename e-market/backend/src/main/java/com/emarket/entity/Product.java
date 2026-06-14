package com.emarket.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体类 —— 映射 product 表
 *
 * 核心字段:
 *   price(原价) / promotionPrice(促销价) / promotionEndTime(促销截止时间)
 *   当促销价存在且未过期时, 前端展示促销价
 *   stock - 库存数量, 下单后需扣减
 */
@TableName("product")
public class Product {
    /** 商品ID, 自增主键 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 商品名称 */
    private String name;
    /** 商品描述 (富文本或纯文本) */
    private String description;
    /** 商品原价 */
    private BigDecimal price;
    /** 库存数量 */
    private Integer stock;
    /** 商品分类 (如: 手机数码、电脑办公等) */
    private String category;
    /** 商品图片URL */
    private String image;
    /** 促销信息文案 (如: "限时特惠") */
    private String promotionInfo;
    /** 促销价格 (为空表示不参与促销) */
    private BigDecimal promotionPrice;
    /** 促销截止时间 (超过此时间促销价失效) */
    private LocalDateTime promotionEndTime;
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    /** 逻辑删除标记 */
    @TableLogic
    private Integer deleted;

    public Product() {}

    // ====== Getter / Setter ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getPromotionInfo() { return promotionInfo; }
    public void setPromotionInfo(String promotionInfo) { this.promotionInfo = promotionInfo; }
    public BigDecimal getPromotionPrice() { return promotionPrice; }
    public void setPromotionPrice(BigDecimal promotionPrice) { this.promotionPrice = promotionPrice; }
    public LocalDateTime getPromotionEndTime() { return promotionEndTime; }
    public void setPromotionEndTime(LocalDateTime promotionEndTime) { this.promotionEndTime = promotionEndTime; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }
}
