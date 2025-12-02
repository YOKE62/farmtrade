<template>
  <div class="purchaser-layout">
    <!-- 采购商专属导航栏 -->
    <PurchaserNavbar />

    <!-- 侧边栏和工作区 -->
    <div class="layout-container">
      <PurchaserSidebar />

      <!-- 主要内容区域 -->
      <main class="main-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import PurchaserNavbar from '@/components/purchaser/PurchaserNavbar.vue'
import PurchaserSidebar from '@/components/purchaser/PurchaserSidebar.vue'
</script>

<style scoped>
.purchaser-layout {
  min-height: 100vh;
  background-color: #f8f9fa;
}

.layout-container {
  display: flex;
  min-height: calc(100vh - 70px);
}

.main-content {
  flex: 1;
  padding: 20px;
  margin-left: 250px;
  background-color: #f8f9fa;
  min-height: calc(100vh - 70px);
}
</style>