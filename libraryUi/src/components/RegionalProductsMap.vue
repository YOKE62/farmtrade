<template>
  <div class="regional-products-map">
    <div class="map-container">
      <!-- 简化版地图展示 - 实际项目中可以集成百度地图或Mapbox -->
      <div class="simplified-map">
        <div class="map-header">
          <h3>江西县域农产品分布图</h3>
          <el-select v-model="selectedCategory" placeholder="选择品类" style="width: 200px">
            <el-option
                v-for="item in categories"
                :key="item.value"
                :label="item.label"
                :value="item.value"
            />
          </el-select>
        </div>

        <div class="map-content">
          <!-- 模拟江西地图区域 -->
          <div class="jiangxi-map">
            <div
                v-for="region in regions"
                :key="region.id"
                :class="['region-item', { active: region.active }]"
                :style="region.style"
                @mouseenter="showRegionInfo(region)"
                @click="selectRegion(region)"
            >
              <div class="region-name">{{ region.name }}</div>
              <div class="product-count">{{ region.productCount }}个产品</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 区域产品列表 -->
    <div class="products-list">
      <h4>{{ selectedRegion ? selectedRegion.name + '特色产品' : '热门农产品' }}</h4>
      <div class="products-grid">
        <div
            v-for="product in displayedProducts"
            :key="product.id"
            class="product-card"
        >
          <div class="product-image">
            <img :src="product.image" :alt="product.name" />
            <div class="product-badge">{{ product.region }}</div>
          </div>
          <div class="product-info">
            <h5>{{ product.name }}</h5>
            <p class="product-desc">{{ product.description }}</p>
            <div class="product-stats">
              <span class="price">¥{{ product.price }}/kg</span>
              <span class="suppliers">{{ product.supplierCount }}家供应商</span>
            </div>
            <div class="product-tags">
              <el-tag
                  v-for="tag in product.tags"
                  :key="tag"
                  size="small"
                  :type="tagTypes[tag]"
              >
                {{ tag }}
              </el-tag>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 区域信息弹窗 -->
    <el-dialog
        v-model="showRegionDialog"
        :title="selectedRegion ? selectedRegion.name + '农产品信息' : ''"
        width="600px"
    >
      <region-detail-panel :region="selectedRegion" v-if="selectedRegion" />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import RegionDetailPanel from './RegionDetailPanel.vue'

interface Region {
  id: number
  name: string
  style: {
    left: string
    top: string
    width: string
    height: string
  }
  productCount: number
  active: boolean
  mainProducts: string[]
}

interface Product {
  id: number
  name: string
  description: string
  price: number
  image: string
  region: string
  supplierCount: number
  tags: string[]
}

interface Props {
  region?: string
  purchasable?: boolean
}

defineProps<Props>()

const selectedCategory = ref('all')
const selectedRegion = ref<Region | null>(null)
const showRegionDialog = ref(false)

const categories = [
  { label: '全部品类', value: 'all' },
  { label: '水果', value: 'fruit' },
  { label: '茶叶', value: 'tea' },
  { label: '蔬菜', value: 'vegetable' },
  { label: '粮油', value: 'grain' }
]

// 模拟江西主要县域数据
const regions = ref<Region[]>([
  {
    id: 1,
    name: '赣州',
    style: { left: '30%', top: '60%', width: '120px', height: '100px' },
    productCount: 156,
    active: false,
    mainProducts: ['赣南脐橙', '赣南茶油', '赣南蜜柚']
  },
  {
    id: 2,
    name: '抚州',
    style: { left: '50%', top: '50%', width: '100px', height: '80px' },
    productCount: 89,
    active: false,
    mainProducts: ['南丰蜜桔', '广昌白莲', '资溪面包']
  },
  {
    id: 3,
    name: '上饶',
    style: { left: '60%', top: '40%', width: '140px', height: '120px' },
    productCount: 134,
    active: false,
    mainProducts: ['婺源绿茶', '万年贡米', '铅山红芽芋']
  },
  {
    id: 4,
    name: '九江',
    style: { left: '20%', top: '30%', width: '110px', height: '90px' },
    productCount: 76,
    active: false,
    mainProducts: ['庐山云雾茶', '湖口螃蟹', '瑞昌山药']
  },
  {
    id: 5,
    name: '宜春',
    style: { left: '40%', top: '40%', width: '100px', height: '80px' },
    productCount: 67,
    active: false,
    mainProducts: ['宜春茶油', '丰城富硒大米', '靖安白茶']
  }
])

