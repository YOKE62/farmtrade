<template>
  <div class="home-page">
    <!-- 导航栏 -->
    <header class="navbar">
      <div class="nav-container">
        <div class="nav-brand">
          <div class="logo-placeholder">
            <el-icon size="28" color="#67C23A"><Shop /></el-icon>
          </div>
          <span class="brand-name">县域选购</span>
        </div>

        <nav class="nav-menu">
          <a href="#features" class="nav-link">平台特色</a>
          <a href="#products" class="nav-link">县域产品</a>
          <a href="#process" class="nav-link">采购流程</a>
          <a href="#about" class="nav-link">关于我们</a>
        </nav>

        <div class="nav-actions">
          <el-button @click="handleLogin" type="success" class="login-btn">
            登录/注册
          </el-button>
        </div>
      </div>
    </header>

    <!-- 英雄区域 - 轮播图背景 -->
    <section class="hero-section">
      <div class="carousel-container">
        <!-- 轮播图 -->
        <div class="carousel" :style="{ transform: `translateX(-${currentSlide * 100}%)` }">
          <div
              class="carousel-item"
              v-for="(slide, index) in carouselSlides"
              :key="index"
              :style="{ backgroundImage: `url(${slide.image})` }"
          >
            <div class="carousel-overlay"></div>
          </div>
        </div>

        <!-- 轮播图指示器 -->
        <div class="carousel-indicators">
          <button
              v-for="(slide, index) in carouselSlides"
              :key="index"
              class="indicator"
              :class="{ active: currentSlide === index }"
              @click="currentSlide = index"
          ></button>
        </div>

        <!-- 轮播图导航按钮 -->
        <button class="carousel-btn prev" @click="prevSlide">
          <el-icon><ArrowLeft /></el-icon>
        </button>
        <button class="carousel-btn next" @click="nextSlide">
          <el-icon><ArrowRight /></el-icon>
        </button>
      </div>

      <div class="hero-background">
        <div class="hero-content">
          <h1 class="hero-title">
            好农产 · 智能选
          </h1>
          <p class="hero-subtitle">
            连接江西优质农产品与大宗采购需求，打造智能选购新生态
          </p>
          <div class="hero-actions">
            <el-button size="large" type="success" @click="scrollToFeatures" class="primary-btn">
              了解平台
            </el-button>
            <el-button size="large" @click="navigateToProducts" class="secondary-btn">
              浏览产品
            </el-button>
          </div>
          <div class="hero-stats">
            <div class="stat-item">
              <div class="stat-number">500+</div>
              <div class="stat-label">合作供应商</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">1000+</div>
              <div class="stat-label">采购商信赖</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">50+</div>
              <div class="stat-label">县域覆盖</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">92%</div>
              <div class="stat-label">匹配成功率</div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 其他部分保持不变 -->
    <!-- 平台特色 -->
    <section id="features" class="features-section">
      <div class="container">
        <h2 class="section-title">平台核心特色</h2>
        <p class="section-subtitle">我们致力于通过科技创新，连接江西优质农产品与大宗采购需求，打造智能选购新生态</p>
        <div class="features-grid">
          <div class="feature-card">
            <div class="feature-icon primary">
              <el-icon size="48"><Opportunity /></el-icon>
            </div>
            <h3>智能匹配</h3>
            <p>基于AI算法，将大额采购需求智能匹配为多家供应商的最优组合方案</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon success">
              <el-icon size="48"><TrendCharts /></el-icon>
            </div>
            <h3>县域整合</h3>
            <p>整合江西各县域特色农产品资源，打造"一县一品"品牌矩阵</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon warning">
              <el-icon size="48"><Monitor /></el-icon>
            </div>
            <h3>全程溯源</h3>
            <p>从产地到餐桌的全流程质量追溯，确保农产品品质可控</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon info">
              <el-icon size="48"><SetUp /></el-icon>
            </div>
            <h3>高效履约</h3>
            <p>统一签约、分账结算、抱团物流，大幅降低交易成本</p>
          </div>
        </div>
      </div>
    </section>

    <!-- 农产品展示 -->
    <section id="products" class="products-section">
      <div class="container">
        <h2 class="section-title">农产品展示</h2>

        <div class="region-tabs">
          <el-tabs v-model="activeRegionTab">
            <!-- 江西专区 - 可采购 -->
            <el-tab-pane label="江西特色农产品" name="jiangxi">
              <div class="procurement-badge">
                <el-tag type="success" size="large" class="procurement-tag">

                  <el-icon><Check /></el-icon>
                  支持采购
                </el-tag>
                <!-- 江西省地图 -->
                <JiangxiMap />
              </div>
              <div class="products-tabs">
                <el-tabs v-model="activeProductTab">
                  <el-tab-pane label="全部产品" name="all">
                    <div class="products-grid">
                      <div class="product-card" v-for="product in jiangxiProducts" :key="product.id">
                        <div class="product-image">
                          <img :src="product.image" :alt="product.name" />
                        </div>
                        <div class="product-info">
                          <h4>{{ product.name }}</h4>
                          <p class="product-desc">{{ product.description }}</p>
                          <div class="product-price">
                            <span class="price">¥{{ product.price }}</span>
                            <span class="unit">/{{ product.unit }}</span>
                          </div>
                          <div class="product-actions">
                            <el-button type="success" size="small">立即采购</el-button>
                            <el-button type="primary" size="small" text>查看详情</el-button>
                          </div>
                        </div>
                      </div>
                    </div>
                  </el-tab-pane>
                  <el-tab-pane label="赣南脐橙" name="gannan_orange">
                    <div class="category-showcase">
                      <h3>赣南脐橙 - 江西特产</h3>
                      <p>赣南脐橙果大形正，橙红鲜艳，光洁美观，可食率达85%，肉质脆嫩、化渣，风味浓甜芳香</p>
                      <div class="products-grid">
                        <div class="product-card" v-for="item in gannanOrangeProducts" :key="item.id">
                          <div class="product-image">
                            <img :src="item.image" :alt="item.name" />
                          </div>
                          <div class="product-info">
                            <h4>{{ item.name }}</h4>
                            <p class="product-desc">{{ item.description }}</p>
                            <div class="product-price">
                              <span class="price">¥{{ item.price }}</span>
                              <span class="unit">/{{ item.unit }}</span>
                            </div>
                            <div class="product-actions">
                              <el-button type="success" size="small">立即采购</el-button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </el-tab-pane>
                  <el-tab-pane label="南丰蜜桔" name="nanfeng_tangerine">
                    <div class="category-showcase">
                      <h3>南丰蜜桔 - 江西特产</h3>
                      <p>南丰蜜桔是我国柑桔中的优良品种，同时也是江西省的名贵特产之一。</p>
                    </div>
                  </el-tab-pane>
                  <el-tab-pane label="婺源绿茶" name="wuyuan_tea">
                    <div class="category-showcase">
                      <h3>婺源绿茶 - 江西特产</h3>
                      <p>婺源绿茶，江西省婺源县特产，中国国家地理标志产品。</p>
                    </div>
                  </el-tab-pane>
                </el-tabs>
              </div>
            </el-tab-pane>

            <!-- 全国特色 - 仅浏览 -->
            <el-tab-pane label="全国特色农产品" name="national">
              <div class="view-only-badge">
                <el-tag type="info" size="large" class="view-only-tag">
                  <el-icon><View /></el-icon>
                  仅限浏览
                </el-tag>
              </div>
              <div class="national-products">
                <h3>全国特色农产品展示</h3>
                <p>这里展示来自全国各地的优质农产品，目前仅支持浏览功能</p>
                <div class="products-grid">
                  <div class="product-card" v-for="product in nationalProducts" :key="product.id">
                    <div class="product-image">
                      <img :src="product.image" :alt="product.name" />
                    </div>
                    <div class="product-info">
                      <h4>{{ product.name }}</h4>
                      <p class="product-desc">{{ product.description }}</p>
                      <div class="product-price">
                        <span class="price">¥{{ product.price }}</span>
                        <span class="unit">/{{ product.unit }}</span>
                      </div>
                      <div class="product-actions">
                        <el-button type="info" size="small" disabled>仅限浏览</el-button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
      </div>
    </section>

    <!-- 采购流程 -->
    <section id="process" class="process-section">
      <div class="container">
        <h2 class="section-title">智能采购流程</h2>
        <div class="process-steps">
          <div class="process-step">
            <div class="step-icon">
              <el-icon size="32"><EditPen /></el-icon>
            </div>
            <div class="step-content">
              <h3>发布需求</h3>
              <p>采购商发布品类、数量、价格等采购需求</p>
            </div>
          </div>
          <div class="process-step">
            <div class="step-icon">
              <el-icon size="32"><Connection /></el-icon>
            </div>
            <div class="step-content">
              <h3>智能匹配</h3>
              <p>系统生成多套供应商组合方案</p>
            </div>
          </div>
          <div class="process-step">
            <div class="step-icon">
              <el-icon size="32"><Select /></el-icon>
            </div>
            <div class="step-content">
              <h3>方案选择</h3>
              <p>采购商选择最优方案并确认</p>
            </div>
          </div>
          <div class="process-step">
            <div class="step-icon">
              <el-icon size="32"><Finished /></el-icon>
            </div>
            <div class="step-content">
              <h3>履约交付</h3>
              <p>供应商备货，平台协调物流交付</p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 用户角色介绍 -->
    <section class="roles-section">
      <div class="container">
        <h2 class="section-title">选择您的角色</h2>
        <p class="section-subtitle">无论您是采购商、供应商还是政府单位，我们都能为您提供专业的服务</p>
        <div class="roles-grid">
          <div class="role-card buyer-role">
            <div class="role-icon success">
              <el-icon size="64"><ShoppingCart /></el-icon>
            </div>
            <h3>采购商</h3>
            <p class="role-desc">企业/商超/批发商/政府单位</p>
            <ul class="role-features">
              <li>智能匹配最优供应商组合</li>
              <li>统一签约、分账结算</li>
              <li>全程质量追溯保障</li>
              <li>抱团物流降低成本</li>
            </ul>
            <el-button type="success" class="role-btn" @click="handleRoleLogin('buyer')">
              采购商登录
            </el-button>
          </div>

          <div class="role-card supplier-role">
            <div class="role-icon primary">
              <el-icon size="64"><User /></el-icon>
            </div>
            <h3>供应商</h3>
            <p class="role-desc">个体农户/合作社/农业企业</p>
            <ul class="role-features">
              <li>参与大额采购订单</li>
              <li>县域特色产品展示</li>
              <li>智能需求匹配推送</li>
              <li>共享物流降低成本</li>
            </ul>
            <el-button type="primary" class="role-btn" @click="handleRoleLogin('supplier')">
              供应商登录
            </el-button>
          </div>

          <div class="role-card government-role">
            <div class="role-icon warning">
              <el-icon size="64"><OfficeBuilding /></el-icon>
            </div>
            <h3>政府单位</h3>
            <p class="role-desc">政府部门/事业单位</p>
            <ul class="role-features">
              <li>批量采购需求发布</li>
              <li>区域农产品数据监控</li>
              <li>产业政策效果分析</li>
              <li>扶贫采购专项通道</li>
            </ul>
            <el-button type="warning" class="role-btn" @click="handleRoleLogin('government')">
              政府登录
            </el-button>
          </div>
        </div>
      </div>
    </section>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <div class="footer-section">
            <h4>县域选购</h4>
            <p>好农产下的智能选购平台</p>
            <p>连接江西优质农产品与大宗采购需求</p>
          </div>
          <div class="footer-section">
            <h4>联系我们</h4>
            <p>客服热线：400-xxx-xxxx</p>
            <p>邮箱：contact@county-purchase.com</p>
            <p>地址：江西省南昌市xxx区xxx路</p>
          </div>
          <div class="footer-section">
            <h4>快速链接</h4>
            <a href="#features">平台特色</a>
            <a href="#products">县域产品</a>
            <a href="#process">采购流程</a>
            <a href="#about">关于我们</a>
          </div>
        </div>
        <div class="footer-bottom">
          <p>&copy; 2024 县域选购平台. 保留所有权利.</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import {
  Opportunity,
  TrendCharts,
  Monitor,
  SetUp,
  ShoppingCart,
  User,
  OfficeBuilding,
  Shop,
  Check,
  View,
  EditPen,
  Connection,
  Select,
  Finished,
  ArrowLeft,
  ArrowRight
} from '@element-plus/icons-vue'

