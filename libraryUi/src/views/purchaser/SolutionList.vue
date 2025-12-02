<template>
  <div class="solution-list-page">
    <!-- 公共导航栏 -->
    <Navbar />

    <!-- 主体内容 -->
    <main class="main-container">
      <div class="page-header">
        <h1 class="page-title">智能匹配方案</h1>
        <p class="page-desc">基于您的采购需求，系统已生成以下最优组合方案</p>
      </div>

      <!-- 筛选栏 -->
      <div class="filter-bar">
        <el-card shadow="hover" class="filter-card">
          <el-row :gutter="24">
            <el-col :span="6">
              <el-form-item label="需求状态">
                <el-select v-model="filterForm.status" placeholder="全部状态" class="w-full">
                  <el-option label="待确认" value="pending" />
                  <el-option label="已确认" value="confirmed" />
                  <el-option label="已拒绝" value="rejected" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="生成时间">
                <el-date-picker
                    v-model="filterForm.timeRange"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="产品品类">
                <el-select v-model="filterForm.category" placeholder="全部品类" class="w-full">
                  <el-option label="粮食作物" value="C001" />
                  <el-option label="特色果蔬" value="C002" />
                  <el-option label="中药材" value="C003" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <div class="filter-btns">
                <el-button type="primary" @click="handleSearch">查询</el-button>
                <el-button type="text" @click="handleReset">重置</el-button>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </div>

      <!-- 方案列表 -->
      <div class="solution-table mt-20">
        <el-card shadow="hover" class="table-card">
          <el-table
              :data="solutionList"
              border
              stripe
              class="w-full"
              :header-cell-style="{ background: '#f8fff8', color: '#1a5632' }"
          >
            <el-table-column label="方案ID" prop="id" width="120" />
            <el-table-column label="关联需求" width="200">
              <template #default="scope">
                <div class="demand-info">
                  <div class="demand-title">{{ scope.row.demandTitle }}</div>
                  <div class="demand-meta">
                    <span class="category">{{ scope.row.category }}</span>
                    <span class="quantity">{{ scope.row.quantity }} {{ scope.row.unit }}</span>
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="供应商数量" prop="supplierCount" width="120" />
            <el-table-column label="方案类型" width="120">
              <template #default="scope">
                <el-tag
                    :type="scope.row.type === 'price' ? 'success' : scope.row.type === 'distance' ? 'primary' : 'warning'"
                >
                  {{ scope.row.type === 'price' ? '价格优先' : scope.row.type === 'distance' ? '就近优先' : '质量优先' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="总成本" prop="totalCost" width="120">
              <template #default="scope">
                <span class="cost">¥{{ scope.row.totalCost }}</span>
              </template>
            </el-table-column>
            <el-table-column label="生成时间" prop="createTime" width="180" />
            <el-table-column label="状态" width="120">
              <template #default="scope">
                <el-tag
                    :type="scope.row.status === 'pending' ? 'warning' : scope.row.status === 'confirmed' ? 'success' : 'danger'"
                >
                  {{ scope.row.status === 'pending' ? '待确认' : scope.row.status === 'confirmed' ? '已确认' : '已拒绝' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="200">
              <template #default="scope">
                <el-button
                    type="primary"
                    size="small"
                    @click="goToSolutionDetail(scope.row.id)"
                >
                  查看详情
                </el-button>
                <el-button
                    v-if="scope.row.status === 'pending'"
                    type="success"
                    size="small"
                    @click="handleConfirmSolution(scope.row.id)"
                >
                  确认方案
                </el-button>
                <el-button
                    v-if="scope.row.status === 'pending'"
                    type="danger"
                    size="small"
                    @click="handleRejectSolution(scope.row.id)"
                >
                  拒绝
                </el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 分页 -->
          <div class="pagination mt-20">
            <el-pagination
                @size-change="handleSizeChange"
                @current-change="handleCurrentChange"
                :current-page="currentPage"
                :page-sizes="[10, 20, 50]"
                :page-size="pageSize"
                layout="total, sizes, prev, pager, next, jumper"
                :total="totalCount"
            />
          </div>
        </el-card>
      </div>
    </main>

    <!-- 公共页脚 -->
    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()

// 筛选条件
const filterForm = reactive({
  status: '',
  timeRange: [],
  category: ''
})

// 分页数据
const currentPage = ref(1)
const pageSize = ref(10)
const totalCount = ref(28) // 模拟总条数

// 模拟方案列表数据
const solutionList = ref([
  {
    id: 'SOL20240601001',
    demandTitle: '采购信丰脐橙10000斤',
    category: '特色果蔬',
    quantity: '10000',
    unit: '斤',
    supplierCount: 2,
    type: 'price', // price:价格优先, distance:就近优先, quality:质量优先
    totalCost: '58000.00',
    createTime: '2024-06-01 10:30:00',
    status: 'pending' // pending:待确认, confirmed:已确认, rejected:已拒绝
  },
  {
    id: 'SOL20240601002',
    demandTitle: '采购樟树元胡500斤',
    category: '中药材',
    quantity: '500',
    unit: '斤',
    supplierCount: 1,
    type: 'quality',
    totalCost: '47500.00',
    createTime: '2024-06-01 14:15:00',
    status: 'confirmed'
  },
  {
    id: 'SOL20240601003',
    demandTitle: '采购余江富硒大米30000斤',
    category: '粮食作物',
    quantity: '30000',
    unit: '斤',
    supplierCount: 3,
    type: 'distance',
    totalCost: '135000.00',
    createTime: '2024-06-01 09:45:00',
    status: 'rejected'
  }
])

// 方法
const handleSearch = () => {
  // 模拟筛选逻辑
  ElMessage.info('筛选条件已应用（开发中）')
}

const handleReset = () => {
  filterForm.status = ''
  filterForm.timeRange = []
  filterForm.category = ''
  ElMessage.info('筛选条件已重置')
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
}

const goToSolutionDetail = (solutionId: string) => {
  router.push(`/purchaser/solution-detail/${solutionId}`)
}

const handleConfirmSolution = (solutionId: string) => {
  // 模拟确认方案
  const solution = solutionList.value.find(item => item.id === solutionId)
  if (solution) {
    solution.status = 'confirmed'
    ElMessage.success(`方案${solutionId}已确认，将自动生成订单`)
    // 跳转至订单详情页
    setTimeout(() => {
      router.push(`/purchaser/order-detail/ORD${solutionId.slice(3)}`)
    }, 1500)
  }
}

const handleRejectSolution = (solutionId: string) => {
  // 模拟拒绝方案
  const solution = solutionList.value.find(item => item.id === solutionId)
  if (solution) {
    solution.status = 'rejected'
    ElMessage.success(`方案${solutionId}已拒绝`)
  }
}
</script>

<style scoped>
.solution-list-page {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: #f8fff8;
  min-height: 100vh;
}

.main-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 30px 20px;
}

.page-header { margin-bottom: 30px; }
.page-title { font-size: 28px; font-weight: bold; color: #1a5632; margin-bottom: 8px; }
.page-desc { color: #5a7255; font-size: 15px; }

.filter-card { background-color: white; border-radius: 12px; padding: 20px; }
.filter-btns { display: flex; gap: 10px; }

.mt-20 { margin-top: 20px; }
.table-card { background-color: white; border-radius: 12px; padding: 20px; }

.demand-info { line-height: 1.5; }
.demand-title { font-weight: 500; color: #1a5632; }
.demand-meta { font-size: 12px; color: #5a7255; margin-top: 4px; }
.demand-meta .category { margin-right: 10px; }

.cost { font-weight: bold; color: #e6a23c; }

.pagination { display: flex; justify-content: center; }

/* 响应式 */
@media (max-width: 1024px) {
  .el-table { font-size: 12px; }
  .el-table-column { width: auto !important; }
}
</style>