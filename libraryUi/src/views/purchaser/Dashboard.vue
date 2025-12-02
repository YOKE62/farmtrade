<template>
  <div class="purchaser-dashboard">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1 class="page-title">采购商工作台</h1>
      <p class="page-desc">欢迎回来，{{ userInfo.companyName }}！以下是您的业务概览</p>
    </div>

    <!-- 数据统计卡片 -->
    <div class="stats-cards">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-content">
              <div class="stat-icon pending">
                <el-icon><Clock /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">{{ stats.pendingOrders }}</div>
                <div class="stat-label">待处理订单</div>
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
              <div class="stat-icon total">
                <el-icon><Money /></el-icon>
              </div>
              <div class="stat-info">
                <div class="stat-number">¥{{ stats.totalAmount }}</div>
                <div class="stat-label">累计采购金额</div>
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
        <el-button type="primary" @click="$router.push('/purchaser/demand-publish')" class="action-btn">
          <el-icon><Plus /></el-icon>
          发布采购需求
        </el-button>
        <el-button type="success" @click="$router.push('/purchaser/solution-list')" class="action-btn">
          <el-icon><Search /></el-icon>
          查看匹配方案
        </el-button>
        <el-button type="warning" @click="$router.push('/purchaser/order-list')" class="action-btn">
          <el-icon><List /></el-icon>
          管理我的订单
        </el-button>
        <el-button type="info" @click="$router.push('/purchaser/county-product')" class="action-btn">
          <el-icon><View /></el-icon>
          浏览县域产品
        </el-button>
      </div>
    </el-card>

    <!-- 最近需求和订单 -->
    <div class="content-grid">
      <!-- 最近采购需求 -->
      <el-card class="recent-card">
        <template #header>
          <div class="card-header">
            <h3>最近采购需求</h3>
            <el-button type="text" @click="$router.push('/purchaser/demand-publish')">查看全部</el-button>
          </div>
        </template>
        <el-table :data="recentDemands" style="width: 100%">
          <el-table-column prop="title" label="需求标题" min-width="200" />
          <el-table-column prop="category" label="产品分类" width="120" />
          <el-table-column prop="quantity" label="需求数量" width="100" />
          <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="发布时间" width="180" />
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button type="text" @click="viewDemandDetail(scope.row)">查看</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>

      <!-- 最近订单 -->
      <el-card class="recent-card">
        <template #header>
          <div class="card-header">
            <h3>最近订单</h3>
            <el-button type="text" @click="$router.push('/purchaser/order-list')">查看全部</el-button>
          </div>
        </template>
        <el-table :data="recentOrders" style="width: 100%">
          <el-table-column prop="orderId" label="订单编号" width="180" />
          <el-table-column prop="productName" label="产品名称" min-width="150" />
          <el-table-column prop="supplier" label="供应商" width="120" />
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

    <!-- 系统推荐供应商 -->
    <el-card class="recommend-card">
      <template #header>
        <div class="card-header">
          <h3>推荐供应商</h3>
          <el-button type="text" @click="$router.push('/purchaser/supplier-info')">查看全部</el-button>
        </div>
      </template>
      <div class="supplier-grid">
        <div v-for="supplier in recommendedSuppliers" :key="supplier.id" class="supplier-card">
          <div class="supplier-avatar">
            <img :src="supplier.avatar" :alt="supplier.name" />
          </div>
          <div class="supplier-info">
            <h4>{{ supplier.name }}</h4>
            <p class="supplier-desc">{{ supplier.description }}</p>
            <div class="supplier-stats">
              <span class="rating">评分: {{ supplier.rating }}</span>
              <span class="orders">成交: {{ supplier.orderCount }}单</span>
            </div>
            <div class="supplier-tags">
              <el-tag v-for="tag in supplier.tags" :key="tag" size="small">{{ tag }}</el-tag>
            </div>
          </div>
          <div class="supplier-actions">
            <el-button type="primary" size="small" @click="contactSupplier(supplier)">联系</el-button>
            <el-button type="text" size="small" @click="viewSupplierDetail(supplier)">详情</el-button>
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
  Clock,
  TrendCharts,
  Finished,
  Money,
  Plus,
  Search,
  List,
  View
} from '@element-plus/icons-vue'

