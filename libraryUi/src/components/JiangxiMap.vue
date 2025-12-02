<template>
  <div class="geo-block-map">
    <!-- 地图标题 -->
    <div class="map-header">
      <h2>江西农产品分布地图</h2>
      <p>点击各地区块查看特色农产品</p>
    </div>

    <!-- 筛选控件 -->
    <div class="filter-section">
      <el-select
          v-model="selectedCategory"
          placeholder="选择品类"
          class="category-select"
          size="large"
      >
        <el-option
            v-for="item in categories"
            :key="item.value"
            :label="item.label"
            :value="item.value"
        />
      </el-select>
      <div class="map-stats">
        <span class="stat">共 {{ totalProducts }} 个产品</span>
        <span class="stat">{{ totalRegions }} 个地区</span>
      </div>
    </div>

    <!-- 地图容器 -->
    <div class="map-container">
      <!-- 江西省地图轮廓背景 -->
      <div class="jiangxi-outline">
        <!-- 地图背景元素 -->
        <div class="map-background">
          <!-- 主要河流 -->
          <div class="river yangtze" style="top: 10%; left: 15%; width: 250px;"></div>
          <div class="river gan" style="top: 65%; left: 25%; width: 200px; transform: rotate(-15deg);"></div>
          <div class="river poyang" style="top: 25%; left: 45%; width: 150px;"></div>

          <!-- 湖泊 -->
          <div class="lake poyang-lake" style="top: 15%; left: 50%;"></div>

          <!-- 山脉区域 -->
          <div class="mountain-area" style="top: 40%; left: 20%;"></div>
          <div class="mountain-area" style="top: 55%; left: 65%;"></div>
        </div>

        <!-- 地区方块 - 按照实际地理位置分布 -->
        <div class="geo-blocks-container">
          <!-- 北部地区 -->
          <div
              class="region-block jiujiang"
              :class="{ active: selectedRegion === 'jiujiang' }"
              style="top: 15%; left: 20%; width: 140px; height: 100px;"
              @click="selectRegion('jiujiang')"
          >
            <div class="block-content">
              <div class="region-name">九江</div>
              <div class="product-count">134个产品</div>
              <div class="main-products">
                <span>庐山云雾茶</span>
                <span>湖口螃蟹</span>
              </div>
            </div>
          </div>

          <div
              class="region-block nanchang"
              :class="{ active: selectedRegion === 'nanchang' }"
              style="top: 25%; left: 40%; width: 120px; height: 90px;"
              @click="selectRegion('nanchang')"
          >
            <div class="block-content">
              <div class="region-name">南昌</div>
              <div class="product-count">76个产品</div>
              <div class="main-products">
                <span>南昌米粉</span>
                <span>军山湖蟹</span>
              </div>
            </div>
          </div>

          <div
              class="region-block jingdezhen"
              :class="{ active: selectedRegion === 'jingdezhen' }"
              style="top: 10%; left: 65%; width: 100px; height: 80px;"
              @click="selectRegion('jingdezhen')"
          >
            <div class="block-content">
              <div class="region-name">景德镇</div>
              <div class="product-count">67个产品</div>
              <div class="main-products">
                <span>浮梁茶</span>
                <span>乐平辣椒</span>
              </div>
            </div>
          </div>

          <!-- 东北部地区 -->
          <div
              class="region-block shangrao"
              :class="{ active: selectedRegion === 'shangrao' }"
              style="top: 20%; left: 75%; width: 160px; height: 110px;"
              @click="selectRegion('shangrao')"
          >
            <div class="block-content">
              <div class="region-name">上饶</div>
              <div class="product-count">142个产品</div>
              <div class="main-products">
                <span>婺源绿茶</span>
                <span>万年贡米</span>
              </div>
            </div>
          </div>

          <div
              class="region-block yingtan"
              :class="{ active: selectedRegion === 'yingtan' }"
              style="top: 35%; left: 70%; width: 90px; height: 70px;"
              @click="selectRegion('yingtan')"
          >
            <div class="block-content">
              <div class="region-name">鹰潭</div>
              <div class="product-count">45个产品</div>
              <div class="main-products">
                <span>贵溪灯芯糕</span>
                <span>天师板栗</span>
              </div>
            </div>
          </div>

          <!-- 中部地区 -->
          <div
              class="region-block yichun"
              :class="{ active: selectedRegion === 'yichun' }"
              style="top: 40%; left: 25%; width: 130px; height: 95px;"
              @click="selectRegion('yichun')"
          >
            <div class="block-content">
              <div class="region-name">宜春</div>
              <div class="product-count">87个产品</div>
              <div class="main-products">
                <span>宜春茶油</span>
                <span>富硒大米</span>
              </div>
            </div>
          </div>

          <div
              class="region-block pingxiang"
              :class="{ active: selectedRegion === 'pingxiang' }"
              style="top: 50%; left: 15%; width: 100px; height: 75px;"
              @click="selectRegion('pingxiang')"
          >
            <div class="block-content">
              <div class="region-name">萍乡</div>
              <div class="product-count">54个产品</div>
              <div class="main-products">
                <span>莲花血鸭</span>
                <span>武功山茶油</span>
              </div>
            </div>
          </div>

          <div
              class="region-block xinyu"
              :class="{ active: selectedRegion === 'xinyu' }"
              style="top: 45%; left: 40%; width: 80px; height: 65px;"
              @click="selectRegion('xinyu')"
          >
            <div class="block-content">
              <div class="region-name">新余</div>
              <div class="product-count">38个产品</div>
              <div class="main-products">
                <span>新余蜜桔</span>
                <span>马洪老酒</span>
              </div>
            </div>
          </div>

          <!-- 中南部地区 -->
          <div
              class="region-block fuzhou"
              :class="{ active: selectedRegion === 'fuzhou' }"
              style="top: 45%; left: 60%; width: 120px; height: 85px;"
              @click="selectRegion('fuzhou')"
          >
            <div class="block-content">
              <div class="region-name">抚州</div>
              <div class="product-count">98个产品</div>
              <div class="main-products">
                <span>南丰蜜桔</span>
                <span>广昌白莲</span>
              </div>
            </div>
          </div>

          <!-- 南部地区 -->
          <div
              class="region-block jian"
              :class="{ active: selectedRegion === 'jian' }"
              style="top: 60%; left: 45%; width: 140px; height: 100px;"
              @click="selectRegion('jian')"
          >
            <div class="block-content">
              <div class="region-name">吉安</div>
              <div class="product-count">113个产品</div>
              <div class="main-products">
                <span>泰和乌鸡</span>
                <span>狗牯脑茶</span>
              </div>
            </div>
          </div>

          <div
              class="region-block ganzhou"
              :class="{ active: selectedRegion === 'ganzhou' }"
              style="top: 70%; left: 25%; width: 180px; height: 120px;"
              @click="selectRegion('ganzhou')"
          >
            <div class="block-content">
              <div class="region-name">赣州</div>
              <div class="product-count">156个产品</div>
              <div class="main-products">
                <span>赣南脐橙</span>
                <span>赣南茶油</span>
                <span>赣南蜜柚</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 图例 -->
      <div class="map-legend">
        <div class="legend-title">产品数量</div>
        <div class="legend-scale">
          <div class="scale-item">
            <div class="scale-color high"></div>
            <span>100+</span>
          </div>
          <div class="scale-item">
            <div class="scale-color medium"></div>
            <span>50-99</span>
          </div>
          <div class="scale-item">
            <div class="scale-color low"></div>
            <span>0-49</span>
          </div>
        </div>
      </div>

      <!-- 方位指示 -->
      <div class="compass">
        <div class="compass-icon">🧭</div>
        <div class="directions">
          <span class="north">北</span>
          <span class="south">南</span>
          <span class="east">东</span>
          <span class="west">西</span>
        </div>
      </div>
    </div>

    <!-- 选中地区产品展示 -->
    <div v-if="selectedRegion" class="selected-products">
      <div class="products-header">
        <h3>{{ currentRegionInfo.name }}特色农产品</h3>
        <el-button
            @click="selectedRegion = ''"
            type="primary"
            text
            class="back-btn"
        >
          <el-icon><ArrowLeft /></el-icon>
          返回地图
        </el-button>
      </div>

      <div class="region-overview">
        <div class="overview-stats">
          <div class="stat-card">
            <div class="stat-icon">📦</div>
            <div class="stat-info">
              <div class="stat-number">{{ currentRegionInfo.productCount }}</div>
              <div class="stat-label">产品数量</div>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon">🏪</div>
            <div class="stat-info">
              <div class="stat-number">{{ getSupplierCount(currentRegionInfo.name) }}</div>
              <div class="stat-label">供应商</div>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon">⭐</div>
            <div class="stat-info">
              <div class="stat-number">{{ currentRegionInfo.mainProducts.length }}</div>
              <div class="stat-label">特色产品</div>
            </div>
          </div>
        </div>

        <div class="featured-products">
          <h4>主要特色</h4>
          <div class="featured-tags">
            <span
                v-for="product in currentRegionInfo.mainProducts"
                :key="product"
                class="featured-tag"
            >
              {{ product }}
            </span>
          </div>
        </div>
      </div>

      <div class="products-grid">
        <div
            v-for="product in filteredProducts"
            :key="product.id"
            class="product-card"
        >
          <div class="product-image">
            <img :src="product.image" :alt="product.name" />
            <div class="product-badge">{{ product.region }}</div>
          </div>
          <div class="product-info">
            <h4>{{ product.name }}</h4>
            <p class="product-desc">{{ product.description }}</p>
            <div class="product-meta">
              <span class="price">¥{{ product.price }}</span>
              <span class="suppliers">{{ product.supplierCount }}家供应商</span>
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
              <el-button type="primary" size="small">查看详情</el-button>
              <el-button type="success" size="small">立即采购</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { ArrowLeft } from '@element-plus/icons-vue'

