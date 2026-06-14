// ============================================================================
// Axios 请求封装 —— 统一的 HTTP 请求工具
//
// 功能:
//   1. 请求拦截器: 自动从 localStorage 读取 token 并添加到 Authorization 头
//   2. 响应拦截器: 统一处理业务错误码 (非200), 自动弹出提示
//   3. 401 未授权: 自动清除登录状态并重定向到登录页
//   4. 错误提示: 页面顶部浮动红色提示条, 2.5秒后自动消失
// ============================================================================
import axios from 'axios'

/**
 * 显示页面顶部浮动错误提示
 * 创建一个绝对定位的 div, 显示 2.5 秒后淡出并移除
 *
 * @param {string} msg 错误提示文字
 */
const showError = (msg) => {
  const el = document.createElement('div')
  el.textContent = msg
  el.style.cssText = 'position:fixed;top:20px;left:50%;transform:translateX(-50%);background:#e74c3c;color:white;padding:10px 24px;border-radius:6px;z-index:9999;font-size:14px;box-shadow:0 2px 10px rgba(0,0,0,0.2);animation:fadeIn 0.3s ease'
  document.body.appendChild(el)
  setTimeout(() => {
    el.style.opacity = '0'
    el.style.transition = 'opacity 0.3s'
    setTimeout(() => el.remove(), 300)
  }, 2500)
}

// 创建 Axios 实例, 配置基础 URL 和超时时间
const request = axios.create({
  baseURL: '/api',      // 所有请求的基础路径 (由 Vite 代理转发到后端)
  timeout: 10000        // 请求超时 10 秒
})

/**
 * 请求拦截器 —— 在请求发出前处理
 *
 * 自动附加 JWT Token:
 *   从 localStorage 读取 token, 添加到请求头 Authorization: Bearer xxx
 *   这样后端 JwtInterceptor 可以识别和验证用户身份
 */
request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

/**
 * 响应拦截器 —— 在收到响应后统一处理
 *
 * 处理逻辑:
 *   1. 检查 res.data.code 是否为 200
 *   2. 非200 → 显示错误提示
 *   3. code === 401 → 清除登录信息, 跳转登录页
 *   4. 返回 res.data (即后端的 Result 对象) 给业务代码
 */
request.interceptors.response.use(
  response => {
    const res = response.data
    // 业务层面失败 (code != 200)
    if (res.code !== 200) {
      showError(res.message || '请求失败')
      // 401 未授权: 清除本地存储的登录凭证, 跳转到登录页
      if (res.code === 401) {
        localStorage.removeItem('token')
        localStorage.removeItem('userId')
        localStorage.removeItem('username')
        localStorage.removeItem('nickname')
        window.location.href = '/login'
      }
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return res  // 成功: 直接返回 Result 对象
  },
  error => {
    // 网络错误或服务端异常 (非业务错误)
    showError(error.message || '网络错误')
    return Promise.reject(error)
  }
)

export default request
