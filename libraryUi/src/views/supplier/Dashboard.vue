<template>
  <div class="supplier-dashboard">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1 class="page-title">供应商工作台</h1>
      <p class="page-desc">欢迎回来，{{ userInfo.companyName }}！以下是您的业务概览</p>
    </div>

    <!-- 数据统计卡片 -->
    <div class="stats-cards">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon pending">
                <el-icon><Bell /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">{{ stats.pendingInvites }}</div>
                <div class="stat-label">待响应邀请</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon processing">
                <el-icon><TrendCharts /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">{{ stats.processingOrders }}</div>
                <div class="stat-label">进行中订单</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon completed">
                <el-icon><Finished /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">{{ stats.completedOrders }}</div>
                <div class="stat-label">已完成订单</div>
              </div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon income">
                <el-icon><Money /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">¥{{ stats.totalIncome }}</div>
                <div class="stat-label">累计收入</div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 快捷操作 -->
    <el-card class="quick-actions-card">
      <template #header>
        <div class="card-header">
          <h3>快捷操作</h3>
        </div>
      </template>
      <div class="quick-actions">
        <el-button type="primary" @click="$router.push('/supplier/supply-publish')" class="action-btn">
          <el-icon><Plus /></el-icon>
          发布供应信息
        </el-button>
        <el-button type="success" @click="$router.push('/supplier/demand-invite')" class="action-btn">
          <el-icon><Opportunity /></el-icon>
          查看需求邀请
        </el-button>
        <el-button type="warning" @click="$router.push('/supplier/order-list')" class="action-btn">
          <el-icon><List /></el-icon>
          管理我的订单
        </el-button>
        <el-button type="info" @click="$router.push('/supplier/product-show')" class="action-btn">
          <el-icon><Picture /></el-icon>
          管理产品展示
        </el-button>
      </div>
    </el-card>

    <!-- 业务概览 -->
    <div class="content-grid">
      <!-- 最近需求邀请 -->
      <el-card class="recent-card">
        <template #header>
          <div class="card-header">
            <h3>最近需求邀请</h3>
            <el-button type="text" @click="$router.push('/supplier/demand-invite')">查看全部</el-button>
          </div>
        </template>
        <el-table :data="recentInvites" style="width: 100%">
          <el-table-column prop="demandTitle" label="需求标题" min-width="200" />
          <el-table-column prop="purchaser" label="采购商" width="120" />
          <el-table-column prop="allocatedQuantity" label="分配数量" width="100" />
          <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="getInviteStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="邀请时间" width="180" />
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button v-if="scope.row.status === '待响应'" type="text" @click="handleInvite(scope.row)">处理</el-button>
              <el-button v-else type="text" @click="viewInviteDetail(scope.row)">查看</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>

      <!-- 最近订单 -->
      <el-card class="recent-card">
        <template #header>
          <div class="card-header">
            <h3>最近订单</h3>
            <el-button type="text" @click="$router.push('/supplier/order-list')">查看全部</el-button>
          </div>
        </template>
        <el-table :data="recentOrders" style="width: 100%">
          <el-table-column prop="orderId" label="订单编号" width="180" />
          <el-table-column prop="productName" label="产品名称" min-width="150" />
          <el-table-column prop="purchaser" label="采购商" width="120" />
          <el-table-column prop="amount" label="金额" width="100">
            <template #default="scope">¥{{ scope.row.amount }}</template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="getOrderStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="下单时间" width="180" />
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button type="text" @click="viewOrderDetail(scope.row)">详情</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>

    <!-- 我的供应产品 -->
    <el-card class="products-card">
      <template #header>
        <div class="card-header">
          <h3>我的供应产品</h3>
          <el-button type="text" @click="$router.push('/supplier/supply-list')">管理供应</el-button>
        </div>
      </template>
      <div class="products-grid">
        <div v-for="product in myProducts" :key="product.id" class="product-item">
          <div class="product-image">
            <img :src="product.image" :alt="product.name" />
          </div>
          <div class="product-info">
            <h4>{{ product.name }}</h4>
            <p class="product-category">{{ product.category }}</p>
            <div class="product-price">¥{{ product.price }}/{{ product.unit }}</div>
            <div class="product-stock">库存: {{ product.stock }}{{ product.unit }}</div>
          </div>
          <div class="product-status">
            <el-tag :type="product.status === '上架' ? 'success' : 'info'">{{ product.status }}</el-tag>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  Bell,
  TrendCharts,
  Finished,
  Money,
  Plus,
  Opportunity,
  List,
  Picture
} from '@element-plus/icons-vue'

const router = useRouter()

// 用户信息
const userInfo = reactive({
  companyName: '信丰果业合作社',
  role: '供应商'
})

