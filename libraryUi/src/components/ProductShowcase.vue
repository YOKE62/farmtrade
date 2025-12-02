<template>
  <div class="product-showcase">
    <div class="showcase-header">
      <div class="procurement-status">
        <el-tag v-if="purchasable" type="success">支持采购</el-tag>
        <el-tag v-else type="info">仅限浏览</el-tag>
      </div>
    </div>

    <div class="products-container">
      <div
          v-for="product in categoryProducts"
          :key="product.id"
          class="showcase-product-card"
      >
        <div class="product-image">
          <img :src="product.image" :alt="product.name" />
          <div class="region-badge">{{ product.region }}</div>
        </div>

        <div class="product-content">
          <h4>{{ product.name }}</h4>
          <p class="product-description">{{ product.description }}</p>

          <div class="product-specs">
            <div class="spec-item">
              <span class="spec-label">价格:</span>
              <span class="spec-value price">¥{{ product.price }}/kg</span>
            </div>
            <div class="spec-item">
              <span class="spec-label">供应商:</span>
              <span class="spec-value">{{ product.supplierCount }}家</span>
            </div>
            <div class="spec-item">
              <span class="spec-label">月销量:</span>
              <span class="spec-value">{{ product.monthlySales }}kg</span>
            </div>
          </div>

          <div class="product-tags">
            <el-tag
                v-for="tag in product.tags"
                :key="tag"
                size="small"
                :type="getTagType(tag)"
            >
              {{ tag }}
            </el-tag>
          </div>

          <div class="product-actions">
            <el-button type="primary" size="small" @click="viewProductDetail(product)">
              查看详情
            </el-button>
            <el-button size="small" @click="contactSupplier(product)">
              联系供应商
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <div class="empty-state" v-if="categoryProducts.length === 0">
      <el-empty description="暂无该品类产品数据" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

interface Product {
  id: number
  name: string
  description: string
  price: number
  image: string
  region: string
  supplierCount: number
  monthlySales: number
  tags: string[]
}

interface Props {
  category: string
}

const props = defineProps<Props>()

// 模拟产品数据
const allProducts = ref<Record<string, Product[]>>({
  gannan_orange: [
    {
      id: 1,
      name: '特级赣南脐橙',
      description: '精选特级赣南脐橙，果径85mm以上，甜度13°以上，果肉细腻多汁',
      price: 12.8,
      image: '/src/assets/products/gannan-orange-premium.jpg',
      region: '赣州',
      supplierCount: 23,
      monthlySales: 15000,
      tags: ['特级', '地理标志', '当季', '甜度高']
    },
    {
      id: 2,
      name: '一级赣南脐橙',
      description: '优质一级赣南脐橙，果径75-85mm，酸甜适中，性价比高',
      price: 8.5,
      image: '/src/assets/products/gannan-orange-grade1.jpg',
      region: '赣州',
      supplierCount: 45,
      monthlySales: 28000,
      tags: ['一级', '地理标志', '畅销', '性价比']
    }
  ],
  nanfeng_tangerine: [
    {
      id: 3,
      name: '南丰蜜桔礼盒装',
      description: '精品南丰蜜桔礼盒装，皮薄核少，汁多无渣，送礼佳品',
      price: 15.6,
      image: '/src/assets/products/nanfeng-tangerine-gift.jpg',
      region: '抚州',
      supplierCount: 18,
      monthlySales: 8900,
      tags: ['礼盒装', '地理标志', '甜度高', '无核']
    }
  ],
  wuyuan_tea: [
    {
      id: 4,
      name: '婺源明前绿茶',
      description: '婺源高山明前绿茶，一芽一叶，香气鲜爽，汤色清澈',
      price: 280,
      image: '/src/assets/products/wuyuan-tea-spring.jpg',
      region: '上饶',
      supplierCount: 12,
      monthlySales: 450,
      tags: ['明前茶', '有机', '高山茶', '春茶']
    }
  ]
})

const categoryInfo = {
  gannan_orange: {
    name: '赣南脐橙',
    description: '中国国家地理标志产品，以其果大形正、橙红鲜艳、肉质脆嫩、酸甜适口而闻名'
  },
  nanfeng_tangerine: {
    name: '南丰蜜桔',
    description: '江西省南丰县特产，中国国家地理标志产品，素有"桔中之王"美誉'
  },
  wuyuan_tea: {
    name: '婺源绿茶',
    description: '江西婺源县特产，中国国家地理标志产品，以其"颜色碧而天然，口味香而浓郁"著称'
  }
}

const categoryName = computed(() => {
  return categoryInfo[props.category as keyof typeof categoryInfo]?.name || '特色产品'
})

const categoryDescription = computed(() => {
  return categoryInfo[props.category as keyof typeof categoryInfo]?.description || '江西优质农产品'
})

const categoryProducts = computed(() => {
  return allProducts.value[props.category] || []
})

const getTagType = (tag: string) => {
  const typeMap: Record<string, string> = {
    '特级': 'danger',
    '一级': 'warning',
    '地理标志': 'success',
    '当季': 'primary',
    '甜度高': 'success',
    '畅销': 'danger',
    '性价比': 'info',
    '礼盒装': 'warning',
    '无核': 'success',
    '明前茶': 'danger',
    '有机': 'success',
    '高山茶': 'info',
    '春茶': 'primary'
  }
  return typeMap[tag] || 'info'
}

const viewProductDetail = (product: Product) => {
  ElMessage.info(`查看${product.name}详情`)
}

const contactSupplier = (product: Product) => {
  ElMessage.info(`联系${product.name}供应商`)
}

onMounted(() => {
  console.log(`加载${categoryName.value}产品数据`)
})
</script>

<style scoped>
.product-showcase {
  padding: 20px 0;
}

.showcase-header {
  text-align: center;
  margin-bottom: 32px;
}

.showcase-header h3 {
  margin: 0 0 8px 0;
  color: #2d3748;
  font-size: 24px;
}

.showcase-header p {
  margin: 0;
  color: #718096;
  font-size: 16px;
  max-width: 600px;
  margin: 0 auto;
}

.products-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 24px;
}

.showcase-product-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
}

.showcase-product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.product-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.region-badge {
  position: absolute;
  top: 12px;
  left: 12px;
  background: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.product-content {
  padding: 20px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.product-content h4 {
  margin: 0 0 8px 0;
  color: #2d3748;
  font-size: 18px;
}

.product-description {
  color: #718096;
  font-size: 14px;
  line-height: 1.4;
  margin-bottom: 16px;
  flex: 1;
}

.product-specs {
  margin-bottom: 16px;
}

.spec-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 6px;
}

.spec-label {
  color: #718096;
  font-size: 14px;
}

.spec-value {
  color: #2d3748;
  font-weight: 500;
}

.spec-value.price {
  color: #e53e3e;
  font-weight: bold;
  font-size: 16px;
}

.product-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-bottom: 16px;
}

.product-actions {
  display: flex;
  gap: 8px;
}

.empty-state {
  padding: 60px 0;
}

@media (max-width: 768px) {
  .products-container {
    grid-template-columns: 1fr;
  }

  .showcase-product-card {
    margin-bottom: 16px;
  }
}
</style>