// 模拟产品数据
const products = ref<Product[]>([
  {
    id: 1,
    name: '赣南脐橙',
    description: '果大形正，橙红鲜艳，光洁美观，可食率达85%',
    price: 8.5,
    image: '/src/assets/products/gannan-orange.jpg',
    region: '赣州',
    supplierCount: 45,
    tags: ['地理标志', '优质', '当季']
  },
  {
    id: 2,
    name: '南丰蜜桔',
    description: '皮薄核少、汁多无渣、色泽金黄、甜酸适口',
    price: 6.8,
    image: '/src/assets/products/nanfeng-tangerine.jpg',
    region: '抚州',
    supplierCount: 32,
    tags: ['地理标志', '甜度高', '畅销']
  },
  {
    id: 3,
    name: '婺源绿茶',
    description: '汤色清澈，叶底嫩绿，香气鲜爽，滋味醇和',
    price: 120,
    image: '/src/assets/products/wuyuan-tea.jpg',
    region: '上饶',
    supplierCount: 28,
    tags: ['有机', '名优茶', '春茶']
  },
  {
    id: 4,
    name: '庐山云雾茶',
    description: '条索秀丽，香浓味甘，汤色清澈，是绿茶中的精品',
    price: 150,
    image: '/src/assets/products/lushan-tea.jpg',
    region: '九江',
    supplierCount: 18,
    tags: ['高山茶', '有机', '特级']
  },
  {
    id: 5,
    name: '万年贡米',
    description: '粒细体长，形状如梭，米色似玉，味美香醇',
    price: 12.5,
    image: '/src/assets/products/gongmi.jpg',
    region: '上饶',
    supplierCount: 24,
    tags: ['贡米', '优质', '地理标志']
  },
  {
    id: 6,
    name: '宜春茶油',
    description: '色泽金黄，品质纯净，澄清透明，气味清香',
    price: 68,
    image: '/src/assets/products/tea-oil.jpg',
    region: '宜春',
    supplierCount: 15,
    tags: ['有机', '冷榨', '高品质']
  }
])

const tagTypes = {
  '地理标志': 'success',
  '优质': 'primary',
  '当季': 'warning',
  '甜度高': 'success',
  '畅销': 'danger',
  '有机': 'success',
  '名优茶': 'warning',
  '春茶': 'primary',
  '高山茶': 'info',
  '特级': 'danger',
  '贡米': 'warning',
  '冷榨': 'info',
  '高品质': 'success'
}

// 计算显示的产品列表
const displayedProducts = computed(() => {
  let filtered = products.value

  if (selectedRegion.value) {
    filtered = filtered.filter(product => product.region === selectedRegion.value?.name)
  }

  if (selectedCategory.value !== 'all') {
    // 这里可以根据实际品类进行过滤
    filtered = filtered.filter(product =>
        product.tags.some(tag => tag.includes(selectedCategory.value))
    )
  }

  return filtered
})

const showRegionInfo = (region: Region) => {
  // 高亮显示当前区域
  regions.value.forEach(r => {
    r.active = r.id === region.id
  })
}

const selectRegion = (region: Region) => {
  selectedRegion.value = region
  showRegionDialog.value = true
  ElMessage.success(`已选择${region.name}地区`)
}

onMounted(() => {
  // 可以在这里加载真实的地图数据
})
</script>

<style scoped>
.regional-products-map {
  padding: 20px 0;
}

.map-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.map-header h3 {
  margin: 0;
  color: #2d3748;
}

.map-content {
  background: #f8fafc;
  border-radius: 12px;
  padding: 40px;
  min-height: 400px;
  position: relative;
}

.jiangxi-map {
  position: relative;
  width: 100%;
  height: 400px;
  background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%);
  border-radius: 8px;
  border: 2px solid #90caf9;
}

.region-item {
  position: absolute;
  background: rgba(255, 255, 255, 0.9);
  border: 2px solid #4caf50;
  border-radius: 8px;
  padding: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.region-item:hover {
  background: rgba(76, 175, 80, 0.1);
  transform: scale(1.05);
  z-index: 10;
}

.region-item.active {
  background: rgba(76, 175, 80, 0.2);
  border-color: #2e7d32;
  box-shadow: 0 4px 12px rgba(76, 175, 80, 0.3);
}

.region-name {
  font-weight: bold;
  color: #2e7d32;
  margin-bottom: 4px;
}

.product-count {
  font-size: 12px;
  color: #666;
}

.products-list {
  margin-top: 40px;
}

.products-list h4 {
  margin-bottom: 20px;
  color: #2d3748;
  font-size: 18px;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.product-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.product-image {
  position: relative;
  height: 160px;
  overflow: hidden;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.product-badge {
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

.product-info h5 {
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

.product-stats {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.price {
  font-weight: bold;
  color: #e53e3e;
  font-size: 16px;
}

.suppliers {
  font-size: 12px;
  color: #718096;
}

.product-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
}

@media (max-width: 768px) {
  .map-header {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }

  .map-content {
    padding: 20px;
  }

  .jiangxi-map {
    height: 300px;
  }

  .region-item {
    padding: 4px;
    font-size: 12px;
  }

  .products-grid {
    grid-template-columns: 1fr;
  }
}
</style>