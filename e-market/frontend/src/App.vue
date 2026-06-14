<!--
  E-Market 根组件 —— 全局导航栏 + 路由视图容器

  结构:
    - 顶部导航栏: Logo、商品列表、购物车、我的订单、用户名、登录/退出
    - 主体区域: <router-view /> 渲染当前路由对应的页面组件

  导航栏登录状态切换:
    - 已登录: 显示用户名 + 退出按钮
    - 未登录: 显示"登录"链接

  监听 localStorage 变化: 支持多标签页同步登录状态
-->
<template>
  <div id="app">
    <!-- ========== 顶部导航栏 ========== -->
    <nav class="navbar">
      <div class="nav-container">
        <router-link to="/" class="nav-logo">E-Market</router-link>
        <div class="nav-links">
          <router-link to="/products">商品列表</router-link>
          <router-link to="/cart">购物车</router-link>
          <router-link to="/orders">我的订单</router-link>
          <!-- 已登录: 显示用户名 + 退出 -->
          <template v-if="token">
            <span class="nav-user">{{ username }}</span>
            <a href="#" @click.prevent="logout">退出</a>
          </template>
          <!-- 未登录: 显示登录入口 -->
          <template v-else>
            <router-link to="/login">登录</router-link>
          </template>
        </div>
      </div>
    </nav>

    <!-- ========== 页面主体: 路由视图 ========== -->
    <main class="main-container">
      <router-view />
    </main>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

export default {
  name: 'App',
  setup() {
    // 从 localStorage 读取登录状态
    const token = ref(localStorage.getItem('token') || '')
    const username = ref(localStorage.getItem('username') || '')
    const router = useRouter()

    /**
     * 退出登录
     * 清除 localStorage 中的所有认证信息, 重置响应式状态, 跳转到登录页
     */
    const logout = () => {
      localStorage.removeItem('token')
      localStorage.removeItem('userId')
      localStorage.removeItem('username')
      localStorage.removeItem('nickname')
      token.value = ''
      username.value = ''
      router.push('/login')
    }

    /**
     * 监听 localStorage 变化事件 (storage 事件)
     * 当其他标签页修改 localStorage 时, 同步更新当前页的登录状态
     * 例如: 在标签页A登录后, 标签页B的导航栏自动更新
     */
    onMounted(() => {
      window.addEventListener('storage', () => {
        token.value = localStorage.getItem('token') || ''
        username.value = localStorage.getItem('username') || ''
      })
    })

    return { token, username, logout }
  }
}
</script>
