<!--
  我的订单页
  URL: /orders
  需要登录 (路由 meta.requiresAuth: true)

  功能:
    1. 展示当前用户的订单列表 (分页)
    2. 每条订单: 订单号 + 状态标签 + 金额 + 创建时间
    3. 状态映射: PENDING→待支付, PAID→已支付, SHIPPED→已发货, COMPLETED→已完成, CANCELLED→已取消
    4. 不同状态使用不同颜色标签

  数据来源: GET /api/orders?page=1&pageSize=10
-->
<template>
  <div class="orders-page">
    <h1 class="page-title">我的订单</h1>

    <!-- 加载中 -->
    <div v-if="loading" class="loading">加载中...</div>

    <!-- 空订单 -->
    <div v-else-if="orders.length === 0" class="empty-state">
      <p>暂无订单</p>
      <router-link to="/products" class="btn btn-primary">去购物</router-link>
    </div>

    <!-- 订单列表 -->
    <div v-else>
      <div v-for="order in orders" :key="order.id" class="order-card card">
        <!-- 订单头部: 订单号 + 状态标签 -->
        <div class="order-header">
          <span>订单号: {{ order.orderNo }}</span>
          <span class="order-status" :class="statusClass(order.status)">{{ statusText(order.status) }}</span>
        </div>
        <!-- 订单内容: 金额 + 时间 -->
        <div class="order-body">
          <span class="order-amount">¥{{ order.totalAmount }}</span>
          <span class="order-time">{{ order.createTime }}</span>
        </div>
      </div>

      <!-- 分页 -->
      <div v-if="totalPages > 1" class="pagination">
        <button :disabled="page <= 1" @click="changePage(page - 1)">上一页</button>
        <button v-for="p in totalPages" :key="p" :class="{ active: p === page }" @click="changePage(p)">{{ p }}</button>
        <button :disabled="page >= totalPages" @click="changePage(page + 1)">下一页</button>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import request from '../utils/request'

export default {
  name: 'Orders',
  setup() {
    const orders = ref([])
    const loading = ref(false)
    const page = ref(1)
    const pageSize = ref(10)
    const totalPages = ref(0)

    /** 获取订单列表 */
    const fetchOrders = async () => {
      loading.value = true
      try {
        const res = await request.get('/orders', {
          params: { page: page.value, pageSize: pageSize.value }
        })
        orders.value = res.data.records || []
        if (res.page) {
          totalPages.value = res.page.totalPages
        }
      } catch (e) {
        orders.value = []  // 出错时清空列表
      } finally {
        loading.value = false
      }
    }

    /** 翻页 */
    const changePage = (p) => {
      page.value = p
      fetchOrders()
    }

    /**
     * 订单状态码 → 中文文本映射
     * PENDING: 待支付, PAID: 已支付, SHIPPED: 已发货, COMPLETED: 已完成, CANCELLED: 已取消
     */
    const statusText = (status) => {
      const map = { PENDING: '待支付', PAID: '已支付', SHIPPED: '已发货', COMPLETED: '已完成', CANCELLED: '已取消' }
      return map[status] || status
    }

    /**
     * 订单状态码 → CSS class 映射
     * 不同状态使用不同颜色: 黄色(待支付), 蓝色(已支付), 绿色(已发货/完成), 红色(已取消)
     */
    const statusClass = (status) => {
      const map = { PENDING: 'status-pending', PAID: 'status-paid', SHIPPED: 'status-shipped', COMPLETED: 'status-done', CANCELLED: 'status-cancel' }
      return map[status] || ''
    }

    onMounted(() => {
      fetchOrders()
    })

    return { orders, loading, page, pageSize, totalPages, changePage, statusText, statusClass }
  }
}
</script>

<style scoped>
.order-card {
  padding: 16px 20px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  font-size: 14px;
}

/* 状态标签: 圆角药丸形状 */
.order-status {
  padding: 2px 10px;
  border-radius: 12px;
  font-size: 12px;
}

/* 状态颜色: Bootstrap 语义色 */
.status-pending { background: #fff3cd; color: #856404; }   /* 黄: 待支付 */
.status-paid { background: #d1ecf1; color: #0c5460; }      /* 蓝: 已支付 */
.status-shipped { background: #d4edda; color: #155724; }    /* 绿: 已发货 */
.status-done { background: #d4edda; color: #155724; }       /* 绿: 已完成 */
.status-cancel { background: #f8d7da; color: #721c24; }     /* 红: 已取消 */

.order-body {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-amount {
  font-size: 20px;
  font-weight: bold;
  color: #e74c3c;
}

.order-time {
  color: #999;
  font-size: 13px;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #999;
}
</style>