interface RegionInfo {
  name: string
  mainProducts: string[]
  productCount: number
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

const selectedCategory = ref('all')
const selectedRegion = ref<string>('')

const categories = [
  { label: '全部品类', value: 'all' },
  { label: '水果', value: 'fruit' },
  { label: '茶叶', value: 'tea' },
  { label: '蔬菜', value: 'vegetable' },
  { label: '粮油', value: 'grain' }
]

const regionInfo: Record<string, RegionInfo> = {
  ganzhou: {
    name: '赣州市',
    mainProducts: ['赣南脐橙', '赣南茶油', '赣南蜜柚', '寻乌蜜桔'],
    productCount: 156
  },
  jian: {
    name: '吉安市',
    mainProducts: ['泰和乌鸡', '狗牯脑茶', '安福火腿', '遂川金桔'],
    productCount: 113
  },
  fuzhou: {
    name: '抚州市',
    mainProducts: ['南丰蜜桔', '广昌白莲', '资溪面包', '临川菜梗'],
    productCount: 98
  },
  yichun: {
    name: '宜春市',
    mainProducts: ['宜春茶油', '丰城富硒大米', '靖安白茶', '铜鼓黑山羊'],
    productCount: 87
  },
  nanchang: {
    name: '南昌市',
    mainProducts: ['南昌米粉', '鄱阳湖银鱼', '军山湖大闸蟹'],
    productCount: 76
  },
  jiujiang: {
    name: '九江市',
    mainProducts: ['庐山云雾茶', '湖口螃蟹', '瑞昌山药', '修水宁红茶'],
    productCount: 134
  },
  shangrao: {
    name: '上饶市',
    mainProducts: ['婺源绿茶', '万年贡米', '铅山红芽芋', '广丰马家柚'],
    productCount: 142
  },
  jingdezhen: {
    name: '景德镇市',
    mainProducts: ['浮梁茶', '乐平辣椒', '景德板鸡'],
    productCount: 67
  },
  yingtan: {
    name: '鹰潭市',
    mainProducts: ['贵溪灯芯糕', '余江葛粉', '天师板栗'],
    productCount: 45
  },
  pingxiang: {
    name: '萍乡市',
    mainProducts: ['萍乡烟花', '莲花血鸭', '武功山茶油'],
    productCount: 54
  },
  xinyu: {
    name: '新余市',
    mainProducts: ['新余蜜桔', '马洪老酒', '分宜夏布'],
    productCount: 38
  }
}

const products = ref<Product[]>([
  {
    id: 1,
    name: '赣南脐橙',
    description: '果大形正，橙红鲜艳，光洁美观，可食率达85%',
    price: 12.8,
    image: '/images/products/gannan-orange.jpg',
    region: '赣州市',
    supplierCount: 45,
    tags: ['地理标志', '优质', '当季']
  },
  {
    id: 2,
    name: '南丰蜜桔',
    description: '皮薄核少、汁多无渣、色泽金黄、甜酸适口',
    price: 8.5,
    image: '/images/products/nanfeng-tangerine.jpg',
    region: '抚州市',
    supplierCount: 32,
    tags: ['地理标志', '甜度高', '畅销']
  }
])

const currentRegionInfo = computed(() => {
  return regionInfo[selectedRegion.value] || { name: '', mainProducts: [], productCount: 0 }
})

const filteredProducts = computed(() => {
  if (!selectedRegion.value) return []
  return products.value.filter(product =>
      product.region === currentRegionInfo.value.name
  )
})

const totalProducts = computed(() => {
  return Object.values(regionInfo).reduce((sum, region) => sum + region.productCount, 0)
})

const totalRegions = computed(() => {
  return Object.keys(regionInfo).length
})

const getSupplierCount = (regionName: string) => {
  const regionProducts = products.value.filter(p => p.region === regionName)
  return regionProducts.reduce((sum, product) => sum + product.supplierCount, 0)
}

const getTagType = (tag: string) => {
  const tagTypes: Record<string, any> = {
    '地理标志': 'success',
    '优质': 'primary',
    '当季': 'warning',
    '甜度高': 'success',
    '畅销': 'danger',
    '有机': 'success'
  }
  return tagTypes[tag] || 'info'
}

const selectRegion = (regionId: string) => {
  selectedRegion.value = regionId
  ElMessage.success(`已选择${regionInfo[regionId]?.name}`)
}
</script>

<style scoped>
.geo-block-map {
  background: white;
  border-radius: 20px;
  padding: 32px;
  box-shadow: 0 4px 24px rgba(0, 0, 0, 0.06);
  margin-bottom: 40px;
}

.map-header {
  text-align: center;
  margin-bottom: 32px;
}

.map-header h2 {
  margin: 0 0 8px 0;
  font-size: 28px;
  font-weight: 700;
  color: #1a2930;
}

.map-header p {
  margin: 0;
  color: #64748b;
  font-size: 16px;
}

.filter-section {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 32px;
  padding: 20px;
  background: #f8fdf8;
  border-radius: 12px;
  border: 1px solid #e8f5e8;
}

.category-select {
  width: 200px;
}

.map-stats {
  display: flex;
  gap: 24px;
  color: #64748b;
  font-size: 14px;
}

.stat strong {
  color: #1a5632;
}

.map-container {
  position: relative;
  margin-bottom: 32px;
}

.jiangxi-outline {
  background: linear-gradient(135deg, #f8fdf8 0%, #f0f9f0 100%);
  border-radius: 16px;
  padding: 40px;
  border: 2px solid #e8f5e8;
  min-height: 600px;
  position: relative;
  overflow: hidden;
}

.map-background {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  pointer-events: none;
}

.river {
  position: absolute;
  height: 3px;
  background: linear-gradient(90deg, transparent, #63b3ed, transparent);
  border-radius: 2px;
  opacity: 0.4;
}

.lake {
  position: absolute;
  width: 80px;
  height: 50px;
  background: rgba(99, 179, 237, 0.15);
  border: 2px solid #63b3ed;
  border-radius: 50%;
  opacity: 0.3;
}

.mountain-area {
  position: absolute;
  width: 100px;
  height: 60px;
  background: linear-gradient(135deg, #a0aec0, #cbd5e0);
  border-radius: 30% 70% 70% 30% / 30% 30% 70% 70%;
  opacity: 0.1;
}

.geo-blocks-container {
  position: relative;
  width: 100%;
  height: 500px;
}

.region-block {
  position: absolute;
  background: rgba(103, 194, 58, 0.15);
  border: 2px solid #67C23A;
  border-radius: 16px;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.region-block::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, #67C23A, #85CE61);
  transform: scaleX(0);
  transition: transform 0.3s ease;
}

.region-block:hover::before {
  transform: scaleX(1);
}

.region-block:hover {
  background: rgba(103, 194, 58, 0.25);
  transform: translateY(-4px) scale(1.02);
  box-shadow: 0 8px 24px rgba(103, 194, 58, 0.3);
  z-index: 10;
}

.region-block.active {
  background: rgba(230, 162, 60, 0.2);
  border-color: #E6A23C;
  box-shadow: 0 8px 24px rgba(230, 162, 60, 0.4);
  z-index: 20;
}

/* 不同产品数量的颜色和大小差异 */
.ganzhou { background: rgba(103, 194, 58, 0.25); border-color: #48bb78; }
.jian { background: rgba(103, 194, 58, 0.22); border-color: #68d391; }
.shangrao { background: rgba(103, 194, 58, 0.24); border-color: #48bb78; }
.jiujiang { background: rgba(103, 194, 58, 0.22); border-color: #68d391; }
.fuzhou { background: rgba(103, 194, 58, 0.18); border-color: #68d391; }
.yichun { background: rgba(103, 194, 58, 0.16); border-color: #9ae6b4; }
.nanchang { background: rgba(103, 194, 58, 0.14); border-color: #9ae6b4; }
.jingdezhen { background: rgba(103, 194, 58, 0.12); border-color: #c6f6d5; }
.pingxiang { background: rgba(103, 194, 58, 0.13); border-color: #c6f6d5; }
.yingtan { background: rgba(103, 194, 58, 0.1); border-color: #c6f6d5; }
.xinyu { background: rgba(103, 194, 58, 0.08); border-color: #c6f6d5; }

.block-content {
  text-align: center;
  color: #1a5632;
  padding: 12px;
  width: 100%;
}

.region-name {
  font-weight: bold;
  font-size: 14px;
  margin-bottom: 6px;
}

.product-count {
  font-size: 11px;
  color: #666;
  margin-bottom: 8px;
}

.main-products span {
  display: block;
  font-size: 10px;
  color: #888;
  margin: 2px 0;
}

.map-legend {
  position: absolute;
  bottom: 20px;
  right: 20px;
  background: white;
  padding: 16px;
  border-radius: 12px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  border: 1px solid #e8f5e8;
  z-index: 5;
}

.legend-title {
  font-weight: bold;
  margin-bottom: 8px;
  color: #1a5632;
  font-size: 14px;
}

.legend-scale {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.scale-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 12px;
}

.scale-color {
  width: 16px;
  height: 16px;
  border-radius: 4px;
  border: 1px solid #e8f5e8;
}

.scale-color.high { background: rgba(103, 194, 58, 0.25); }
.scale-color.medium { background: rgba(103, 194, 58, 0.15); }
.scale-color.low { background: rgba(103, 194, 58, 0.08); }

.compass {
  position: absolute;
  top: 20px;
  left: 20px;
  background: white;
  padding: 12px;
  border-radius: 12px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  border: 1px solid #e8f5e8;
  z-index: 5;
  text-align: center;
}

.compass-icon {
  font-size: 20px;
  margin-bottom: 4px;
}

.directions {
  font-size: 10px;
  color: #64748b;
}

.directions span {
  display: inline-block;
  margin: 0 2px;
}

.selected-products {
  margin-top: 32px;
  padding-top: 32px;
  border-top: 2px solid #e8f5e8;
}

.products-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.products-header h3 {
  margin: 0;
  color: #1a2930;
  font-size: 24px;
  font-weight: 600;
}

.back-btn {
  color: #64748b;
}

.region-overview {
  display: grid;
  grid-template-columns: 1fr 2fr;
  gap: 32px;
  margin-bottom: 32px;
  padding: 24px;
  background: #f8fdf8;
  border-radius: 16px;
  border: 1px solid #e8f5e8;
}

.overview-stats {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.stat-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  background: white;
  border-radius: 12px;
  border: 1px solid #e8f5e8;
}

.stat-icon {
  font-size: 24px;
}

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 24px;
  font-weight: 700;
  color: #1a5632;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #64748b;
}

.featured-products h4 {
  margin: 0 0 16px 0;
  color: #1a2930;
  font-size: 18px;
}

.featured-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.featured-tag {
  background: white;
  color: #1a5632;
  padding: 8px 16px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: 500;
  border: 2px solid #e8f5e8;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
}

.product-card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  border: 1px solid #f1f5f9;
}

.product-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
}

.product-image {
  position: relative;
  height: 180px;
  overflow: hidden;
  background: #f8fafc;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.product-badge {
  position: absolute;
  top: 12px;
  left: 12px;
  background: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 6px 12px;
  border-radius: 6px;
  font-size: 12px;
  font-weight: 500;
}

.product-info {
  padding: 20px;
}

.product-info h4 {
  margin: 0 0 12px 0;
  color: #1a2930;
  font-size: 18px;
  font-weight: 600;
}

.product-desc {
  color: #64748b;
  font-size: 14px;
  line-height: 1.5;
  margin-bottom: 16px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.product-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.price {
  font-size: 20px;
  font-weight: 700;
  color: #e53e3e;
}

.suppliers {
  font-size: 14px;
  color: #64748b;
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

.product-actions .el-button {
  flex: 1;
}

@media (max-width: 768px) {
  .geo-block-map {
    padding: 20px;
  }

  .filter-section {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }

  .map-stats {
    justify-content: space-around;
  }

  .jiangxi-outline {
    padding: 20px;
    min-height: 400px;
  }

  .geo-blocks-container {
    height: 300px;
  }

  .region-block {
    font-size: 12px;
  }

  .region-overview {
    grid-template-columns: 1fr;
    gap: 24px;
  }

  .products-grid {
    grid-template-columns: 1fr;
  }

  .map-legend,
  .compass {
    position: relative;
    bottom: auto;
    right: auto;
    top: auto;
    left: auto;
    margin-top: 20px;
  }
}
</style>