// 统计数据
const stats = reactive({
  pendingInvites: 3,
  processingOrders: 8,
  completedOrders: 45,
  totalIncome: '856,200'
})

// 最近需求邀请
const recentInvites = ref([
  {
    id: 1,
    demandTitle: '采购信丰脐橙5000斤',
    purchaser: '江西农产品批发',
    allocatedQuantity: '5000斤',
    status: '待响应',
    createTime: '2024-06-01 10:30:00'
  },
  {
    id: 2,
    demandTitle: '采购精品脐橙2000箱',
    purchaser: '南昌商超集团',
    allocatedQuantity: '2000箱',
    status: '已接受',
    createTime: '2024-05-30 14:20:00'
  }
])

// 最近订单
const recentOrders = ref([
  {
    orderId: 'SO20240601001',
    productName: '赣南脐橙',
    purchaser: '江西农产品批发',
    amount: '28500',
    status: '待发货',
    createTime: '2024-06-01 09:15:00'
  },
  {
    orderId: 'SO20240528001',
    productName: '精品脐橙',
    purchaser: '南昌商超集团',
    amount: '48000',
    status: '已完成',
    createTime: '2024-05-28 16:45:00'
  }
])

// 我的产品
const myProducts = ref([
  {
    id: 1,
    name: '特级赣南脐橙',
    category: '特色果蔬',
    price: '12.8',
    unit: '斤',
    stock: 15000,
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
    status: '上架',
    image: '/images/carousel/2.png'
  },
  {
    id: 3,
    name: '精品礼盒脐橙',
    category: '特色果蔬',
    price: '25.0',
    unit: '盒',
    stock: 500,
    status: '上架',
    image: '/images/carousel/2.png'
  }
])

// 方法
const getInviteStatusType = (status) => {
  const statusMap = {
    '待响应': 'warning',
    '已接受': 'success',
    '已拒绝': 'info'
  }
  return statusMap[status] || 'info'
}

const getOrderStatusType = (status) => {
  const statusMap = {
    '待发货': 'warning',
    '已发货': 'primary',
    '已完成': 'success',
    '已取消': 'info'
  }
  return statusMap[status] || 'info'
}

const handleInvite = (invite) => {
  router.push('/supplier/demand-invite')
}

const viewInviteDetail = (invite) => {
  ElMessage.info(`查看邀请: ${invite.demandTitle}`)
}

const viewOrderDetail = (order) => {
  router.push(`/supplier/order-detail/${order.orderId}`)
}

onMounted(() => {
  // 从localStorage加载用户信息
  const savedUserInfo = localStorage.getItem('userInfo')
  if (savedUserInfo) {
    Object.assign(userInfo, JSON.parse(savedUserInfo))
  }
})
</script>

<style scoped>
.supplier-dashboard {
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

/* 统计卡片样式 */
.stats-cards {
  margin-bottom: 30px;
}

.stat-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 24px;
}

.stat-icon.pending { background: linear-gradient(135deg, #E6A23C, #ebb563); }
.stat-icon.processing { background: linear-gradient(135deg, #409EFF, #66b1ff); }
.stat-icon.completed { background: linear-gradient(135deg, #67C23A, #85CE61); }
.stat-icon.income { background: linear-gradient(135deg, #F56C6C, #f78989); }

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #1a5632;
  margin-bottom: 4px;
}

.stat-label {
  color: #5a7255;
  font-size: 14px;
}

/* 快捷操作 */
.quick-actions-card {
  margin-bottom: 30px;
  border-radius: 12px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header h3 {
  margin: 0;
  color: #1a5632;
  font-size: 18px;
}

.quick-actions {
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
}

.action-btn {
  padding: 12px 24px;
  border-radius: 8px;
  font-weight: 500;
}

/* 内容网格 */
.content-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 30px;
}

.recent-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

/* 产品卡片 */
.products-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
}

.product-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background: #f8fff8;
  border-radius: 8px;
  border: 1px solid #e8f5e8;
}

.product-image img {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  object-fit: cover;
}

.product-info {
  flex: 1;
}

.product-info h4 {
  margin: 0 0 5px 0;
  color: #1a5632;
  font-size: 16px;
}

.product-category {
  color: #5a7255;
  font-size: 13px;
  margin-bottom: 5px;
}

.product-price {
  color: #e6a23c;
  font-weight: bold;
  font-size: 14px;
  margin-bottom: 3px;
}

.product-stock {
  color: #909399;
  font-size: 12px;
}

.product-status {
  margin-left: auto;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .content-grid {
    grid-template-columns: 1fr;
  }

  .products-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .stats-cards .el-col {
    margin-bottom: 15px;
  }

  .quick-actions {
    flex-direction: column;
  }

  .product-item {
    flex-direction: column;
    text-align: center;
  }
}
</style>