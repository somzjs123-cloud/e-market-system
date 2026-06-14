<!--
  404 页面 —— 所有未匹配路由的兜底显示
  URL: /* (通配符路由)

  展示:
    - 大号 404 数字
    - 说明文字
    - 返回首页按钮
-->
<template>
  <div class="not-found-page">
    <div class="not-found-card">
      <h1>404</h1>
      <p>抱歉，您访问的页面不存在</p>
      <router-link to="/products" class="btn btn-primary">返回首页</router-link>
    </div>
  </div>
</template>

<script>
export default {
  name: 'NotFound'
}
</script>

<style scoped>
.not-found-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 136px);
}

.not-found-card {
  text-align: center;
  background: white;
  border-radius: 12px;
  padding: 80px 100px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.08);
}

.not-found-card h1 {
  font-size: 80px;
  color: #667eea;
  margin-bottom: 16px;
  font-weight: 700;
}

.not-found-card p {
  font-size: 18px;
  color: #999;
  margin-bottom: 30px;
}

.not-found-card .btn {
  padding: 12px 40px;
  font-size: 16px;
}
</style>
