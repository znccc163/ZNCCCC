import { createRouter, createWebHistory } from 'vue-router'
import { getToken } from '@/utils/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: () => import('@/views/Dashboard.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/vehicle',
    name: 'VehicleManage',
    component: () => import('@/views/VehicleManage.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/account',
    name: 'AccountManage',
    component: () => import('@/views/AccountManage.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/toll',
    name: 'TollRecord',
    component: () => import('@/views/TollRecord.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/invoice',
    name: 'InvoiceManage',
    component: () => import('@/views/InvoiceManage.vue'),
    meta: { requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = getToken()
  
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/dashboard')
  } else {
    next()
  }
})

export default router
