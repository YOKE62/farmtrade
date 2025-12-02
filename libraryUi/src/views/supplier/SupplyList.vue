<template>
  <div class="supply-list-page">
    <div class="page-header">
      <h1 class="page-title">供应列表</h1>
      <p class="page-desc">管理您的所有供应信息</p>
    </div>

    <!-- 筛选条件 -->
    <el-card shadow="hover" class="filter-card">
      <el-form :model="filterForm" inline>
        <el-form-item label="产品分类">
          <el-select v-model="filterForm.category" placeholder="全部分类">
            <el-option label="全部" value="" />
            <el-option label="特色果蔬" value="fruit" />
            <el-option label="粮食作物" value="grain" />
            <el-option label="中药材" value="medicine" />
          </el-select>
        </el-form-item>
        <el-form-item label="供应状态">
          <el-select v-model="filterForm.status" placeholder="全部状态">
            <el-option label="全部" value="" />
            <el-option label="上架" value="online" />
            <el-option label="下架" value="offline" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 供应列表 -->
    <el-card shadow="hover" class="table-card">
      <el-table :data="supplyList" style="width: 100%">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="productName" label="产品名称" min-width="150" />
        <el-table-column prop="category" label="产品分类" width="120" />
        <el-table-column prop="quantity" label="供应数量" width="100" />
        <el-table-column prop="price" label="价格" width="120">
          <template #default="scope">¥{{ scope.row.price }}/{{ scope.row.unit }}</template>
        </el-table-column>
        <el-table-column prop="stock" label="当前库存" width="100">
          <template #default="scope">{{ scope.row.stock }}{{ scope.row.unit }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === '上架' ? 'success' : 'info'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="updateTime" label="更新时间" width="180" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="text" @click="editSupply(scope.row)">编辑</el-button>
            <el-button
                v-if="scope.row.status === '上架'"
                type="text"
                @click="toggleStatus(scope.row)"
            >
              下架
            </el-button>
            <el-button
                v-else
                type="text"
                @click="toggleStatus(scope.row)"
            >
              上架
            </el-button>
            <el-button type="text" @click="viewStats(scope.row)">数据</el-button>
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
import { ElMessage } from 'element-plus'

const filterForm = reactive({
  category: '',
  status: ''
})

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(35)

const supplyList = ref([
  {
    id: 1,
    productName: '特级赣南脐橙',
    category: '特色果蔬',
    quantity: '15000斤',
    price: '12.8',
    unit: '斤',
    stock: 15000,
    status: '上架',
    updateTime: '2024-06-01 10:30:00'
  },
  {
    id: 2,
    productName: '一级赣南脐橙',
    category: '特色果蔬',
    quantity: '8000斤',
    price: '9.8',
    unit: '斤',
    stock: 8000,
    status: '上架',
    updateTime: '2024-05-30 14:20:00'
  },
  {
    id: 3,
    productName: '精品礼盒脐橙',
    category: '特色果蔬',
    quantity: '500盒',
    price: '25.0',
    unit: '盒',
    stock: 500,
    status: '下架',
    updateTime: '2024-05-28 09:15:00'
  },
  {
    id: 4,
    productName: '信丰脐橙',
    category: '特色果蔬',
    quantity: '20000斤',
    price: '11.5',
    unit: '斤',
    stock: 18000,
    status: '上架',
    updateTime: '2024-05-25 16:45:00'
  }
])

const handleSearch = () => {
  ElMessage.info('执行搜索操作')
}

const handleReset = () => {
  filterForm.category = ''
  filterForm.status = ''
  ElMessage.info('已重置筛选条件')
}

const editSupply = (supply) => {
  ElMessage.info(`编辑供应: ${supply.productName}`)
}

const toggleStatus = (supply) => {
  supply.status = supply.status === '上架' ? '下架' : '上架'
  ElMessage.success(`已${supply.status === '上架' ? '上架' : '下架'}供应`)
}

const viewStats = (supply) => {
  ElMessage.info(`查看数据: ${supply.productName}`)
}
</script>

<style scoped>
.supply-list-page {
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