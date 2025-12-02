<template>
  <div class="order-list-page">
    <div class="page-header">
      <h1 class="page-title">我的订单</h1>
      <p class="page-desc">管理您的所有订单信息</p>
    </div>

    <!-- 筛选条件 -->
    <el-card shadow="hover" class="filter-card">
      <el-form :model="filterForm" inline>
        <el-form-item label="订单状态">
          <el-select v-model="filterForm.status" placeholder="全部状态">
            <el-option label="全部" value="" />
            <el-option label="待发货" value="pending" />
            <el-option label="已发货" value="shipped" />
            <el-option label="已完成" value="completed" />
            <el-option label="已取消" value="cancelled" />
          </el-select>
        </el-form-item>
        <el-form-item label="下单时间">
          <el-date-picker
              v-model="filterForm.dateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 订单列表 -->
    <el-card shadow="hover" class="table-card">
      <el-table :data="orderList" style="width: 100%">
        <el-table-column prop="orderId" label="订单编号" width="180" />
        <el-table-column prop="productName" label="产品名称" />
        <el-table-column prop="purchaser" label="采购商" width="120" />
        <el-table-column prop="quantity" label="数量" width="100" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="scope">¥{{ scope.row.amount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" width="180" />
        <el-table-column label="操作" width="150">
          <template #default="scope">
            <el-button type="text" @click="viewDetail(scope.row)">详情</el-button>
            <el-button
                v-if="scope.row.status === '待发货'"
                type="text"
                @click="handleShip(scope.row)"
            >
              发货
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :page-sizes="[10, 20, 50]"
            :total="total"
            layout="total, sizes, prev, pager, next, jumper"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const filterForm = reactive({
  status: '',
  dateRange: []
})

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(50)

const orderList = ref([
  {
    orderId: 'SO20240601001',
    productName: '特级赣南脐橙',
    purchaser: '江西农产品批发',
    quantity: '5000斤',
    amount: '28500',
    status: '待发货',
    createTime: '2024-06-01 09:15:00'
  },
  {
    orderId: 'SO20240528001',
    productName: '精品礼盒脐橙',
    purchaser: '南昌商超集团',
    quantity: '2000箱',
    amount: '48000',
    status: '已发货',
    createTime: '2024-05-28 16:45:00'
  },
  {
    orderId: 'SO20240525001',
    productName: '一级赣南脐橙',
    purchaser: '杭州水果连锁',
    quantity: '3000斤',
    amount: '29400',
    status: '已完成',
    createTime: '2024-05-25 14:20:00'
  }
])

const getStatusType = (status) => {
  const statusMap = {
    '待发货': 'warning',
    '已发货': 'primary',
    '已完成': 'success',
    '已取消': 'info'
  }
  return statusMap[status] || 'info'
}

const handleSearch = () => {
  ElMessage.info('执行搜索操作')
}

const handleReset = () => {
  filterForm.status = ''
  filterForm.dateRange = []
  ElMessage.info('已重置筛选条件')
}

const viewDetail = (order) => {
  ElMessage.info(`查看订单详情: ${order.orderId}`)
}

const handleShip = (order) => {
  ElMessageBox.confirm(
      `确认发货订单 ${order.orderId}？`,
      '发货确认',
      {
        confirmButtonText: '确认发货',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    order.status = '已发货'
    ElMessage.success('发货操作已确认')
  })
}
</script>

<style scoped>
.order-list-page {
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

.filter-card {
  margin-bottom: 20px;
  border-radius: 12px;
  padding: 20px;
}

.table-card {
  border-radius: 12px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}
</style>