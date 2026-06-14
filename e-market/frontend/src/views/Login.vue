<!--
  登录页面
  URL: /login

  功能:
    - 用户名 + 密码表单
    - 回车键快捷提交
    - 登录中 loading 状态 (按钮禁用 + "登录中..." 文案)
    - 错误信息显示
    - 成功后存储 token/userId/username/nickname 到 localStorage
    - 触发 storage 事件通知其他标签页同步登录状态
    - 跳转到商品列表页
-->
<template>
  <div class="login-page">
    <div class="login-card">
      <h2>用户登录</h2>

      <!-- 用户名输入 -->
      <div class="form-group">
        <label>用户名</label>
        <input v-model="form.username" type="text" placeholder="请输入用户名" />
      </div>

      <!-- 密码输入 (支持回车提交) -->
      <div class="form-group">
        <label>密码</label>
        <input v-model="form.password" type="password" placeholder="请输入密码" @keyup.enter="handleLogin" />
      </div>

      <!-- 错误提示 -->
      <p v-if="errorMsg" class="error-msg">{{ errorMsg }}</p>

      <!-- 登录按钮 (loading 时禁用) -->
      <button class="btn btn-primary login-btn" :disabled="loading" @click="handleLogin">
        {{ loading ? '登录中...' : '登 录' }}
      </button>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'  // 登录直接用 axios, 不经过 request 拦截器 (避免循环依赖)

export default {
  name: 'Login',
  setup() {
    const router = useRouter()
    const form = ref({ username: '', password: '' })  // 表单数据
    const errorMsg = ref('')   // 错误提示文本
    const loading = ref(false) // 登录中标记

    /**
     * 处理登录提交
     *
     * 流程:
     *   1. 前端校验非空
     *   2. POST /api/auth/login 发送用户名密码
     *   3. 成功: 存储 token 和用户信息到 localStorage
     *   4. 触发 storage 事件 (通知 App.vue 更新导航栏)
     *   5. 跳转到商品列表
     *   6. 失败: 显示后端返回的错误信息
     */
    const handleLogin = async () => {
      // 前端非空校验
      if (!form.value.username || !form.value.password) {
        errorMsg.value = '请输入用户名和密码'
        return
      }

      loading.value = true
      errorMsg.value = ''

      try {
        const res = await axios.post('/api/auth/login', form.value)
        if (res.data.code === 200) {
          const data = res.data.data
          // 存储登录凭证到 localStorage
          localStorage.setItem('token', data.token)
          localStorage.setItem('userId', data.userId)
          localStorage.setItem('username', data.username)
          localStorage.setItem('nickname', data.nickname || data.username)

          // 手动触发 storage 事件 (同标签页下不会自动触发)
          window.dispatchEvent(new Event('storage'))
          router.push('/products')
        } else {
          errorMsg.value = res.data.message || '登录失败'
        }
      } catch (e) {
        errorMsg.value = e.response?.data?.message || '登录失败，请检查网络'
      } finally {
        loading.value = false
      }
    }

    return { form, errorMsg, loading, handleLogin }
  }
}
</script>

<style scoped>
.login-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 136px);
}

.login-card {
  background: white;
  border-radius: 12px;
  padding: 40px;
  width: 400px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.08);
}

.login-card h2 {
  text-align: center;
  margin-bottom: 30px;
  font-size: 24px;
  color: #333;
}

.login-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  margin-top: 8px;
}

.error-msg {
  color: #e74c3c;
  font-size: 13px;
  margin-bottom: 8px;
}
</style>
