// ============================================================================
// Vue3 应用入口 —— 创建和挂载 Vue 应用实例
// ============================================================================
import { createApp } from 'vue'
import { createPinia } from 'pinia'        // Pinia 状态管理库
import App from './App.vue'                // 根组件
import router from './router'              // Vue Router 路由配置
import './style.css'                       // 全局样式

const app = createApp(App)

// 注册 Pinia (响应式状态管理, 替代 Vuex)
app.use(createPinia())

// 注册 Vue Router
app.use(router)

// 挂载到 #app 元素 (index.html 中的根 div)
app.mount('#app')
