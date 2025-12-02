<template>
  <div class="supply-publish-page">
    <div class="page-header">
      <h1 class="page-title">发布供应信息</h1>
      <p class="page-desc">填写农产品供应信息，系统将推送匹配的大额采购需求</p>
    </div>

    <el-card shadow="hover" class="form-card">
      <el-form :model="supplyForm" label-width="140px">
        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="产品名称">
              <el-input v-model="supplyForm.productName" placeholder="例如：信丰脐橙" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品分类">
              <el-select v-model="supplyForm.category" placeholder="选择产品分类">
                <el-option label="特色果蔬" value="fruit" />
                <el-option label="粮食作物" value="grain" />
                <el-option label="中药材" value="medicine" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="24">
          <el-col :span="12">
            <el-form-item label="可供应数量">
              <el-input-number v-model="supplyForm.quantity" :min="100" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计量单位">
              <el-select v-model="supplyForm.unit">
                <el-option label="斤" value="jin" />
                <el-option label="公斤" value="kg" />
                <el-option label="吨" value="ton" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="产品描述">
          <el-input v-model="supplyForm.description" type="textarea" rows="3" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit">发布供应</el-button>
          <el-button>保存草稿</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()

const supplyForm = reactive({
  productName: '',
  category: '',
  quantity: 1000,
  unit: '斤',
  description: ''
})

const handleSubmit = () => {
  ElMessage.success('供应信息发布成功！')
  router.push('/supplier/dashboard')
}
</script>

<style scoped>
.supply-publish-page {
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

.form-card {
  border-radius: 12px;
  padding: 30px;
}
</style>