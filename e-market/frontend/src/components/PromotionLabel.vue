<!--
  促销标签组件 —— 展示商品的促销信息

  Props:
    promotionInfo: String (required) - 促销文案, 如 "限时特惠"、"双11活动"

  展示:
    红色"促销"标签 + 促销描述文字
    整体使用粉色渐变背景, 红色边框
-->
<template>
  <div class="promotion-label">
    <!-- 红色圆角促销标签 -->
    <span class="promotion-tag">促销</span>
    <!-- 促销描述文字 -->
    <span class="promotion-text">{{ promotionInfo }}</span>
  </div>
</template>

<script>
export default {
  name: 'PromotionLabel',
  props: {
    promotionInfo: {
      type: String,
      required: true
    }
  }
}
</script>

<style scoped>
.promotion-label {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 12px 0;
  padding: 10px 14px;
  background: linear-gradient(135deg, #fff5f5 0%, #ffe0e0 100%);
  border-radius: 6px;
  border: 1px solid #ffcccc;
}

.promotion-tag {
  background: #e74c3c;
  color: white;
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 4px;
  font-weight: bold;
  white-space: nowrap;
}

.promotion-text {
  color: #e74c3c;
  font-size: 14px;
  font-weight: 500;
}
</style>
