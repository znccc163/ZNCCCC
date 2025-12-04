import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': path.resolve(__dirname, './src')
    }
  },
  server: {
    port: 5173,
    proxy: {
      // 代理所有后端 API 路径
      '/account': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      },
      '/user': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      },
      '/vehicle': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      },
      '/invoice': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      },
      '/recharge': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      },
      '/toll': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      }
    }
  }
})
