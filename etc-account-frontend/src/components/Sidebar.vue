<template>
  <div class="sidebar-container">
    <el-menu
      :default-active="activeMenu"
      class="sidebar-menu"
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF"
      router
    >
      <el-menu-item index="/dashboard">
        <el-icon><HomeFilled /></el-icon>
        <span>首页</span>
      </el-menu-item>
      
      <el-menu-item index="/vehicle">
        <el-icon><Van /></el-icon>
        <span>车辆管理</span>
      </el-menu-item>
      
      <el-menu-item index="/account">
        <el-icon><Wallet /></el-icon>
        <span>账户管理</span>
      </el-menu-item>
      
      <el-menu-item index="/toll">
        <el-icon><Document /></el-icon>
        <span>通行记录</span>
      </el-menu-item>
      
      <el-menu-item index="/invoice">
        <el-icon><Tickets /></el-icon>
        <span>发票管理</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { HomeFilled, Van, Wallet, Document, Tickets } from '@element-plus/icons-vue'

const route = useRoute()
const activeMenu = computed(() => route.path)
</script>

<style scoped>
.sidebar-container {
  height: 100vh;
}

.sidebar-menu {
  border-right: none;
}
</style>
