<template>
  <div class="supplier-layout">
    <!-- 供应商专属导航栏 -->
    <SupplierNavbar />

    <!-- 侧边栏和工作区 -->
    <div class="layout-container">
      <SupplierSidebar />

      <!-- 主要内容区域 -->
      <main class="main-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import SupplierNavbar from '@/components/supplier/SupplierNavbar.vue'
import SupplierSidebar from '@/components/supplier/SupplierSidebar.vue'
</script>

<style scoped>
.supplier-layout {
  min-height: 100vh;
  background-color: #f8f9fa;
}

.layout-container {
  display: flex;
  min-height: calc(100vh - 70px);
  margin-top: 70px; /* 为固定导航栏留出空间 */
}

.main-content {
  flex: 1;
  padding: 20px;
  margin-left: 250px; /* 侧边栏宽度 */
  background-color: #f8f9fa;
  min-height: calc(100vh - 70px);
  overflow-y: auto;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .main-content {
    margin-left: 0;
    padding: 15px;
  }
}
</style>