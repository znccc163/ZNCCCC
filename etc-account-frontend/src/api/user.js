import request from '@/utils/request'
import { jwtDecode } from 'jwt-decode'
import { useUserStore } from '@/store/user'

export function register(data) {
  return request({
    url: '/user/register',
    method: 'post',
    data
  })
}

export async function login(data) {
  console.log('[API] 发送登录请求:', data)
  
  try {
    const res = await request({
      url: '/user/login',
      method: 'post',
      data
    })
    
    console.log('[API] 登录响应:', res)
    
    if (res && res.success && res.data) {
      const userStore = useUserStore()
      const token = res.data
      
      // 先保存 token
      userStore.setToken(token)
      console.log('[API] ✅ Token 已保存')
      
      // 解析 token 获取 username
      let username = data.username
      try {
        const decoded = jwtDecode(token)
        username = decoded.sub || data.username
        console.log('[API] 从 JWT 解析的用户名:', username)
      } catch (error) {
        console.warn('[API] 解析 JWT 失败，使用登录表单的用户名')
      }
      
      // 调用获取用户信息接口
      try {
        console.log('[API] 获取用户详细信息...')
        const userInfoRes = await getUserInfo(username)
        
        if (userInfoRes && userInfoRes.data) {
          userStore.setUser(userInfoRes.data)
          console.log('[API] ✅ 用户信息已从后端获取并保存:', userInfoRes.data)
        } else {
          throw new Error('获取用户信息失败')
        }
      } catch (error) {
        console.error('[API] 获取用户信息失败，使用默认值:', error)
        
        // 获取失败，使用临时用户对象
        const user = {
          id: 1, // 临时 ID
          username: username,
          name: username
        }
        userStore.setUser(user)
      }
    }
    
    return res
  } catch (err) {
    console.error('[API] 登录错误:', err)
    throw err
  }
}

export function getUserInfo(username) {
  return request({
    url: `/user/info/${username}`, // 或 /user/${username}，取决于后端 API
    method: 'get'
  })
}

export function logout() {
  const userStore = useUserStore()
  userStore.logout()
}