import JiangxiMap from '@/components/JiangxiMap.vue'
import { useRouter } from 'vue-router'


// 响应式数据
const activeRegionTab = ref('jiangxi')
const activeProductTab = ref('all')
const currentSlide = ref(0)
const autoPlayTimer = ref<NodeJS.Timeout | null>(null)
const router = useRouter()

// 轮播图数据
const carouselSlides = ref([
  {
    image: '/images/carousel/1.jpg'
  },
  {
    image: '/images/carousel/3.avif'
  },
  {
    image: '/images/carousel/4.png'
  },
  {
    image: '/images/carousel/5.avif'
  },
  {
    image:'/images/carousel/2.png'
  }
])

// 模拟数据
const jiangxiProducts = ref([
  {
    id: 1,
    name: '赣南脐橙',
    description: '果大形正，橙红鲜艳，肉质脆嫩',
    price: '12.8',
    unit: '斤',
    image: '/images/carousel/2.png'
  },
  {
    id: 2,
    name: '南丰蜜桔',
    description: '皮薄核少，汁多味甜',
    price: '8.5',
    unit: '斤',
    image: '/images/carousel/2.png'
  },
  {
    id: 3,
    name: '婺源绿茶',
    description: '香气鲜爽，滋味醇和',
    price: '68',
    unit: '盒',
    image: '/images/carousel/2.png'
  },
  {
    id: 4,
    name: '庐山云雾茶',
    description: '条索粗壮，香凛持久',
    price: '128',
    unit: '盒',
    image: '/images/carousel/2.png'
  }
])

