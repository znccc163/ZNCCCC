import { createApp } from 'vue'
import { createPinia } from 'pinia'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import { useUserStore } from './store/user'

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(router)
app.use(ElementPlus)

// 恢复用户登录状态
const userStore = useUserStore()
userStore.restoreUser()

console.log('[Main] 应用启动，用户状态:', {
  isLoggedIn: userStore.isLoggedIn,
  userId: userStore.userId
})

app.mount('#app')
