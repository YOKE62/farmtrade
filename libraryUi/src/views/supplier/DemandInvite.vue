<template>
  <div class="demand-invite-page">
    <div class="page-header">
      <h1 class="page-title">需求邀请</h1>
      <p class="page-desc">基于您的供应信息，系统匹配的大额采购整合需求</p>
    </div>

    <!-- 筛选条件 -->
    <el-card shadow="hover" class="filter-card">
      <el-form :model="filterForm" inline>
        <el-form-item label="邀请状态">
          <el-select v-model="filterForm.status" placeholder="全部状态">
            <el-option label="全部" value="" />
            <el-option label="待响应" value="pending" />
            <el-option label="已接受" value="accepted" />
            <el-option label="已拒绝" value="rejected" />
          </el-select>
        </el-form-item>
        <el-form-item label="产品分类">
          <el-select v-model="filterForm.category" placeholder="全部分类">
            <el-option label="全部" value="" />
            <el-option label="特色果蔬" value="fruit" />
            <el-option label="粮食作物" value="grain" />
            <el-option label="中药材" value="medicine" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 邀请列表 -->
    <div class="invite-list">
      <el-card
          shadow="hover"
          class="list-card"
          v-for="invite in filteredInvites"
          :key="invite.id"
      >
        <div class="invite-header">
          <div class="invite-info">
            <h3 class="invite-title">
              需求邀请：{{ invite.demandTitle }}
              <el-tag :type="getStatusType(invite.status)" class="ml-10">
                {{ getStatusText(invite.status) }}
              </el-tag>
            </h3>
            <p class="invite-meta">
              采购商：{{ invite.purchaser }} |
              分配数量：{{ invite.allocatedQuantity }} |
              邀请时间：{{ invite.createTime }}
            </p>
          </div>
          <div class="invite-actions" v-if="invite.status === 'pending'">
            <el-button type="success" size="small" @click="handleAccept(invite)">接受</el-button>
            <el-button type="danger" size="small" @click="handleReject(invite)">拒绝</el-button>
          </div>
          <div class="invite-result" v-else>
            <el-tag :type="invite.status === 'accepted' ? 'success' : 'info'">
              {{ getStatusText(invite.status) }}
            </el-tag>
          </div>
        </div>

        <div class="invite-detail">
          <el-row :gutter="20">
            <el-col :span="12">
              <div class="detail-group">
                <h4 class="detail-title">需求详情</h4>
                <ul class="detail-list">
                  <li><span class="label">产品品类：</span>{{ invite.category }}</li>
                  <li><span class="label">需求总量：</span>{{ invite.totalQuantity }}</li>
                  <li><span class="label">质量要求：</span>{{ invite.qualityGrade }}</li>
                  <li><span class="label">报价范围：</span>¥{{ invite.minPrice }} - ¥{{ invite.maxPrice }}</li>
                </ul>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="detail-group">
                <h4 class="detail-title">分配给您的份额</h4>
                <ul class="detail-list">
                  <li><span class="label">分配数量：</span>{{ invite.allocatedQuantity }}</li>
                  <li><span class="label">建议报价：</span>¥{{ invite.suggestedPrice }}</li>
                  <li><span class="label">预计收益：</span>¥{{ invite.expectedProfit }}</li>
                  <li><span class="label">交付要求：</span>{{ invite.deliveryReq }}</li>
                </ul>
              </div>
            </el-col>
          </el-row>
        </div>
      </el-card>
    </div>

    <!-- 空状态 -->
    <el-empty v-if="filteredInvites.length === 0" description="暂无需求邀请">
      <p>系统会根据您的供应信息自动匹配采购需求</p>
    </el-empty>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const filterForm = reactive({
  status: '',
  category: ''
})