const gannanOrangeProducts = ref([
  {
    id: 1,
    name: '特级赣南脐橙',
    description: '精选特级果，果径85mm以上',
    price: '15.8',
    unit: '斤',
    image: '/images/carousel/2.png'
  },
  {
    id: 2,
    name: '一级赣南脐橙',
    description: '优质一级果，果径75-85mm',
    price: '12.8',
    unit: '斤',
    image: '/images/carousel/2.png'
  }
])

const nationalProducts = ref([
  {
    id: 1,
    name: '新疆哈密瓜',
    description: '新疆特产，香甜可口',
    price: '9.8',
    unit: '斤',
    image: '/images/carousel/2.png'
  },
  {
    id: 2,
    name: '东北大米',
    description: '东北黑土地优质大米',
    price: '6.5',
    unit: '斤',
    image: '/images/carousel/2.png'
  }
])

// 轮播图方法
const nextSlide = () => {
  currentSlide.value = (currentSlide.value + 1) % carouselSlides.value.length
}

const prevSlide = () => {
  currentSlide.value = currentSlide.value === 0 ? carouselSlides.value.length - 1 : currentSlide.value - 1
}

const startAutoPlay = () => {
  autoPlayTimer.value = setInterval(() => {
    nextSlide()
  }, 5000) // 5秒自动切换
}

