import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    user: null,
    token: null
  }),
  
  getters: {
    isLoggedIn: (state) => {
      const loggedIn = !!state.token && !!state.user && !!state.user.id
      return loggedIn
    },
    
    userId: (state) => {
      return state.user?.id
    },
    
    userName: (state) => {
      return state.user?.username || state.user?.name
    }
  },
  
  actions: {
    setUser(user) {
      console.log('[Store] setUser 被调用:', user)
      
      if (!user || !user.id) {
        console.error('[Store] setUser 失败：user 无效')
        return
      }
      
      this.user = user
      localStorage.setItem('user', JSON.stringify(user))
      console.log('[Store] 用户信息已保存')
    },
    
    setToken(token) {
      console.log('[Store] setToken 被调用')
      
      if (!token) {
        console.error('[Store] setToken 失败：token 为空')
        return
      }
      
      this.token = token
      localStorage.setItem('token', token)
      console.log('[Store] Token 已保存')
    },
    
    logout() {
      console.log('[Store] logout 被调用')
      this.user = null
      this.token = null
      localStorage.removeItem('user')
      localStorage.removeItem('token')
    },
    
    restoreUser() {
      console.log('[Store] restoreUser 被调用')
      
      try {
        const userStr = localStorage.getItem('user')
        const token = localStorage.getItem('token')
        
        if (userStr && token) {
          const user = JSON.parse(userStr)
          
          if (user && user.id) {
            this.user = user
            this.token = token
            console.log('[Store] 用户信息已恢复:', user)
          } else {
            console.warn('[Store] localStorage 中的 user 数据无效')
            this.logout()
          }
        } else {
          console.log('[Store] 没有保存的登录信息')
        }
      } catch (error) {
        console.error('[Store] 恢复用户信息失败:', error)
        this.logout()
      }
    }
  }
})
