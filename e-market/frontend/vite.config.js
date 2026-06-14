// ============================================================================
// Vite 构建工具配置
// Vue3 + Vite 前端的开发与构建配置
// ============================================================================
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  // Vue 单文件组件 (SFC) 编译插件
  plugins: [vue()],

  server: {
    port: 3000,  // 前端开发服务器端口

    // 代理配置: 将 /api 请求转发到后端 SpringBoot (端口8080)
    // 解决开发环境前后端跨域问题
    proxy: {
      '/api': {
        target: 'http://localhost:8080',  // 后端地址
        changeOrigin: true                // 修改请求头中的 Origin
      }
    }
  }
})