const stopAutoPlay = () => {
  if (autoPlayTimer.value) {
    clearInterval(autoPlayTimer.value)
    autoPlayTimer.value = null
  }
}

// 其他方法
const scrollToFeatures = () => {
  const featuresSection = document.getElementById('features')
  featuresSection?.scrollIntoView({ behavior: 'smooth' })
}

const navigateToProducts = () => {
  activeRegionTab.value = 'jiangxi'
  const productsSection = document.getElementById('products')
  productsSection?.scrollIntoView({ behavior: 'smooth' })
}

const handleLogin = () => {
  console.log('打开登录对话框')
  router.push('/login') // 默认跳转到登录页
}

const handleRoleLogin = (role: string) => {
  console.log(`跳转到${role}登录页面`)
  // 跳转到登录页，并携带角色参数（方便登录页识别角色）
  router.push({
    path: '/login',
    query: { role: role } // 传递角色参数（如 buyer）
  })
}

// 生命周期
onMounted(() => {
  startAutoPlay()
})

onUnmounted(() => {
  stopAutoPlay()
})
</script>

<style scoped>
.home-page {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

/* 导航栏样式 - 绿色主题 */
.navbar {
  position: fixed;
  top: 0;
  width: 100%;
  background: rgba(255, 255, 255, 0.98);
  backdrop-filter: blur(10px);
  z-index: 1000;
  box-shadow: 0 2px 20px rgba(103, 194, 58, 0.1);
  border-bottom: 1px solid #e8f5e8;
}

.nav-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  height: 70px;
}