const inviteList = ref([
  {
    id: 1,
    demandTitle: '采购信丰脐橙5000斤',
    purchaser: '江西农产品批发有限公司',
    category: '特色果蔬',
    totalQuantity: '10000斤',
    allocatedQuantity: '5000斤',
    qualityGrade: '特级',
    minPrice: '5.5',
    maxPrice: '6.0',
    suggestedPrice: '5.8',
    expectedProfit: '29000.00',
    deliveryReq: '冷链运输，精美礼盒包装',
    status: 'pending',
    createTime: '2024-06-01 10:30:00'
  },
  {
    id: 2,
    demandTitle: '采购精品脐橙2000箱',
    purchaser: '南昌商超集团',
    category: '特色果蔬',
    totalQuantity: '5000箱',
    allocatedQuantity: '2000箱',
    qualityGrade: '一级',
    minPrice: '22',
    maxPrice: '26',
    suggestedPrice: '24',
    expectedProfit: '48000.00',
    deliveryReq: '礼盒包装，每箱10斤',
    status: 'accepted',
    createTime: '2024-05-30 14:20:00'
  },
  {
    id: 3,
    demandTitle: '采购中药材元胡300斤',
    purchaser: '江西中医药集团',
    category: '中药材',
    totalQuantity: '500斤',
    allocatedQuantity: '300斤',
    qualityGrade: '一级',
    minPrice: '90',
    maxPrice: '95',
    suggestedPrice: '92',
    expectedProfit: '27600.00',
    deliveryReq: '防潮包装，附质检报告',
    status: 'rejected',
    createTime: '2024-05-28 09:15:00'
  }
])

const filteredInvites = computed(() => {
  let filtered = inviteList.value

  if (filterForm.status) {
    filtered = filtered.filter(item => item.status === filterForm.status)
  }

  if (filterForm.category) {
    filtered = filtered.filter(item => item.category.includes(filterForm.category))
  }

  return filtered
})

const getStatusType = (status) => {
  const statusMap = {
    'pending': 'warning',
    'accepted': 'success',
    'rejected': 'info'
  }
  return statusMap[status] || 'info'
}

const getStatusText = (status) => {
  const statusMap = {
    'pending': '待响应',
    'accepted': '已接受',
    'rejected': '已拒绝'
  }
  return statusMap[status] || '未知'
}

const handleSearch = () => {
  ElMessage.info('执行搜索操作')
}

const handleReset = () => {
  filterForm.status = ''
  filterForm.category = ''
  ElMessage.info('已重置筛选条件')
}

const handleAccept = (invite) => {
  ElMessageBox.confirm(
      `确认接受需求邀请 "${invite.demandTitle}"？`,
      '接受确认',
      {
        confirmButtonText: '确认接受',
        cancelButtonText: '取消',
        type: 'success'
      }
  ).then(() => {
    invite.status = 'accepted'
    ElMessage.success('需求邀请已接受')
  })
}

const handleReject = (invite) => {
  ElMessageBox.confirm(
      `确认拒绝需求邀请 "${invite.demandTitle}"？`,
      '拒绝确认',
      {
        confirmButtonText: '确认拒绝',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    invite.status = 'rejected'
    ElMessage.info('需求邀请已拒绝')
  })
}
</script>

<style scoped>
.demand-invite-page {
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

.invite-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.list-card {
  border-radius: 12px;
  padding: 20px;
}

.invite-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 20px;
}

.invite-title {
  font-size: 18px;
  font-weight: 600;
  color: #1a5632;
  display: flex;
  align-items: center;
  margin: 0;
}

.ml-10 {
  margin-left: 10px;
}

.invite-meta {
  color: #5a7255;
  font-size: 13px;
  margin-top: 5px;
  margin-bottom: 0;
}

.invite-actions {
  display: flex;
  gap: 10px;
}

.invite-result {
  display: flex;
  align-items: center;
}

.invite-detail {
  margin-top: 20px;
}

.detail-group {
  background-color: #f8fff8;
  border-radius: 8px;
  padding: 15px;
}

.detail-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a5632;
  margin-bottom: 10px;
}

.detail-list {
  list-style: none;
  padding: 0;
  margin: 0;
  line-height: 2;
}

.detail-list li {
  display: flex;
}

.label {
  color: #5a7255;
  font-weight: 500;
  display: inline-block;
  width: 100px;
  flex-shrink: 0;
}
</style>