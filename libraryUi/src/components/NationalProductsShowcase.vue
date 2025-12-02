<template>
  <div class="national-products-showcase">
    <div class="region-filter">
      <el-radio-group v-model="selectedRegion" size="large">
        <el-radio-button label="all">全部</el-radio-button>
        <el-radio-button label="east">华东</el-radio-button>
        <el-radio-button label="south">华南</el-radio-button>
        <el-radio-button label="north">华北</el-radio-button>
        <el-radio-button label="west">西部</el-radio-button>
        <el-radio-button label="northeast">东北</el-radio-button>
      </el-radio-group>
    </div>

    <div class="products-grid">
      <div
          v-for="product in filteredProducts"
          :key="product.id"
          class="product-card view-only"
      >
        <div class="product-image">
          <div class="image-placeholder">
            <el-icon size="48"><Picture /></el-icon>
          </div>
          <div class="region-badge">{{ product.region }}</div>
          <div class="view-only-overlay">
            <el-tag type="info" size="small">仅限浏览</el-tag>
          </div>
        </div>

        <div class="product-info">
          <h4>{{ product.name }}</h4>
          <p class="product-desc">{{ product.description }}</p>
          <div class="product-specs">
            <div class="spec-item">
              <span class="spec-label">产地:</span>
              <span class="spec-value">{{ product.origin }}</span>
            </div>
            <div class="spec-item">
              <span class="spec-label">特色:</span>
              <span class="spec-value">{{ product.feature }}</span>
            </div>
          </div>

          <div class="product-tags">
            <el-tag
                v-for="tag in product.tags"
                :key="tag"
                size="small"
                type="info"
            >
              {{ tag }}
            </el-tag>
          </div>

          <div class="product-actions">
            <el-button type="info" size="small" disabled>
              <el-icon><View /></el-icon>
              仅限浏览
            </el-button>
            <el-button size="small" @click="showProductDetail(product)">
              查看详情
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <!-- 产品详情对话框 -->
    <el-dialog
        v-model="showDetailDialog"
        :title="selectedProduct?.name"
        width="600px"
    >
      <product-detail-panel
          :product="selectedProduct"
          :purchasable="false"
      />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { Picture, View } from '@element-plus/icons-vue'
import ProductDetailPanel from './ProductDetailPanel.vue'

interface NationalProduct {
  id: number
  name: string
  description: string
  region: string
  origin: string
  feature: string
  tags: string[]
  regionGroup: string
}

const selectedRegion = ref('all')
const showDetailDialog = ref(false)
const selectedProduct = ref<NationalProduct | null>(null)

// 模拟全国特色农产品数据
const nationalProducts = ref<NationalProduct[]>([
  {
    id: 1,
    name: '阳澄湖大闸蟹',
    description: '江苏省苏州市特产，中国国家地理标志产品，蟹肉鲜美，膏黄丰满',
    region: '江苏',
    origin: '苏州阳澄湖',
    feature: '青背白肚，金爪黄毛',
    tags: ['地理标志', '时令', '水产'],
    regionGroup: 'east'
  },
  {
    id: 2,
    name: '西湖龙井',
    description: '浙江省杭州市特产，中国十大名茶之一，以色翠、香郁、味甘、形美四绝著称',
    region: '浙江',
    origin: '杭州西湖',
    feature: '扁平光滑，色泽嫩绿',
    tags: ['名茶', '春茶', '地理标志'],
    regionGroup: 'east'
  },
  {
    id: 3,
    name: '烟台苹果',
    description: '山东省烟台市特产，以果形端正、色泽鲜艳、果肉脆嫩、酸甜适口闻名',
    region: '山东',
    origin: '烟台',
    feature: '皮薄汁多，肉质细腻',
    tags: ['地理标志', '水果', '脆甜'],
    regionGroup: 'east'
  },
  {
    id: 4,
    name: '宁夏枸杞',
    description: '宁夏回族自治区特产，粒大饱满，皮薄肉厚，味道甘甜，营养丰富',
    region: '宁夏',
    origin: '中卫',
    feature: '粒大饱满，色泽鲜红',
    tags: ['药材', '地理标志', '滋补'],
    regionGroup: 'west'
  },
  {
    id: 5,
    name: '新疆哈密瓜',
    description: '新疆维吾尔自治区特产，果肉丰厚，清脆爽口，甜度极高',
    region: '新疆',
    origin: '哈密',
    feature: '网纹美观，香甜多汁',
    tags: ['地理标志', '甜度高', '水果'],
    regionGroup: 'west'
  },
  {
    id: 6,
    name: '黑龙江五常大米',
    description: '黑龙江省五常市特产，米粒均匀，色泽光亮，醇厚绵长，芳香四溢',
    region: '黑龙江',
    origin: '五常',
    feature: '米香浓郁，口感绵软',
    tags: ['地理标志', '粮油', '优质'],
    regionGroup: 'northeast'
  }
])

const filteredProducts = computed(() => {
  if (selectedRegion.value === 'all') {
    return nationalProducts.value
  }
  return nationalProducts.value.filter(product => product.regionGroup === selectedRegion.value)
})

const showProductDetail = (product: NationalProduct) => {
  selectedProduct.value = product
  showDetailDialog.value = true
}
</script>

<style scoped>
.national-products-showcase {
  padding: 20px 0;
}

.region-filter {
  text-align: center;
  margin-bottom: 30px;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.product-card.view-only {
  position: relative;
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  opacity: 0.9;
}

.product-card.view-only:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
}

.product-image {
  position: relative;
  height: 160px;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}

.view-only-overlay {
  position: absolute;
  top: 8px;
  right: 8px;
}

.region-badge {
  position: absolute;
  top: 8px;
  left: 8px;
  background: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.product-info {
  padding: 16px;
}

.product-info h4 {
  margin: 0 0 8px 0;
  color: #2d3748;
  font-size: 16px;
}

.product-desc {
  color: #718096;
  font-size: 14px;
  line-height: 1.4;
  margin-bottom: 12px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.product-specs {
  margin-bottom: 12px;
}

.spec-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 4px;
  font-size: 14px;
}

.spec-label {
  color: #718096;
}

.spec-value {
  color: #2d3748;
  font-weight: 500;
}

.product-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  margin-bottom: 16px;
}

.product-actions {
  display: flex;
  gap: 8px;
}

@media (max-width: 768px) {
  .products-grid {
    grid-template-columns: 1fr;
  }

  .region-filter {
    overflow-x: auto;
  }
}
</style>