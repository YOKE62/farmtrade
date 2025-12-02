<template>
  <nav class="supplier-navbar">
    <div class="navbar-container">
      <!-- Logo和品牌 -->
      <div class="navbar-brand">
        <img src="https://p26-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/c4b53e67c8be4e8eab289b6caf65b91e.png~tplv-a9rns2rl98-24:720:720.png?rcl=202511211147439A4FB2D197ED2A48CF40&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1764301663&x-signature=1mymMjL77ccVyvrERBgej9IHdsc%3D"
             alt="赣乡直选"
             class="logo" />
        <h1 class="brand-name">赣乡直选 - 供应商工作台</h1>
      </div>

      <!-- 顶部导航菜单 -->
      <div class="navbar-menu">
        <router-link to="/supplier/dashboard" class="menu-item">工作台</router-link>
        <router-link to="/supplier/supply-publish" class="menu-item">发布供应</router-link>
        <router-link to="/supplier/demand-invite" class="menu-item">需求邀请</router-link>
        <router-link to="/supplier/order-list" class="menu-item">我的订单</router-link>
        <router-link to="/supplier/product-show" class="menu-item">产品展示</router-link>
      </div>

      <!-- 用户信息 -->
      <div class="navbar-user">
        <el-dropdown>
          <span class="user-info">
            <img :src="user.avatar" alt="用户头像" class="user-avatar" />
            <span class="user-name">{{ user.name }}</span>
            <el-icon><ArrowDown /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="goToProfile">个人中心</el-dropdown-item>
              <el-dropdown-item @click="goToSettings">账户设置</el-dropdown-item>
              <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()

const user = ref({
  name: '测试供应商',
  avatar: 'https://via.placeholder.com/32x32?text=供应商'
})

const goToProfile = () => {
  ElMessage.info('跳转到个人中心（开发中）')
}

const goToSettings = () => {
  ElMessage.info('跳转到账户设置（开发中）')
}

const handleLogout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('userRole')
  localStorage.removeItem('userInfo')
  ElMessage.success('退出登录成功')
  router.push('/login')
}

onMounted(() => {
  // 从localStorage加载用户信息
  const savedUserInfo = localStorage.getItem('userInfo')
  if (savedUserInfo) {
    const userData = JSON.parse(savedUserInfo)
    user.value.name = userData.name
    user.value.avatar = userData.avatar
  }
})
</script>

<style scoped>
.supplier-navbar {
  background: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  height: 70px;
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
}

.navbar-container {
  max-width: 100%;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
}

.navbar-brand {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo {
  height: 36px;
  width: auto;
}

.brand-name {
  font-size: 18px;
  font-weight: bold;
  color: #1a5632;
  margin: 0;
}

.navbar-menu {
  display: flex;
  gap: 30px;
}

.menu-item {
  color: #5a7255;
  text-decoration: none;
  font-weight: 500;
  padding: 8px 16px;
  border-radius: 6px;
  transition: all 0.3s;
}

.menu-item:hover,
.menu-item.router-link-active {
  color: #1a5632;
  background-color: #f8fff8;
}

.navbar-user {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: background-color 0.3s;
}

.user-info:hover {
  background-color: #f8fff8;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
}

.user-name {
  color: #1a5632;
  font-weight: 500;
}
</style>