const router = useRouter()

// 用户信息
const userInfo = reactive({
  companyName: '江西农产品批发有限公司',
  role: '采购商'
})

// 统计数据
const stats = reactive({
  pendingOrders: 5,
  processingOrders: 12,
  completedOrders: 89,
  totalAmount: '1,234,567'
})

// 最近需求数据
const recentDemands = ref([
  {
    id: 1,
    title: '采购信丰脐橙5000斤',
    category: '特色果蔬',
    quantity: '5000斤',
    status: '匹配中',
    createTime: '2024-06-01 10:30:00'
  },
  {
    id: 2,
    title: '采购樟树元胡200斤',
    category: '中药材',
    quantity: '200斤',
    status: '已匹配',
    createTime: '2024-05-28 14:20:00'
  }
])

// 最近订单数据
const recentOrders = ref([
  {
    orderId: 'PO20240601001',
    productName: '赣南脐橙',
    supplier: '信丰果业',
    amount: '28500',
    status: '待发货',
    createTime: '2024-06-01 09:15:00'
  },
  {
    orderId: 'PO20240528001',
    productName: '樟树元胡',
    supplier: '樟树药材',
    amount: '19000',
    status: '已完成',
    createTime: '2024-05-28 16:45:00'
  }
])

// 推荐供应商
const recommendedSuppliers = ref([
  {
    id: 1,
    name: '信丰果业合作社',
    avatar: 'https://via.placeholder.com/60x60?text=信丰果业',
    description: '专业种植赣南脐橙20年，品质保证',
    rating: 4.8,
    orderCount: 156,
    tags: ['脐橙', '信丰县', '特级果']
  },
  {
    id: 2,
    name: '樟树药材基地',
    avatar: 'https://via.placeholder.com/60x60?text=樟树药材',
    description: '中药材种植专家，提供优质元胡',
    rating: 4.9,
    orderCount: 89,
    tags: ['中药材', '元胡', '樟树市']
  }
])

// 方法
const getStatusType = (status) => {
  const statusMap = {
    '匹配中': 'warning',
    '已匹配': 'success',
    '已取消': 'info'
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

const viewDemandDetail = (demand) => {
  ElMessage.info(`查看需求: ${demand.title}`)
}

const viewOrderDetail = (order) => {
  router.push(`/purchaser/order-detail/${order.orderId}`)
}

const contactSupplier = (supplier) => {
  ElMessage.success(`联系供应商: ${supplier.name}`)
}

const viewSupplierDetail = (supplier) => {
  router.push(`/purchaser/supplier-info?id=${supplier.id}`)
}

onMounted(() => {
  // 初始化数据
  console.log('采购商工作台初始化完成')
})
</script>

<style scoped>
.purchaser-dashboard {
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
.stat-icon.total { background: linear-gradient(135deg, #909399, #a6a9ad); }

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

/* 推荐供应商 */
.recommend-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.supplier-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.supplier-card {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 20px;
  background: #f8fff8;
  border-radius: 8px;
  border: 1px solid #e8f5e8;
}

.supplier-avatar img {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  object-fit: cover;
}

.supplier-info {
  flex: 1;
}

.supplier-info h4 {
  margin: 0 0 8px 0;
  color: #1a5632;
  font-size: 16px;
}

.supplier-desc {
  color: #5a7255;
  font-size: 13px;
  margin-bottom: 8px;
  line-height: 1.4;
}

.supplier-stats {
  display: flex;
  gap: 15px;
  margin-bottom: 8px;
  font-size: 12px;
  color: #909399;
}

.supplier-tags {
  display: flex;
  gap: 5px;
  flex-wrap: wrap;
}

.supplier-actions {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .content-grid {
    grid-template-columns: 1fr;
  }

  .supplier-grid {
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

  .supplier-card {
    flex-direction: column;
    text-align: center;
  }
}
</style>