.nav-brand {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo-placeholder {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: white;
  border-radius: 8px;
  border: 2px solid #67C23A;
}

.brand-name {
  font-size: 22px;
  font-weight: bold;
  color: #1a5632;
}

.nav-menu {
  display: flex;
  gap: 40px;
}

.nav-link {
  color: #5a7255;
  text-decoration: none;
  font-weight: 500;
  font-size: 16px;
  transition: all 0.3s ease;
  position: relative;
}

.nav-link:hover {
  color: #67C23A;
}

.nav-link:hover::after {
  content: '';
  position: absolute;
  bottom: -5px;
  left: 0;
  width: 100%;
  height: 2px;
  background: linear-gradient(90deg, #67C23A, #E6A23C);
  border-radius: 1px;
}

.login-btn {
  background: linear-gradient(135deg, #67C23A, #85CE61);
  border: none;
  border-radius: 8px;
  padding: 10px 24px;
  font-weight: 500;
  transition: all 0.3s ease;
  color: white;
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(103, 194, 58, 0.3);
}

/* 英雄区域样式 - 轮播图背景 */
.hero-section {
  margin-top: 70px;
  position: relative;
  overflow: hidden;
  height: 100vh;
  min-height: 700px;
}

.carousel-container {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  overflow: hidden;
}

.carousel {
  display: flex;
  transition: transform 0.8s ease-in-out;
  height: 100%;
}

.carousel-item {
  flex: 0 0 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  position: relative;
}

.carousel-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(
      135deg,
      rgba(26, 86, 50, 0.7) 0%,
      rgba(103, 194, 58, 0.5) 50%,
      rgba(133, 206, 97, 0.3) 100%
  );
}

.carousel-indicators {
  position: absolute;
  bottom: 30px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  gap: 12px;
  z-index: 10;
}

.indicator {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  border: 2px solid white;
  background: transparent;
  cursor: pointer;
  transition: all 0.3s ease;
}

.indicator.active {
  background: white;
  transform: scale(1.2);
}

.indicator:hover {
  background: rgba(255, 255, 255, 0.5);
}

.carousel-btn {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  width: 50px;
  height: 50px;
  border: 2px solid rgba(255, 255, 255, 0.5);
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.2);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  z-index: 10;
  backdrop-filter: blur(10px);
}

.carousel-btn:hover {
  background: rgba(255, 255, 255, 0.3);
  border-color: rgba(255, 255, 255, 0.8);
  transform: translateY(-50%) scale(1.1);
}

.carousel-btn.prev {
  left: 30px;
}

.carousel-btn.next {
  right: 30px;
}

.hero-background {
  position: relative;
  z-index: 2;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.hero-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  text-align: center;
  color: white;
}

.hero-title {
  font-size: 52px;
  font-weight: bold;
  margin-bottom: 20px;
  text-shadow: 2px 2px 8px rgba(0, 0, 0, 0.3);
}

.hero-subtitle {
  font-size: 20px;
  margin-bottom: 50px;
  opacity: 0.95;
  max-width: 600px;
  margin-left: auto;
  margin-right: auto;
  line-height: 1.6;
  text-shadow: 1px 1px 4px rgba(0, 0, 0, 0.3);
}

.hero-actions {
  display: flex;
  gap: 20px;
  justify-content: center;
  margin-bottom: 80px;
}

.primary-btn {
  background: linear-gradient(135deg, #E6A23C, #eebe77);
  border: none;
  border-radius: 10px;
  padding: 14px 32px;
  font-size: 16px;
  font-weight: 500;
  transition: all 0.3s ease;
  color: white;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.primary-btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 20px rgba(230, 162, 60, 0.6);
}

.secondary-btn {
  background: rgba(255, 255, 255, 0.2);
  border: 2px solid rgba(255, 255, 255, 0.5);
  color: white;
  border-radius: 10px;
  padding: 14px 32px;
  font-size: 16px;
  font-weight: 500;
  backdrop-filter: blur(10px);
  transition: all 0.3s ease;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.secondary-btn:hover {
  background: rgba(255, 255, 255, 0.3);
  border-color: rgba(255, 255, 255, 0.8);
  transform: translateY(-3px);
}

.hero-stats {
  display: flex;
  justify-content: center;
  gap: 80px;
  flex-wrap: wrap;
}

.stat-item {
  text-align: center;
}

.stat-number {
  font-size: 36px;
  font-weight: bold;
  margin-bottom: 8px;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
  background: linear-gradient(135deg, #E6A23C, #ffd8a6);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.stat-label {
  font-size: 14px;
  opacity: 0.95;
  color: #e8f5e8;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.3);
}

/* 其他样式保持不变 */
/* ... 其余样式代码与之前相同 ... */

/* 通用容器样式 */
.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.section-title {
  text-align: center;
  font-size: 36px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #1a5632;
  position: relative;
}

.section-subtitle {
  text-align: center;
  font-size: 16px;
  color: #5a7255;
  margin-bottom: 60px;
  max-width: 800px;
  margin-left: auto;
  margin-right: auto;
  line-height: 1.6;
}

.section-title::after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background: linear-gradient(90deg, #67C23A, #E6A23C);
  border-radius: 2px;
}

/* 特色区域样式 */
.features-section {
  padding: 100px 0;
  background: linear-gradient(135deg, #f8fff8 0%, #f0f9f0 100%);
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 40px;
}

.feature-card {
  text-align: center;
  padding: 50px 30px;
  border-radius: 16px;
  background: white;
  transition: all 0.3s ease;
  border: 1px solid #e8f5e8;
  position: relative;
  overflow: hidden;
}

.feature-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, #67C23A, #E6A23C);
}

.feature-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 20px 40px rgba(103, 194, 58, 0.15);
  border-color: #67C23A;
}

.feature-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 30px;
  color: white;
}

.feature-icon.primary {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
}

.feature-icon.success {
  background: linear-gradient(135deg, #67C23A, #85CE61);
}

.feature-icon.warning {
  background: linear-gradient(135deg, #E6A23C, #ebb563);
}

.feature-icon.info {
  background: linear-gradient(135deg, #909399, #a6a9ad);
}

.feature-card h3 {
  font-size: 22px;
  font-weight: 600;
  margin-bottom: 20px;
  color: #1a5632;
}

.feature-card p {
  color: #5a7255;
  line-height: 1.7;
  font-size: 15px;
}

/* 产品区域样式 */
.products-section {
  padding: 100px 0;
  background: white;
}

.region-tabs {
  margin-top: 20px;
}

.procurement-badge,
.view-only-badge {
  text-align: center;
  margin-bottom: 30px;
}

.procurement-tag {
  background: linear-gradient(135deg, #67C23A, #85CE61);
  border: none;
  color: white;
  padding: 8px 16px;
  font-weight: 500;
}

.view-only-tag {
  background: linear-gradient(135deg, #909399, #a6a9ad);
  border: none;
  color: white;
  padding: 8px 16px;
  font-weight: 500;
}

.products-tabs {
  margin-top: 20px;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
  margin-top: 20px;
}

.product-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  border: 1px solid #f0f0f0;
}

.product-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
}

.product-image {
  width: 100%;
  height: 180px;
  background: #f8f9fa;
  display: flex;
  align-items: center;
  justify-content: center;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.product-info {
  padding: 20px;
}

.product-info h4 {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 8px;
  color: #1a5632;
}

.product-desc {
  color: #666;
  font-size: 14px;
  margin-bottom: 12px;
  line-height: 1.4;
}

.product-price {
  display: flex;
  align-items: baseline;
  margin-bottom: 16px;
}

.price {
  font-size: 20px;
  font-weight: bold;
  color: #e6a23c;
}

.unit {
  font-size: 12px;
  color: #999;
  margin-left: 4px;
}

.product-actions {
  display: flex;
  gap: 8px;
}

.category-showcase {
  padding: 20px 0;
}

.category-showcase h3 {
  font-size: 24px;
  color: #1a5632;
  margin-bottom: 12px;
}

.category-showcase p {
  color: #5a7255;
  line-height: 1.6;
  margin-bottom: 24px;
}

.national-products {
  padding: 20px 0;
}

.national-products h3 {
  font-size: 24px;
  color: #1a5632;
  margin-bottom: 12px;
}

.national-products p {
  color: #5a7255;
  line-height: 1.6;
  margin-bottom: 24px;
}

/* 流程区域样式 */
.process-section {
  padding: 100px 0;
  background: linear-gradient(135deg, #f8fff8 0%, #f0f9f0 100%);
}

.process-steps {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 50px;
  max-width: 1100px;
  margin: 0 auto;
}

.process-step {
  text-align: center;
  position: relative;
}

.process-step::after {
  content: '';
  position: absolute;
  top: 40px;
  right: -25px;
  width: 50px;
  height: 2px;
  background: linear-gradient(90deg, #67C23A, #E6A23C);
  opacity: 0.5;
}

.process-step:last-child::after {
  display: none;
}

.step-icon {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #67C23A, #85CE61);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 25px;
  color: white;
  transition: all 0.3s ease;
}

.process-step:hover .step-icon {
  transform: scale(1.1);
  box-shadow: 0 10px 25px rgba(103, 194, 58, 0.3);
}

.step-content h3 {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 15px;
  color: #1a5632;
}

.step-content p {
  color: #5a7255;
  line-height: 1.6;
}

/* 角色区域样式 - 修改为三列并排 */
.roles-section {
  padding: 100px 0;
  background: white;
}

.roles-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
  max-width: 1200px;
  margin: 0 auto;
}

.role-card {
  background: white;
  padding: 40px 30px;
  border-radius: 16px;
  text-align: center;
  box-shadow: 0 8px 24px rgba(103, 194, 58, 0.1);
  transition: all 0.3s ease;
  border: 2px solid transparent;
  position: relative;
  overflow: hidden;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.role-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 5px;
}

.buyer-role::before {
  background: linear-gradient(90deg, #67C23A, #85CE61);
}

.supplier-role::before {
  background: linear-gradient(90deg, #409EFF, #66b1ff);
}

.government-role::before {
  background: linear-gradient(90deg, #E6A23C, #ebb563);
}

.role-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 16px 32px rgba(103, 194, 58, 0.15);
  border-color: #e8f5e8;
}

.role-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 25px;
  color: white;
  transition: all 0.3s ease;
  flex-shrink: 0;
}

.role-icon.success {
  background: linear-gradient(135deg, #67C23A, #85CE61);
}

.role-icon.primary {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
}

.role-icon.warning {
  background: linear-gradient(135deg, #E6A23C, #ebb563);
}

.role-card:hover .role-icon {
  transform: scale(1.05);
}

.role-card h3 {
  font-size: 22px;
  font-weight: 600;
  margin-bottom: 12px;
  color: #1a5632;
  flex-shrink: 0;
}

.role-desc {
  color: #5a7255;
  margin-bottom: 25px;
  font-size: 15px;
  flex-shrink: 0;
}

.role-features {
  text-align: left;
  margin-bottom: 30px;
  color: #5a7255;
  flex: 1;
}

.role-features li {
  margin-bottom: 10px;
  padding-left: 0;
  list-style: none;
  position: relative;
  padding-left: 22px;
  font-size: 14px;
  line-height: 1.5;
}

.role-features li::before {
  content: '✓';
  position: absolute;
  left: 0;
  color: #67C23A;
  font-weight: bold;
  font-size: 14px;
}

.role-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 8px;
  border: none;
  transition: all 0.3s ease;
  color: white;
  margin-top: auto;
  flex-shrink: 0;
}

.role-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

/* 页脚样式 */
.footer {
  background: linear-gradient(135deg, #1a5632 0%, #2d7a4d 100%);
  color: white;
  padding: 80px 0 30px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 50px;
  margin-bottom: 50px;
}

.footer-section h4 {
  margin-bottom: 20px;
  font-size: 18px;
  color: #E6A23C;
}

.footer-section p,
.footer-section a {
  color: #c8e6c9;
  margin-bottom: 12px;
  display: block;
  text-decoration: none;
  transition: color 0.3s ease;
}

.footer-section a:hover {
  color: #E6A23C;
}

.footer-bottom {
  text-align: center;
  padding-top: 30px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  color: #a5d6a7;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .roles-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 25px;
  }
}

@media (max-width: 768px) {
  .nav-menu {
    display: none;
  }

  .hero-title {
    font-size: 36px;
  }

  .hero-subtitle {
    font-size: 16px;
  }

  .hero-actions {
    flex-direction: column;
    align-items: center;
    gap: 15px;
  }

  .hero-stats {
    gap: 40px;
  }

  .section-title {
    font-size: 28px;
  }

  .features-grid,
  .process-steps,
  .roles-grid {
    grid-template-columns: 1fr;
  }

  .process-step::after {
    display: none;
  }

  .role-card {
    padding: 30px 20px;
  }

  .products-grid {
    grid-template-columns: 1fr;
  }

  .carousel-btn {
    width: 40px;
    height: 40px;
  }

  .carousel-btn.prev {
    left: 15px;
  }

  .carousel-btn.next {
    right: 15px;
  }
}

@media (max-width: 480px) {
  .nav-container {
    padding: 0 15px;
  }

  .hero-content {
    padding: 0 15px;
  }

  .container {
    padding: 0 15px;
  }

  .feature-card {
    padding: 30px 20px;
  }

  .hero-section {
    height: 80vh;
    min-height: 600px;
  }
}
</style>