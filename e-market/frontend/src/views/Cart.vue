<!--
  购物车页面
  URL: /cart

  功能:
    1. 展示购物车商品列表 (图片、名称、单价、数量调节、小计、删除)
    2. 数量调节按钮 (-/+) (限制不超过库存, ≤0则删除)
    3. 清空购物车 / 合计金额 / 提交订单
    4. 提交订单: 先检查登录状态, 调用 POST /api/orders 创建订单
    5. 成功后清空购物车, 跳转到下单成功页
    6. 空购物车时显示空状态 + "去逛逛" 按钮

  数据来源: Pinia cartStore (持久化在 localStorage)
-->
<template>
  <div class="cart-page">
    <h1 class="page-title">购物车</h1>

    <!-- ========== 空购物车状态 ========== -->
    <div v-if="cartStore.items.length === 0" class="empty-state">
      <p>购物车是空的</p>
      <router-link to="/products" class="btn btn-primary">去逛逛</router-link>
    </div>

    <!-- ========== 购物车列表 ========== -->
    <div v-else>
      <div class="cart-list">
        <div v-for="item in cartStore.items" :key="item.id" class="cart-item card">
          <!-- 商品缩略图 -->
          <div class="cart-item-image">
            <img :src="item.image" :alt="item.name" />
          </div>
          <!-- 商品名 + 单价 -->
          <div class="cart-item-info">
            <h4>{{ item.name }}</h4>
            <p class="cart-item-price">
              单价: ¥{{ item.promotionPrice || item.price }}
            </p>
          </div>
          <!-- 数量调节: - / 数值 / + -->
          <div class="cart-item-quantity">
            <button class="qty-btn" @click="changeQty(item, item.quantity - 1)">-</button>
            <span class="qty-num">{{ item.quantity }}</span>
            <button class="qty-btn" @click="changeQty(item, item.quantity + 1)">+</button>
          </div>
          <!-- 该商品小计 -->
          <div class="cart-item-total">
            ¥{{ ((item.promotionPrice || item.price) * item.quantity).toFixed(2) }}
          </div>
          <!-- 删除按钮 -->
          <button class="btn btn-danger btn-sm" @click="cartStore.removeFromCart(item.id)">删除</button>
        </div>
      </div>

      <!-- ========== 购物车底部: 清空 + 合计 + 提交 ========== -->
      <div class="cart-footer">
        <button class="btn btn-danger" @click="cartStore.clearCart()">清空购物车</button>
        <div class="cart-summary">
          <span>合计: <strong>¥{{ cartStore.totalPrice }}</strong></span>
          <button class="btn btn-primary" @click="createOrder">
            提交订单
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { useCartStore } from '../stores/cart'
import { useRouter } from 'vue-router'
import request from '../utils/request'

export default {
  name: 'Cart',
  setup() {
    const cartStore = useCartStore()
    const router = useRouter()

    /** 修改商品数量 (透传到 cartStore.updateQuantity) */
    const changeQty = (item, qty) => {
      cartStore.updateQuantity(item.id, qty)
    }

    /**
     * 提交订单
     *
     * 流程:
     *   1. 检查是否登录 (无 token 则跳转登录页)
     *   2. 构造 items 数组 [{productId, quantity}]
     *   3. POST /api/orders 创建订单
     *   4. 成功后清空购物车, 跳转到下单成功页
     */
    const createOrder = async () => {
      const token = localStorage.getItem('token')
      if (!token) {
        router.push('/login')
        return
      }
      // 构造订单项
      const items = cartStore.items.map(item => ({
        productId: item.id,
        quantity: item.quantity
      }))
      try {
        await request.post('/orders', { items })
        cartStore.clearCart()
        router.push('/order-success')
      } catch (e) {
        alert(e.message || '下单失败')
      }
    }

    return { cartStore, changeQty, createOrder }
  }
}
</script>

<style scoped>
/* ====== 购物车条目: 水平排列 ====== */
.cart-item {
  display: flex;
  align-items: center;
  gap: 20px;
}

.cart-item-image {
  width: 80px;
  height: 80px;
  border-radius: 6px;
  overflow: hidden;
  flex-shrink: 0;
  background: #f8f8f8;
}

.cart-item-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.cart-item-info {
  flex: 1;
}

.cart-item-info h4 {
  font-size: 15px;
  margin-bottom: 4px;
}

.cart-item-price {
  color: #999;
  font-size: 13px;
}

/* ====== 数量调节 ====== */
.cart-item-quantity {
  display: flex;
  align-items: center;
  gap: 8px;
}

.qty-btn {
  width: 30px;
  height: 30px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.qty-btn:hover {
  border-color: #667eea;
  color: #667eea;
}

.qty-num {
  min-width: 30px;
  text-align: center;
  font-weight: bold;
}

.cart-item-total {
  color: #e74c3c;
  font-weight: bold;
  font-size: 16px;
  min-width: 80px;
  text-align: right;
}

.btn-sm {
  padding: 6px 14px;
  font-size: 13px;
}

/* ====== 底部栏 ====== */
.cart-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 20px;
  border-radius: 8px;
  margin-top: 20px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
}

.cart-summary {
  display: flex;
  align-items: center;
  gap: 20px;
}

.cart-summary strong {
  color: #e74c3c;
  font-size: 22px;
}
</style>
