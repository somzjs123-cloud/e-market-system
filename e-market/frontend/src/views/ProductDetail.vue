<!--
  商品详情页
  URL: /products/:id

  功能:
    1. 大图展示 + 商品信息 (名称、分类、描述、库存)
    2. 价格展示: 有促销则同时显示删除线原价和红色促销价
    3. 促销信息: PromotionLabel + Countdown 倒计时组件
    4. 加入购物车按钮 (库存为0时显示"已售罄"并禁用)
    5. 加入购物车后弹出提示

  数据来源: GET /api/products/{id}
-->
<template>
  <div class="detail-page" v-if="product">
    <div class="detail-card">
      <!-- 左侧: 商品大图 -->
      <div class="detail-image">
        <img :src="product.image" :alt="product.name" />
      </div>

      <!-- 右侧: 商品信息 -->
      <div class="detail-info">
        <h1>{{ product.name }}</h1>
        <p class="detail-category">{{ product.category }}</p>

        <!-- 价格区域 -->
        <div class="detail-price">
          <span v-if="product.promotionPrice" class="original-price">¥{{ product.price }}</span>
          <span class="current-price" :class="{ promotion: product.promotionPrice }">
            ¥{{ product.promotionPrice || product.price }}
          </span>
        </div>

        <!-- 促销标签 (有促销信息时显示) -->
        <PromotionLabel v-if="product.promotionInfo" :promotionInfo="product.promotionInfo" />

        <!-- 促销倒计时 (有截止时间时显示) -->
        <Countdown v-if="product.promotionEndTime" :endTime="product.promotionEndTime" />

        <p class="detail-stock">库存: {{ product.stock }} 件</p>
        <p class="detail-desc">{{ product.description }}</p>

        <!-- 加入购物车按钮 -->
        <div class="detail-actions">
          <button class="btn btn-primary" :disabled="product.stock <= 0" @click="addToCart">
            {{ product.stock > 0 ? '加入购物车' : '已售罄' }}
          </button>
        </div>
      </div>
    </div>
  </div>
  <div v-else class="loading">加载中...</div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import PromotionLabel from '../components/PromotionLabel.vue'
import Countdown from '../components/Countdown.vue'
import { useCartStore } from '../stores/cart'
import request from '../utils/request'

export default {
  name: 'ProductDetail',
  components: { PromotionLabel, Countdown },
  setup() {
    const route = useRoute()
    const router = useRouter()
    const cartStore = useCartStore()
    const product = ref(null)  // 商品详情数据

    /** 根据路由参数 id 获取商品详情 */
    const fetchProduct = async () => {
      try {
        const res = await request.get('/products/' + route.params.id)
        product.value = res.data
      } catch (e) {
        // 获取失败 (如商品不存在) → 跳转回商品列表
        router.push('/products')
      }
    }

    /** 将当前商品加入购物车 */
    const addToCart = () => {
      if (product.value) {
        cartStore.addToCart(product.value)
        alert('已添加到购物车')
      }
    }

    onMounted(() => {
      fetchProduct()
    })

    return { product, addToCart }
  }
}
</script>

<style scoped>
.detail-card {
  display: flex;
  gap: 40px;
  background: white;
  border-radius: 12px;
  padding: 30px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.06);
}

.detail-image {
  width: 450px;
  height: 450px;
  flex-shrink: 0;
  border-radius: 8px;
  overflow: hidden;
  background: #f8f8f8;
}

.detail-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-info {
  flex: 1;
}

.detail-info h1 {
  font-size: 24px;
  margin-bottom: 8px;
}

.detail-category {
  color: #999;
  font-size: 14px;
  margin-bottom: 16px;
}

.detail-price {
  margin-bottom: 16px;
}

.original-price {
  text-decoration: line-through;
  color: #999;
  font-size: 16px;
  margin-right: 12px;
}

.current-price {
  color: #333;
  font-size: 32px;
  font-weight: bold;
}

.current-price.promotion {
  color: #e74c3c;   /* 促销中: 红色加粗价格 */
}

.detail-stock {
  margin: 12px 0;
  font-size: 14px;
  color: #666;
}

.detail-desc {
  margin: 16px 0;
  color: #666;
  line-height: 1.8;
}

.detail-actions {
  margin-top: 24px;
}

.detail-actions .btn {
  padding: 14px 40px;
  font-size: 16px;
}

.loading {
  text-align: center;
  padding: 60px;
  color: #999;
}
</style>
