// vite.config.js
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'

export default defineConfig({
  plugins: [vue()],
  server: {
    proxy: {
      '/api': {
        target: 'http://localhost:8080', // 去掉最后的斜杠
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, ''),
        // 添加超时和重试配置
        timeout: 30000,
        configure: (proxy, options) => {
          proxy.on('error', (err, req, res) => {
            console.log('proxy error', err)
          })
          proxy.on('proxyReq', (proxyReq, req, res) => {
            console.log('Sending Request to the Target:', req.method, req.url)
          })
        }
      }
    },
    // 添加主机配置
    host: '0.0.0.0',
    port: 5173,
    open: true,
    // 禁用 HMR 重载时的错误覆盖层
    hmr: {
      overlay: false
    }
  },
  resolve: {
    alias: {
      '@': path.resolve(__dirname, './src'),
    }
  },
  // 添加构建配置
  build: {
    sourcemap: true,
    rollupOptions: {
      output: {
        manualChunks: {
          'vendor': ['vue', 'vue-router', 'element-plus']
        }
      }
    }
  }
})