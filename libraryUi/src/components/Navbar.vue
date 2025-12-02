<template>
  <nav class="navbar">
    <div class="container">
      <!-- 品牌Logo -->
      <div class="navbar-brand">
        <!-- 替换为第一张图片 -->
        <img src="https://p26-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/c4b53e67c8be4e8eab289b6caf65b91e.png~tplv-a9rns2rl98-24:720:720.png?rcl=202511211147439A4FB2D197ED2A48CF40&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1764301663&x-signature=1mymMjL77ccVyvrERBgej9IHdsc%3D" alt="赣乡直选Logo" class="logo" />
        <h1 class="brand-name">赣乡直选</h1>
      </div>

      <!-- 导航菜单（桌面端） -->
      <div class="navbar-menu">
        <router-link
            to="/"
            class="menu-item"
            :class="{ active: $route.path === '/' }"
        >
          首页
        </router-link>
        <div class="dropdown menu-item" @mouseenter="showPurchaserMenu = true" @mouseleave="showPurchaserMenu = false">
          <span>采购商</span>
          <div class="dropdown-menu" v-if="showPurchaserMenu">
            <router-link to="/purchaser/demand-publish" class="dropdown-item">发布需求</router-link>
            <router-link to="/purchaser/solution-list" class="dropdown-item">匹配方案</router-link>
            <router-link to="/purchaser/order-list" class="dropdown-item">我的订单</router-link>
            <router-link to="/purchaser/county-product" class="dropdown-item">县域产品</router-link>
          </div>
        </div>
        <div class="dropdown menu-item" @mouseenter="showSupplierMenu = true" @mouseleave="showSupplierMenu = false">
          <span>供应商</span>
          <div class="dropdown-menu" v-if="showSupplierMenu">
            <router-link to="/supplier/supply-publish" class="dropdown-item">发布供应</router-link>
            <router-link to="/supplier/demand-invite" class="dropdown-item">需求邀请</router-link>
            <router-link to="/supplier/order-list" class="dropdown-item">我的订单</router-link>
            <router-link to="/supplier/product-show" class="dropdown-item">产品展示</router-link>
          </div>
        </div>
        <router-link
            to="/admin/data-board"
            class="menu-item"
            :class="{ active: $route.path.includes('/admin') }"
        >
          数据看板
        </router-link>
        <a href="javascript:;" class="menu-item">帮助中心</a>
      </div>

      <!-- 登录/注册按钮 -->
      <div class="navbar-actions">
        <router-link to="/login" class="btn-login" v-if="!isLogin">登录</router-link>
        <router-link to="/register" class="btn-register" v-if="!isLogin">注册</router-link>
        <div class="user-dropdown" v-else @mouseenter="showUserMenu = true" @mouseleave="showUserMenu = false">
          <div class="user-info">
            <!-- 替换为第二张图片 -->
            <img src="https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/53a47dadb55b4dfbb5bf8a751faf86d3.png~tplv-a9rns2rl98-24:720:720.png?rcl=202511211148253A869F92944AAD284BB2&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1764301706&x-signature=XnV%2FGEGArf1IbSSIP0DdsgrhN7Q%3D" alt="用户头像" class="user-avatar" />
            <span class="user-name">{{ userName }}</span>
            <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
          </div>
          <div class="user-menu" v-if="showUserMenu">
            <a href="javascript:;" class="menu-item">个人中心</a>
            <a href="javascript:;" class="menu-item">账户设置</a>
            <a href="javascript:;" class="menu-item" @click="handleLogout">退出登录</a>
          </div>
        </div>
      </div>

      <!-- 移动端菜单按钮 -->
      <div class="mobile-menu-btn" @click="showMobileMenu = !showMobileMenu">
        <el-icon :class="{ active: showMobileMenu }"><Menu /></el-icon>
      </div>
    </div>

    <!-- 移动端菜单 -->
    <div class="mobile-menu" v-if="showMobileMenu">
      <router-link
          to="/"
          class="mobile-menu-item"
          @click="showMobileMenu = false"
          :class="{ active: $route.path === '/' }"
      >
        首页
      </router-link>
      <div class="mobile-dropdown">
        <div class="dropdown-header" @click="showMobilePurchaserMenu = !showMobilePurchaserMenu">
          <span>采购商</span>
          <el-icon :class="{ active: showMobilePurchaserMenu }">{{ showMobilePurchaserMenu ? 'ArrowUp' : 'ArrowDown' }}</el-icon>
        </div>
        <div class="dropdown-content" v-if="showMobilePurchaserMenu">
          <router-link to="/purchaser/demand-publish" class="dropdown-item" @click="showMobileMenu = false">发布需求</router-link>
          <router-link to="/purchaser/solution-list" class="dropdown-item" @click="showMobileMenu = false">匹配方案</router-link>
          <router-link to="/purchaser/order-list" class="dropdown-item" @click="showMobileMenu = false">我的订单</router-link>
          <router-link to="/purchaser/county-product" class="dropdown-item" @click="showMobileMenu = false">县域产品</router-link>
        </div>
      </div>
      <div class="mobile-dropdown">
        <div class="dropdown-header" @click="showMobileSupplierMenu = !showMobileSupplierMenu">
          <span>供应商</span>
          <el-icon :class="{ active: showMobileSupplierMenu }">{{ showMobileSupplierMenu ? 'ArrowUp' : 'ArrowDown' }}</el-icon>
        </div>
        <div class="dropdown-content" v-if="showMobileSupplierMenu">
          <router-link to="/supplier/supply-publish" class="dropdown-item" @click="showMobileMenu = false">发布供应</router-link>
          <router-link to="/supplier/demand-invite" class="dropdown-item" @click="showMobileMenu = false">需求邀请</router-link>
          <router-link to="/supplier/order-list" class="dropdown-item" @click="showMobileMenu = false">我的订单</router-link>
          <router-link to="/supplier/product-show" class="dropdown-item" @click="showMobileMenu = false">产品展示</router-link>
        </div>
      </div>
      <router-link
          to="/admin/data-board"
          class="mobile-menu-item"
          @click="showMobileMenu = false"
          :class="{ active: $route.path.includes('/admin') }"
      >
        数据看板
      </router-link>
      <a href="javascript:;" class="mobile-menu-item">帮助中心</a>
      <div class="mobile-actions">
        <router-link to="/login" class="btn-login" v-if="!isLogin" @click="showMobileMenu = false">登录</router-link>
        <router-link to="/register" class="btn-register" v-if="!isLogin" @click="showMobileMenu = false">注册</router-link>
        <a href="javascript:;" class="btn-logout" v-else @click="handleLogout">退出登录</a>
      </div>
    </div>
  </nav>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Menu, ArrowDown, ArrowUp } from '@element-plus/icons-vue'

