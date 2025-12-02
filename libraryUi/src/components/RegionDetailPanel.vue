<template>
  <div class="region-detail-panel" v-if="region">
    <div class="region-header">
      <h3>{{ region.name }}地区农产品概况</h3>
      <el-tag type="success">共{{ region.productCount }}个产品</el-tag>
    </div>

    <div class="main-products">
      <h4>主要特色产品</h4>
      <div class="products-tags">
        <el-tag
            v-for="product in region.mainProducts"
            :key="product"
            type="primary"
            size="large"
        >
          {{ product }}
        </el-tag>
      </div>
    </div>

    <div class="region-stats">
      <el-row :gutter="20">
        <el-col :span="8">
          <div class="stat-item">
            <div class="stat-value">45</div>
            <div class="stat-label">活跃供应商</div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="stat-item">
            <div class="stat-value">1,200</div>
            <div class="stat-label">月交易额(万元)</div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="stat-item">
            <div class="stat-value">98%</div>
            <div class="stat-label">履约率</div>
          </div>
        </el-col>
      </el-row>
    </div>

    <div class="action-buttons">
      <el-button type="primary" @click="viewRegionProducts">
        查看该地区所有产品
      </el-button>
      <el-button @click="contactRegionSuppliers">
        联系地区供应商
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ElMessage } from 'element-plus'

interface Region {
  id: number
  name: string
  productCount: number
  mainProducts: string[]
}

interface Props {
  region: Region | null
}

defineProps<Props>()

const viewRegionProducts = () => {
  ElMessage.info('跳转到地区产品列表页面')
}

const contactRegionSuppliers = () => {
  ElMessage.info('打开供应商联系对话框')
}
</script>

<style scoped>
.region-detail-panel {
  padding: 20px 0;
}

.region-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e4e7ed;
}

.region-header h3 {
  margin: 0;
  color: #2d3748;
}

.main-products {
  margin-bottom: 24px;
}

.main-products h4 {
  margin-bottom: 12px;
  color: #2d3748;
}

.products-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.region-stats {
  margin-bottom: 24px;
  padding: 20px;
  background: #f8fafc;
  border-radius: 8px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #718096;
}

.action-buttons {
  display: flex;
  gap: 12px;
  justify-content: center;
}
</style>