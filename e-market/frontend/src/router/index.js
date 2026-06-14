// ============================================================================
// 路由配置 —— 定义前端页面路由规则
// 使用 Vue Router 4 + History 模式 (无 # 号)
// ============================================================================
import { createRouter, createWebHistory } from 'vue-router'

/**
 * 路由表
 *
 * 命名规范:
 *   - 懒加载: 使用 () => import(...) 实现按需加载, 减小首屏体积
 *   - meta.requiresAuth: 需要登录才能访问的路由
 */
const routes = [
  {
    path: '/',
    redirect: '/products'     // 根路径重定向到商品列表页
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/products',
    name: 'Products',
    component: () => import('../views/Products.vue')    // 商品列表页 (公开)
  },
  {
    path: '/products/:id',
    name: 'ProductDetail',
    component: () => import('../views/ProductDetail.vue') // 商品详情页 (公开)
  },
  {
    path: '/cart',
    name: 'Cart',
    component: () => import('../views/Cart.vue')         // 购物车页
  },
  {
    path: '/orders',
    name: 'Orders',
    component: () => import('../views/Orders.vue'),
    meta: { requiresAuth: true }                         // 需要登录才能访问
  },
  {
    path: '/order-success',
    name: 'OrderSuccess',
    component: () => import('../views/OrderSuccess.vue')  // 下单成功页
  },
  {
    // 404 页面 —— 匹配所有未定义的路由
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('../views/NotFound.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),  // HTML5 History 模式 (需要后端配合, 或始终返回 index.html)
  routes
})

/**
 * 全局路由守卫 —— 在每次导航前执行
 *
 * 逻辑:
 *   - 如果目标路由标记了 requiresAuth, 检查 localStorage 中是否有 token
 *   - 未登录 → 重定向到登录页
 *   - 已登录 → 放行
 */
router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next('/login')   // 无 token, 跳转登录
    } else {
      next()           // 有 token, 放行
    }
  } else {
    next()
  }
})

export default router
