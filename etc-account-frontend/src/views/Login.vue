<template>
  <div class="login-container">
    <el-card class="login-card">
      <template #header>
        <div class="card-header">
          <span>ETC管理系统 - 登录</span>
        </div>
      </template>
      
      <el-form
        ref="loginFormRef"
        :model="loginForm"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="用户名" prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
          />
        </el-form-item>
        
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            show-password
            @keyup.enter="handleLogin"
          />
        </el-form-item>
        
        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            style="width: 100%"
            @click="handleLogin"
          >
            登录
          </el-button>
        </el-form-item>
        
        <el-form-item>
          <el-link type="primary" @click="$router.push('/register')">
            还没有账号？立即注册
          </el-link>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '@/api/user'
import { useUserStore } from '@/store/user'  // 只使用 store

const router = useRouter()
const userStore = useUserStore()

const loginFormRef = ref(null)
const loading = ref(false)

const loginForm = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  try {
    // 验证表单
    await loginFormRef.value.validate()
    
    loading.value = true
    console.log('[Login] 开始登录，用户名:', loginForm.username)
    
    // 调用登录 API
    const res = await login(loginForm)
    console.log('[Login] 登录响应:', res)
    
    if (!res || !res.data) {
      ElMessage.error('登录失败：服务器响应异常')
      return
    }
    
    // ====== 关键修改：保存用户信息到 store ======
    
    // 1. 保存 token
    const token = res.data.token || res.data
    if (token) {
      userStore.setToken(token)
      console.log('[Login] ✅ Token 已保存')
    } else {
      console.error('[Login] ❌ 响应中没有 token')
    }
    
    // 2. 保存用户信息
    // 尝试从不同的位置提取用户信息
    let user = null
    
    if (res.data.user && res.data.user.id) {
      // 格式1: { data: { token, user: {...} } }
      user = res.data.user
    } else if (res.data.id) {
      // 格式2: { data: { token, id, username, ... } }
      user = {
        id: res.data.id,
        username: res.data.username || loginForm.username,
        name: res.data.name || loginForm.username,
        phone: res.data.phone || '',
        email: res.data.email || ''
      }
    } else {
      // 格式3: token 就是返回的数据，需要解析或从其他地方获取用户信息
      console.warn('[Login] ⚠️ 响应中没有用户信息，使用表单数据')
      user = {
        id: 1,  // 临时ID，实际应该从后端获取
        username: loginForm.username,
        name: loginForm.username
      }
    }
    
    if (user && user.id) {
      userStore.setUser(user)
      console.log('[Login] ✅ 用户信息已保存:', user)
    } else {
      console.error('[Login] ❌ 无法保存用户信息')
      ElMessage.error('登录失败：无法获取用户信息')
      return
    }
    
    // 验证保存结果
    console.log('[Login] Store 验证:', {
      isLoggedIn: userStore.isLoggedIn,
      userId: userStore.userId,
      user: userStore.user
    })
    
    console.log('[Login] LocalStorage 验证:', {
      token: localStorage.getItem('token'),
      user: localStorage.getItem('user')
    })
    
    ElMessage.success('登录成功')
    
    // 延迟跳转，确保状态已完全保存
    setTimeout(() => {
      router.push('/dashboard')
    }, 100)
    
  } catch (error) {
    console.error('[Login] 登录失败:', error)
    
    if (error !== 'cancel') {  // 不是表单验证取消
      ElMessage.error('登录失败：' + (error.message || '网络错误'))
    }
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  width: 450px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.card-header {
  text-align: center;
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

:deep(.el-form-item__label) {
  font-weight: 500;
}
</style>
