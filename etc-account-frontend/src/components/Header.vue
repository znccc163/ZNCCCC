<template>
  <div class="header-container">
    <div class="header-left">
      <h2>ETC管理系统</h2>
    </div>
    
    <div class="header-right">
      <el-dropdown @command="handleCommand">
        <span class="user-info">
          <el-icon><User /></el-icon>
          <span>{{ username }}</span>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="profile">个人信息</el-dropdown-item>
            <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User } from '@element-plus/icons-vue'
import { getUser, removeToken, removeUser } from '@/utils/auth'

const router = useRouter()
const username = ref('')

const user = getUser()
if (user) {
  username.value = user.username
}

const handleCommand = (command) => {
  if (command === 'logout') {
    removeToken()
    removeUser()
    ElMessage.success('退出成功')
    router.push('/login')
  } else if (command === 'profile') {
    // 跳转到个人信息页面
  }
}
</script>

<style scoped>
.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  padding: 0 20px;
}

.header-left h2 {
  margin: 0;
  color: #409EFF;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}
</style>
