<!--
  下单成功页
  URL: /order-success

  展示:
    - 绿色圆形对勾图标
    - "下单成功!" 标题
    - 提示文案
    - 两个操作按钮: "查看订单" / "继续购物"
-->
<template>
  <div class="success-page">
    <div class="success-card">
      <!-- 绿色圆形对勾 -->
      <div class="success-icon">✓</div>
      <h2>下单成功!</h2>
      <p>您的订单已提交，请等待处理。</p>
      <div class="success-actions">
        <router-link to="/orders" class="btn btn-primary">查看订单</router-link>
        <router-link to="/products" class="btn" style="background:#eee;color:#333;">继续购物</router-link>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'OrderSuccess'
}
</script>

<style scoped>
.success-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 136px);
}

.success-card {
  text-align: center;
  background: white;
  border-radius: 12px;
  padding: 60px 80px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.08);
}

/* 绿色对勾图标: 圆形 + 渐变背景 */
.success-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, #27ae60, #2ecc71);
  color: white;
  font-size: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 24px;
}

.success-card h2 {
  font-size: 28px;
  margin-bottom: 12px;
  color: #333;
}

.success-card p {
  color: #666;
  margin-bottom: 30px;
}

.success-actions {
  display: flex;
  gap: 16px;
  justify-content: center;
}

.success-actions .btn {
  padding: 12px 30px;
  font-size: 15px;
}
</style>
