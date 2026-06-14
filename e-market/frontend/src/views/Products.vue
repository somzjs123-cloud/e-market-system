<!--
  商品列表页
  URL: /products

  功能:
    1. 顶部筛选栏: 关键词搜索 (回车或点击搜索按钮) + 分类下拉筛选
    2. 商品网格展示 (4列), 每个卡片包含图片、名称、分类、价格、库存
    3. 促销商品: 显示删除线原价 + 红色促销价
    4. 分页导航: 上一页/页码/下一页
    5. 点击商品卡片跳转到详情页

  数据来源: GET /api/products/query (通过封装的 request.js)
-->
<template>
  <div class="products-page">
    <h1 class="page-title">商品列表</h1>

    <!-- ========== 筛选栏 ========== -->
    <div class="filter-bar">
      <!-- 搜索框 -->
      <div class="search-box">
        <input v-model="keyword" type="text" placeholder="搜索商品..." @keyup.enter="searchProducts" />
        <button class="btn btn-primary" @click="searchProducts">搜索</button>
      </div>
      <!-- 分类下拉 -->
      <div class="category-select">
        <select v-model="category" @change="searchProducts">
          <option value="">全部分类</option>
          <option v-for="cat in categories" :key="cat" :value="cat">{{ cat }}</option>
        </select>
      </div>
    </div>

    <!-- ========== 加载状态 ========== -->
    <div v-if="loading" class="loading">加载中...</div>

    <!-- ========== 空状态 ========== -->
    <div v-else-if="products.length === 0" class="empty-state">
      <p>暂无商品</p>
    </div>

    <!-- ========== 商品网格 ========== -->
    <div v-else class="product-grid">
      <div v-for="product in products" :key="product.id" class="product-card" @click="goDetail(product.id)">
        <!-- 商品图片 -->
        <div class="product-image">
          <img :src="product.image" :alt="product.name" />
        </div>
        <!-- 商品信息 -->
        <div class="product-info">
          <h3>{{ product.name }}</h3>
          <p class="product-category">{{ product.category }}</p>
          <div class="product-price">
            <!-- 有促销价时显示删除线原价 -->
            <span v-if="product.promotionPrice" class="original-price">¥{{ product.price }}</span>
            <span class="current-price" :class="{ promotion: product.promotionPrice }">
              ¥{{ product.promotionPrice || product.price }}
            </span>
          </div>
          <p class="product-stock">库存: {{ product.stock }}</p>
        </div>
      </div>
    </div>

    <!-- ========== 分页导航 ========== -->
    <div v-if="totalPages > 1" class="pagination">
      <button :disabled="page <= 1" @click="changePage(page - 1)">上一页</button>
      <button v-for="p in totalPages" :key="p" :class="{ active: p === page }" @click="changePage(p)">{{ p }}</button>
      <button :disabled="page >= totalPages" @click="changePage(page + 1)">下一页</button>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../utils/request'

export default {
  name: 'Products',
  setup() {
    const router = useRouter()

    // 商品列表数据
    const products = ref([])

    // 预设商品分类
    const categories = ref(['手机数码', '电脑办公', '智能穿戴', '游戏装备', '生活家电'])

    // 筛选条件
    const keyword = ref('')    // 搜索关键词
    const category = ref('')  // 分类筛选

    // 分页参数
    const page = ref(1)
    const pageSize = ref(8)
    const total = ref(0)
    const totalPages = ref(0)
    const loading = ref(false)

    /**
     * 获取商品列表
     * 调用 GET /api/products/query, 传入 keyword, category, page, pageSize 参数
     */
    const fetchProducts = async () => {
      loading.value = true
      try {
        const res = await request.get('/products/query', {
          params: {
            page: page.value,
            pageSize: pageSize.value,
            keyword: keyword.value || undefined,      // 空字符串转为 undefined (不传参)
            category: category.value || undefined
          }
        })
        products.value = res.data.records || []
        if (res.page) {
          total.value = res.page.total
          totalPages.value = res.page.totalPages
        }
      } catch (e) {
        products.value = []
      } finally {
        loading.value = false
      }
    }

    /** 搜索/筛选: 重置到第1页并重新查询 */
    const searchProducts = () => {
      page.value = 1
      fetchProducts()
    }

    /** 翻页: 跳到指定页码 */
    const changePage = (p) => {
      page.value = p
      fetchProducts()
    }

    /** 跳转到商品详情页 */
    const goDetail = (id) => {
      router.push('/products/' + id)
    }

    // 组件挂载时首次加载
    onMounted(() => {
      fetchProducts()
    })

    return {
      products, categories, keyword, category,
      page, pageSize, total, totalPages, loading,
      searchProducts, changePage, goDetail
    }
  }
}
</script>

<style scoped>
/* ====== 筛选栏 ====== */
.filter-bar {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;
}

.search-box {
  display: flex;
  gap: 8px;
  flex: 1;
}

.search-box input {
  flex: 1;
  padding: 10px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
}

.search-box input:focus {
  outline: none;
  border-color: #667eea;
}

.category-select select {
  padding: 10px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  min-width: 140px;
}

/* ====== 商品网格: 4 列 ====== */
.product-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.product-card {
  background: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

/* hover: 上浮 + 加深阴影 */
.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 20px rgba(0,0,0,0.1);
}

.product-image {
  width: 100%;
  height: 220px;
  overflow: hidden;
  background: #f8f8f8;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.product-info {
  padding: 16px;
}

.product-info h3 {
  font-size: 15px;
  margin-bottom: 6px;
  /* 单行溢出省略号 */
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.product-category {
  font-size: 12px;
  color: #999;
  margin-bottom: 8px;
}

.product-price {
  margin-bottom: 6px;
}

.original-price {
  text-decoration: line-through;
  color: #999;
  font-size: 13px;
  margin-right: 8px;
}

.current-price {
  color: #e74c3c;
  font-size: 18px;
  font-weight: bold;
}

.current-price.promotion {
  color: #e74c3c;
}

.product-stock {
  font-size: 12px;
  color: #999;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #999;
  font-size: 16px;
}
</style>
