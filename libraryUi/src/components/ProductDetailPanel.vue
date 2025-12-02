<template>
  <div class="product-detail-panel" v-if="product">
    <div class="detail-header">
      <h3>{{ product.name }}</h3>
      <el-tag :type="purchasable ? 'success' : 'info'">
        {{ purchasable ? '支持采购' : '仅限浏览' }}
      </el-tag>
    </div>

    <div class="detail-content">
      <div class="product-basic-info">
        <h4>产品信息</h4>
        <el-descriptions :column="2" border>
          <el-descriptions-item label="产地">{{ product.origin }}</el-descriptions-item>
          <el-descriptions-item label="特色">{{ product.feature }}</el-descriptions-item>
          <el-descriptions-item label="描述" :span="2">{{ product.description }}</el-descriptions-item>
        </el-descriptions>
      </div>

      <div class="action-section" v-if="!purchasable">
        <el-alert
            title="当前区域暂不支持采购"
            description="平台目前专注于江西农产品采购业务，其他地区产品仅供展示参考"
            type="info"
            :closable="false"
        />
        <div class="suggestion">
          <p>如果您对江西农产品采购感兴趣，欢迎 <el-button type="primary" link>联系我们</el-button></p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
interface Props {
  product: any
  purchasable?: boolean
}

defineProps<Props>()
</script>

<style scoped>
.product-detail-panel {
  padding: 20px 0;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e4e7ed;
}

.detail-header h3 {
  margin: 0;
  color: #2d3748;
}

.detail-content {
  space-y: 24px;
}

.product-basic-info h4 {
  margin-bottom: 16px;
  color: #2d3748;
}

.action-section {
  margin-top: 24px;
}

.suggestion {
  margin-top: 16px;
  text-align: center;
  color: #718096;
}
</style>