const router = useRouter()

// 导航菜单状态
const showPurchaserMenu = ref(false)
const showSupplierMenu = ref(false)
const showUserMenu = ref(false)
// 移动端菜单状态
const showMobileMenu = ref(false)
const showMobilePurchaserMenu = ref(false)
const showMobileSupplierMenu = ref(false)

// 登录状态（模拟）
const isLogin = ref(true)
const userName = ref('江西农业合作社')

// 退出登录
const handleLogout = () => {
  isLogin.value = false
  localStorage.removeItem('token')
  localStorage.removeItem('role')
  ElMessage.success('退出登录成功')
  router.push('/login')
}
</script>

<style scoped>
.navbar {
  background-color: white;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 999;
}

.container {
  max-width: 1600px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 70px;
}

.navbar-brand {
  display: flex;
  align-items: center;
  gap: 10px;
}

.logo {
  height: 40px;
  width: auto;
}

.brand-name {
  font-size: 20px;
  font-weight: bold;
  color: #1a5632;
  margin: 0;
}

/* 桌面端菜单 */
.navbar-menu {
  display: flex;
  gap: 30px;
  margin: 0;
  padding: 0;
  list-style: none;
}

.menu-item {
  color: #5a7255;
  text-decoration: none;
  font-size: 15px;
  font-weight: 500;
  height: 70px;
  display: flex;
  align-items: center;
  position: relative;
}

.menu-item:hover, .menu-item.active {
  color: #1a5632;
}

/* 下拉菜单 */
.dropdown {
  cursor: pointer;
}

.dropdown-menu {
  position: absolute;
  top: 70px;
  left: 0;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  padding: 10px 0;
  min-width: 160px;
  z-index: 999;
}

.dropdown-item {
  display: block;
  padding: 10px 20px;
  color: #5a7255;
  text-decoration: none;
  font-size: 14px;
}

.dropdown-item:hover {
  background-color: #f8fff8;
  color: #1a5632;
}

/* 导航操作区 */
.navbar-actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.btn-login {
  color: #1a5632;
  text-decoration: none;
  font-size: 15px;
  font-weight: 500;
}

.btn-register {
  background-color: #1a5632;
  color: white;
  text-decoration: none;
  font-size: 15px;
  font-weight: 500;
  padding: 8px 20px;
  border-radius: 20px;
}

.btn-register:hover {
  background-color: #0f3d23;
}

/* 用户信息下拉 */
.user-dropdown {
  position: relative;
  cursor: pointer;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  object-fit: cover;
}

.user-name {
  color: #5a7255;
  font-size: 14px;
  font-weight: 500;
}

.dropdown-icon {
  color: #5a7255;
  font-size: 14px;
}

.user-menu {
  position: absolute;
  top: 50px;
  right: 0;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  padding: 10px 0;
  min-width: 120px;
  z-index: 999;
}

/* 移动端菜单 */
.mobile-menu-btn {
  display: none;
  color: #1a5632;
  font-size: 24px;
  cursor: pointer;
}

.mobile-menu {
  display: none;
  background-color: white;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  padding: 20px;
  position: fixed;
  top: 70px;
  left: 0;
  right: 0;
  z-index: 998;
}

.mobile-menu-item {
  display: block;
  color: #5a7255;
  text-decoration: none;
  font-size: 15px;
  font-weight: 500;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.mobile-menu-item:last-child {
  border-bottom: none;
}

.mobile-menu-item:hover, .mobile-menu-item.active {
  color: #1a5632;
}

/* 移动端下拉菜单 */
.mobile-dropdown {
  margin: 10px 0;
}

.dropdown-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #5a7255;
  font-size: 15px;
  font-weight: 500;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
  cursor: pointer;
}

.dropdown-content {
  padding: 10px 0;
}

.dropdown-item {
  padding: 8px 0;
  font-size: 14px;
}

.mobile-actions {
  display: flex;
  gap: 15px;
  margin-top: 20px;
  justify-content: center;
}

.btn-logout {
  color: #f56c6c;
  text-decoration: none;
  font-size: 15px;
  font-weight: 500;
}

/* 响应式适配 */
@media (max-width: 1024px) {
  .navbar-menu {
    display: none;
  }
  .mobile-menu-btn {
    display: block;
  }
  .mobile-menu {
    display: block;
  }
}

@media (max-width: 768px) {
  .brand-name {
    font-size: 18px;
  }
  .navbar-actions {
    gap: 10px;
  }
  .btn-register {
    padding: 6px 15px;
    font-size: 14px;
  }
  .user-name {
    display: none;
  }
}
</style>