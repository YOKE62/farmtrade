<template>
  <div class="purchaser-sidebar">
    <!-- 用户信息卡片 -->
    <div class="user-card">
      <div class="user-avatar">
        <img :src="userInfo.avatar" :alt="userInfo.name" />
      </div>
      <div class="user-info">
        <h4 class="user-name">{{ userInfo.name }}</h4>
        <p class="user-company">{{ userInfo.companyName }}</p>
        <el-tag type="success" size="small">采购商</el-tag>
      </div>
    </div>

    <!-- 导航菜单 -->
    <el-menu
        :default-active="$route.path"
        class="sidebar-menu"
        router
        background-color="#f8fff8"
        text-color="#5a7255"
        active-text-color="#1a5632"
    >
      <el-menu-item index="/purchaser/dashboard">
        <el-icon><Odometer /></el-icon>
        <span>工作台</span>
      </el-menu-item>

      <el-sub-menu index="1">
        <template #title>
          <el-icon><ShoppingCart /></el-icon>
          <span>采购管理</span>
        </template>
        <el-menu-item index="/purchaser/demand-publish">
          <el-icon><Plus /></el-icon>
          <span>发布需求</span>
        </el-menu-item>
        <el-menu-item index="/purchaser/solution-list">
          <el-icon><Search /></el-icon>
          <span>匹配方案</span>
        </el-menu-item>
        <el-menu-item index="/purchaser/order-list">
          <el-icon><List /></el-icon>
          <span>我的订单</span>
        </el-menu-item>
      </el-sub-menu>

      <el-sub-menu index="2">
        <template #title>
          <el-icon><View /></el-icon>
          <span>产品浏览</span>
        </template>
        <el-menu-item index="/purchaser/county-product">
          <el-icon><MapLocation /></el-icon>
          <span>县域产品</span>
        </el-menu-item>
        <el-menu-item index="/purchaser/supplier-info">
          <el-icon><User /></el-icon>
          <span>供应商信息</span>
        </el-menu-item>
      </el-sub-menu>

      <el-menu-item index="3">
        <el-icon><DataAnalysis /></el-icon>
        <span>数据看板</span>
      </el-menu-item>

      <el-menu-item index="4">
        <el-icon><Setting /></el-icon>
        <span>个人中心</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import {
  Odometer,
  ShoppingCart,
  Plus,
  Search,
  List,
  View,
  MapLocation,
  User,
  DataAnalysis,
  Setting
} from '@element-plus/icons-vue'

const userInfo = ref({
  name: '测试采购商',
  companyName: '江西农产品批发有限公司',
  avatar: 'https://via.placeholder.com/60x60?text=采购商'
})

onMounted(() => {
  // 从localStorage加载用户信息
  const savedUserInfo = localStorage.getItem('userInfo')
  if (savedUserInfo) {
    userInfo.value = JSON.parse(savedUserInfo)
  }
})
</script>

<style scoped>
.purchaser-sidebar {
  width: 250px;
  background-color: #f8fff8;
  border-right: 1px solid #e8f5e8;
  position: fixed;
  top: 70px;
  left: 0;
  bottom: 0;
  overflow-y: auto;
}

.user-card {
  padding: 20px;
  border-bottom: 1px solid #e8f5e8;
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-avatar img {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  object-fit: cover;
  border: 2px solid #67C23A;
}

.user-info {
  flex: 1;
}

.user-name {
  margin: 0 0 4px 0;
  font-size: 16px;
  font-weight: 600;
  color: #1a5632;
}

.user-company {
  margin: 0 0 8px 0;
  font-size: 12px;
  color: #5a7255;
}

.sidebar-menu {
  border: none;
  margin-top: 10px;
}

.sidebar-menu .el-menu-item {
  height: 50px;
  line-height: 50px;
  margin: 2px 0;
}

.sidebar-menu .el-menu-item.is-active {
  background-color: #e8f5e8 !important;
  border-right: 3px solid #67C23A;
}

.sidebar-menu .el-sub-menu .el-menu-item {
  padding-left: 50px !important;
}
</style>