<template>
  <div class="product-show-page">
    <div class="page-header">
      <h1 class="page-title">产品展示</h1>
      <p class="page-desc">管理和展示您的所有产品信息</p>
    </div>

    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="$router.push('/supplier/supply-publish')">
        <el-icon><Plus /></el-icon>
        新增产品
      </el-button>
      <el-button type="success" @click="handleBatchOnline">
        <el-icon><Check /></el-icon>
        批量上架
      </el-button>
      <el-button type="warning" @click="handleBatchOffline">
        <el-icon><Close /></el-icon>
        批量下架
      </el-button>
    </div>

    <!-- 产品网格 -->
    <div class="products-grid">
      <el-card
          v-for="product in productList"
          :key="product.id"
          class="product-card"
          :class="{ 'offline': product.status === '下架' }"
      >
        <template #header>
          <div class="product-header">
            <h3>{{ product.name }}</h3>
            <el-tag :type="product.status === '上架' ? 'success' : 'info'">
              {{ product.status }}
            </el-tag>
          </div>
        </template>

        <div class="product-content">
          <div class="product-image">
            <img :src="product.image" :alt="product.name" />
          </div>
          <div class="product-info">
            <p class="product-category">{{ product.category }}</p>
            <p class="product-price">¥{{ product.price }}/{{ product.unit }}</p>
            <p class="product-stock">库存: {{ product.stock }}{{ product.unit }}</p>
            <p class="product-sales">销量: {{ product.sales }}{{ product.unit }}</p>
          </div>
        </div>

        <template #footer>
          <div class="product-actions">
            <el-button type="primary" size="small" @click="editProduct(product)">编辑</el-button>
            <el-button
                v-if="product.status === '上架'"
                type="warning"
                size="small"
                @click="toggleStatus(product)"
            >
              下架
            </el-button>
            <el-button
                v-else
                type="success"
                size="small"
                @click="toggleStatus(product)"
            >
              上架
            </el-button>
            <el-button type="danger" size="small" @click="deleteProduct(product)">删除</el-button>
          </div>
        </template>
      </el-card>
    </div>

    <!-- 空状态 -->
    <el-empty v-if="productList.length === 0" description="暂无产品">
      <el-button type="primary" @click="$router.push('/supplier/supply-publish')">
        发布第一个产品
      </el-button>
    </el-empty>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Check, Close } from '@element-plus/icons-vue'

const productList = ref([
  {
    id: 1,
    name: '特级赣南脐橙',
    category: '特色果蔬',
    price: '12.8',
    unit: '斤',
    stock: 15000,
    sales: 5600,
    status: '上架',
    image: '/images/carousel/2.png'
  },
  {
    id: 2,
    name: '一级赣南脐橙',
    category: '特色果蔬',
    price: '9.8',
    unit: '斤',
    stock: 8000,
    sales: 3200,
    status: '上架',
    image:  '/images/carousel/2.png'
  },
  {
    id: 3,
    name: '精品礼盒脐橙',
    category: '特色果蔬',
    price: '25.0',
    unit: '盒',
    stock: 500,
    sales: 120,
    status: '下架',
    image:  '/images/carousel/2.png'
  }
])

const editProduct = (product) => {
  ElMessage.info(`编辑产品: ${product.name}`)
}

const toggleStatus = (product) => {
  product.status = product.status === '上架' ? '下架' : '上架'
  ElMessage.success(`已${product.status === '上架' ? '上架' : '下架'}产品`)
}

const deleteProduct = (product) => {
  ElMessageBox.confirm(
      `确认删除产品 "${product.name}"？此操作不可恢复。`,
      '删除确认',
      {
        confirmButtonText: '确认删除',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    productList.value = productList.value.filter(p => p.id !== product.id)
    ElMessage.success('产品删除成功')
  })
}

const handleBatchOnline = () => {
  ElMessage.info('批量上架操作')
}

const handleBatchOffline = () => {
  ElMessage.info('批量下架操作')
}
</script>

<style scoped>
.product-show-page {
  padding: 20px;
}

.page-header {
  margin-bottom: 30px;
}

.page-title {
  font-size: 28px;
  font-weight: bold;
  color: #1a5632;
  margin-bottom: 8px;
}

.page-desc {
  color: #5a7255;
  font-size: 15px;
}

.action-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.product-card {
  border-radius: 12px;
  transition: all 0.3s;
}

.product-card.offline {
  opacity: 0.6;
}

.product-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.product-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.product-header h3 {
  margin: 0;
  color: #1a5632;
  font-size: 16px;
}

.product-content {
  text-align: center;
}

.product-image img {
  width: 100%;
  height: 150px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 15px;
}

.product-info {
  text-align: left;
}

.product-category {
  color: #5a7255;
  font-size: 14px;
  margin-bottom: 8px;
}

.product-price {
  color: #e6a23c;
  font-weight: bold;
  font-size: 16px;
  margin-bottom: 5px;
}

.product-stock, .product-sales {
  color: #909399;
  font-size: 13px;
  margin-bottom: 3px;
}

.product-actions {
  display: flex;
  justify-content: space-between;
}
</style>