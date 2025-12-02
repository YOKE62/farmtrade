<template>
  <div class="data-board-page">
    <!-- 公共导航栏 -->
    <Navbar />

    <!-- 主体内容 -->
    <main class="main-container">
      <div class="page-header">
        <h1 class="page-title">数据运营分析看板</h1>
        <p class="page-desc">实时监控平台交易数据、供需匹配情况、县域农产品分布等核心指标</p>
      </div>

      <!-- 筛选与时间选择 -->
      <div class="filter-bar">
        <el-card shadow="hover" class="filter-card">
          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="时间范围">
                <el-select v-model="timeRangeType" placeholder="选择时间范围" class="w-full">
                  <el-option label="近7天" value="7d" />
                  <el-option label="近30天" value="30d" />
                  <el-option label="近90天" value="90d" />
                  <el-option label="自定义" value="custom" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12" v-if="timeRangeType === 'custom'">
              <el-form-item label="自定义时间">
                <el-date-picker
                    v-model="customTimeRange"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-button type="primary" @click="handleRefresh" class="w-full">
                <el-icon><Refresh /></el-icon> 刷新数据
              </el-button>
            </el-col>
          </el-row>
        </el-card>
      </div>

      <!-- 核心指标概览 -->
      <div class="core-indicators mt-20">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-card shadow="hover" class="indicator-card">
              <div class="indicator-header">
                <el-icon class="indicator-icon success"><TrendCharts /></el-icon>
                <h3 class="indicator-title">平台交易总额</h3>
              </div>
              <div class="indicator-value">¥{{ totalTradeAmount.toLocaleString() }}</div>
              <div class="indicator-change">
                <span class="rise">↑{{ tradeAmountGrowth }}%</span>
                <span class="compare">较上月</span>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="indicator-card">
              <div class="indicator-header">
                <el-icon class="indicator-icon primary"><Shop /></el-icon>
                <h3 class="indicator-title">活跃采购商数</h3>
              </div>
              <div class="indicator-value">{{ activePurchaserCount }}</div>
              <div class="indicator-change">
                <span class="rise">↑{{ purchaserGrowth }}%</span>
                <span class="compare">较上月</span>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="indicator-card">
              <div class="indicator-header">
                <el-icon class="indicator-icon warning"><UserFilled /></el-icon>
                <h3 class="indicator-title">活跃供应商数</h3>
              </div>
              <div class="indicator-value">{{ activeSupplierCount }}</div>
              <div class="indicator-change">
                <span class="rise">↑{{ supplierGrowth }}%</span>
                <span class="compare">较上月</span>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card shadow="hover" class="indicator-card">
              <div class="indicator-header">
                <el-icon class="indicator-icon info"><CheckCircle /></el-icon>
                <h3 class="indicator-title">供需匹配率</h3>
              </div>
              <div class="indicator-value">{{ matchRate }}%</div>
              <div class="indicator-change">
                <span class="rise">↑{{ matchRateGrowth }}%</span>
                <span class="compare">较上月</span>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>

      <!-- 图表区域 -->
      <div class="chart-area mt-30">
        <el-row :gutter="30">
          <!-- 交易趋势图 -->
          <el-col :span="12">
            <el-card shadow="hover" class="chart-card">
              <div class="chart-header">
                <h3 class="chart-title">交易总额趋势</h3>
                <el-select v-model="tradeTrendType" placeholder="选择维度" size="small">
                  <el-option label="按日" value="day" />
                  <el-option label="按周" value="week" />
                  <el-option label="按月" value="month" />
                </el-select>
              </div>
              <div class="chart-container">
                <div id="tradeTrendChart" class="chart" />
              </div>
            </el-card>
          </el-col>

          <!-- 产品品类分布 -->
          <el-col :span="12">
            <el-card shadow="hover" class="chart-card">
              <div class="chart-header">
                <h3 class="chart-title">产品品类分布</h3>
                <el-select v-model="categoryChartType" placeholder="选择图表类型" size="small">
                  <el-option label="饼图" value="pie" />
                  <el-option label="柱状图" value="bar" />
                </el-select>
              </div>
              <div class="chart-container">
                <div id="categoryDistributionChart" class="chart" />
              </div>
            </el-card>
          </el-col>

          <!-- 县域供需热力图 -->
          <el-col :span="12">
            <el-card shadow="hover" class="chart-card">
              <div class="chart-header">
                <h3 class="chart-title">县域供需热力图</h3>
                <el-select v-model="heatmapType" placeholder="选择类型" size="small">
                  <el-option label="供应热度" value="supply" />
                  <el-option label="需求热度" value="demand" />
                  <el-option label="交易热度" value="trade" />
                </el-select>
              </div>
              <div class="chart-container">
                <div id="countyHeatmapChart" class="chart" />
                <!-- 简化版：实际项目中使用ECharts地图组件 -->
                <div class="map-placeholder">
                  <img src="/images/map/jiangxi-county-map.png" alt="江西县域地图" class="map-image" />
                  <div class="map-legend">
                    <div class="legend-item">
                      <div class="legend-color high"></div>
                      <span>高热度</span>
                    </div>
                    <div class="legend-item">
                      <div class="legend-color medium"></div>
                      <span>中热度</span>
                    </div>
                    <div class="legend-item">
                      <div class="legend-color low"></div>
                      <span>低热度</span>
                    </div>
                  </div>
                </div>
              </div>
            </el-card>
          </el-col>

          <!-- 供需匹配TOP10 -->
          <el-col :span="12">
            <el-card shadow="hover" class="chart-card">
              <div class="chart-header">
                <h3 class="chart-title">供需匹配TOP10品类</h3>
                <el-select v-model="topChartType" placeholder="选择排序" size="small">
                  <el-option label="匹配率" value="matchRate" />
                  <el-option label="交易金额" value="tradeAmount" />
                </el-select>
              </div>
              <div class="chart-container">
                <div id="topMatchChart" class="chart" />
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>

      <!-- 数据详情表格 -->
      <div class="data-table-section mt-30">
        <el-card shadow="hover" class="table-card">
          <div class="table-header">
            <h3 class="table-title">近期交易数据详情</h3>
            <el-button type="default" @click="handleExportTable">
              <el-icon><Download /></el-icon> 导出数据
            </el-button>
          </div>
          <el-table
              :data="tradeDataList"
              border
              stripe
              class="w-full mt-10"
              :header-cell-style="{ background: '#f8fff8', color: '#1a5632' }"
          >
            <el-table-column label="订单ID" prop="orderId" width="150" />
            <el-table-column label="交易时间" prop="tradeTime" width="180" />
            <el-table-column label="产品品类" prop="categoryName" width="120" />
            <el-table-column label="采购商" prop="purchaserName" width="200" />
            <el-table-column label="供应商数" prop="supplierCount" width="100" />
            <el-table-column label="交易金额" prop="tradeAmount" width="120">
              <template #default="scope">
                <span class="amount">¥{{ scope.row.tradeAmount.toLocaleString() }}</span>
              </template>
            </el-table-column>
            <el-table-column label="交易状态" prop="status" width="120">
              <template #default="scope">
                <el-tag
                    :type="scope.row.status === 'completed' ? 'success' : 'warning'"
                >
                  {{ scope.row.status === 'completed' ? '已完成' : '进行中' }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
    </main>

    <!-- 公共页脚 -->
    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Refresh, TrendCharts, Shop, UserFilled, CheckCircle, Download } from '@element-plus/icons-vue'
// 引入ECharts（实际项目需安装依赖：npm install echarts @vueuse/core）
import * as echarts from 'echarts'
import { useElementSize } from '@vueuse/core'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'

// 筛选条件
const timeRangeType = ref('30d')
const customTimeRange = ref<[Date, Date]>([new Date(Date.now() - 30 * 24 * 60 * 60 * 1000), new Date()])
// 图表类型选择
const tradeTrendType = ref('day')
const categoryChartType = ref('pie')
const heatmapType = ref('trade')
const topChartType = ref('matchRate')

// 核心指标数据（模拟）
const totalTradeAmount = ref(12586000) // 交易总额（元）
const activePurchaserCount = ref(236) // 活跃采购商数
const activeSupplierCount = ref(892) // 活跃供应商数
const matchRate = ref(86.3) // 供需匹配率（%）
// 增长数据
const tradeAmountGrowth = ref(18.5)
const purchaserGrowth = ref(12.3)
const supplierGrowth = ref(25.7)
const matchRateGrowth = ref(5.2)

// 交易数据详情（模拟）
const tradeDataList = ref([
  {
    orderId: 'ORD20240601001',
    tradeTime: '2024-06-01 11:15:00',
    categoryName: '特色果蔬',
    purchaserName: '南昌市赣鄱农产品批发有限公司',
    supplierCount: 2,
    tradeAmount: 59000,
    status: 'completed'
  },
  {
    orderId: 'ORD20240601002',
    tradeTime: '2024-06-01 14:30:00',
    categoryName: '中药材',
    purchaserName: '江西中医药集团有限公司',
    supplierCount: 1,
    tradeAmount: 47500,
    status: 'completed'
  },
  {
    orderId: 'ORD20240602001',
    tradeTime: '2024-06-02 09:20:00',
    categoryName: '粮食作物',
    purchaserName: '浙江省粮食集团有限公司',
    supplierCount: 3,
    tradeAmount: 135000,
    status: '进行中'
  }
])

// 图表实例
let tradeTrendChart: echarts.ECharts | null = null
let categoryDistributionChart: echarts.ECharts | null = null
let topMatchChart: echarts.ECharts | null = null

// 初始化图表
const initCharts = () => {
  // 1. 交易趋势图
  const tradeTrendDom = document.getElementById('tradeTrendChart')
  if (tradeTrendDom) {
    tradeTrendChart = echarts.init(tradeTrendDom)
    const xData = tradeTrendType.value === 'day'
        ? ['6/1', '6/5', '6/10', '6/15', '6/20', '6/25', '6/30']
        : ['第1周', '第2周', '第3周', '第4周']

    tradeTrendChart.setOption({
      tooltip: {
        trigger: 'axis',
        axisPointer: { type: 'shadow' }
      },
      grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
      xAxis: {
        type: 'category',
        data: xData,
        axisLine: { lineStyle: { color: '#ccc' } }
      },
      yAxis: {
        type: 'value',
        name: '交易金额（万元）',
        axisLine: { lineStyle: { color: '#ccc' } },
        splitLine: { lineStyle: { color: '#f0f0f0' } }
      },
      series: [{
        data: [120, 200, 150, 80, 70, 110, 130],
        type: 'line',
        smooth: true,
        areaStyle: { color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
            offset: 0, color: 'rgba(26, 86, 50, 0.2)'
          }, {
            offset: 1, color: 'rgba(26, 86, 50, 0)'
          }]) },
        lineStyle: { color: '#1a5632', width: 3 },
        itemStyle: { color: '#1a5632', borderRadius: 5 }
      }]
    })
  }

  // 2. 产品品类分布
  const categoryDom = document.getElementById('categoryDistributionChart')
  if (categoryDom) {
    categoryDistributionChart = echarts.init(categoryDom)
    const seriesType = categoryChartType.value === 'pie' ? 'pie' : 'bar'

    categoryDistributionChart.setOption({
      tooltip: { trigger: 'item' },
      legend: {
        orient: 'vertical',
        left: 'left',
        textStyle: { color: '#5a7255' }
      },
      series: [{
        name: '品类占比',
        data: [
          { value: 35, name: '特色果蔬' },
          { value: 25, name: '粮食作物' },
          { value: 20, name: '中药材' },
          { value: 12, name: '地方特产' },
          { value: 8, name: '水产养殖' }
        ],
        type: seriesType,
        radius: seriesType === 'pie' ? ['40%', '70%'] : undefined,
        itemStyle: {
          color: (params: any) => {
            const colors = ['#1a5632', '#409eff', '#e6a23c', '#909399', '#67c23a']
            return colors[params.dataIndex]
          }
        }
      }]
    })
  }

  // 3. 供需匹配TOP10
  const topMatchDom = document.getElementById('topMatchChart')
  if (topMatchDom) {
    topMatchChart = echarts.init(topMatchDom)
    const yData = [
      '信丰脐橙', '婺源绿茶', '樟树元胡', '余江富硒大米', '南丰蜜桔',
      '庐山云雾茶', '万年贡米', '泰和乌鸡', '广昌白莲', '崇仁麻鸡'
    ]
    const seriesData = topChartType.value === 'matchRate'
        ? [98.5, 96.3, 92.1, 89.7, 88.5, 86.2, 84.6, 82.3, 80.1, 78.5]
        : [2560, 1890, 1560, 1320, 1180, 980, 860, 750, 680, 590]

    topMatchChart.setOption({
      tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
      grid: { left: '10%', right: '4%', bottom: '3%', containLabel: true },
      xAxis: {
        type: 'value',
        name: topChartType.value === 'matchRate' ? '匹配率（%）' : '交易金额（万元）',
        axisLine: { lineStyle: { color: '#ccc' } },
        splitLine: { lineStyle: { color: '#f0f0f0' } }
      },
      yAxis: {
        type: 'category',
        data: yData,
        axisLine: { lineStyle: { color: '#ccc' } }
      },
      series: [{
        data: seriesData,
        type: 'bar',
        itemStyle: {
          color: (params: any) => {
            const color = new echarts.graphic.LinearGradient(0, 0, 1, 0, [{
              offset: 0, color: '#1a5632'
            }, {
              offset: 1, color: '#67c23a'
            }])
            return color
          }
        }
      }]
    })
  }
}

// 刷新数据
const handleRefresh = () => {
  ElMessage.info('数据刷新中...')
  // 模拟刷新数据
  setTimeout(() => {
    totalTradeAmount.value = Math.floor(totalTradeAmount.value * (1 + Math.random() * 0.02))
    matchRate.value = parseFloat((matchRate.value + (Math.random() - 0.5) * 0.5).toFixed(1))
    // 刷新图表
    if (tradeTrendChart) tradeTrendChart.resize()
    if (categoryDistributionChart) categoryDistributionChart.resize()
    if (topMatchChart) topMatchChart.resize()
    ElMessage.success('数据刷新成功')
  }, 1000)
}

// 导出表格数据
const handleExportTable = () => {
  ElMessage.info('数据导出中...（开发中）')
}

// 监听窗口大小变化， resize图表
const handleResize = () => {
  if (tradeTrendChart) tradeTrendChart.resize()
  if (categoryDistributionChart) categoryDistributionChart.resize()
  if (topMatchChart) topMatchChart.resize()
}

// 生命周期
onMounted(() => {
  initCharts()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  // 销毁图表
  if (tradeTrendChart) tradeTrendChart.dispose()
  if (categoryDistributionChart) categoryDistributionChart.dispose()
  if (topMatchChart) topMatchChart.dispose()
})
</script>

<style scoped>
.data-board-page {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: #f8fff8;
  min-height: 100vh;
}

.main-container {
  max-width: 1600px;
  margin: 0 auto;
  padding: 30px 20px;
}

.page-header { margin-bottom: 30px; }
.page-title { font-size: 28px; font-weight: bold; color: #1a5632; margin-bottom: 8px; }
.page-desc { color: #5a7255; font-size: 15px; }

.filter-card { background-color: white; border-radius: 12px; padding: 20px; }

.mt-20 { margin-top: 20px; }
.mt-30 { margin-top: 30px; }

/* 核心指标卡片 */
.indicator-card {
  background-color: white;
  border-radius: 12px;
  padding: 20px;
  height: 100%;
  display: flex;
  flex-direction: column;
}
.indicator-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}
.indicator-icon {
  font-size: 24px;
  margin-right: 10px;
}
.indicator-icon.success { color: #1a5632; }
.indicator-icon.primary { color: #409eff; }
.indicator-icon.warning { color: #e6a23c; }
.indicator-icon.info { color: #909399; }
.indicator-title {
  font-size: 16px;
  font-weight: 600;
  color: #5a7255;
}
.indicator-value {
  font-size: 28px;
  font-weight: bold;
  color: #1a5632;
  margin-bottom: 10px;
}
.indicator-change {
  display: flex;
  align-items: center;
  font-size: 14px;
}
.rise { color: #f56c6c; font-weight: 500; }
.compare { color: #909399; margin-left: 10px; }

/* 图表卡片 */
.chart-card {
  background-color: white;
  border-radius: 12px;
  padding: 20px;
  height: 100%;
}
.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}
.chart-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a5632;
}
.chart-container {
  width: 100%;
  height: 300px;
  position: relative;
}
.chart { width: 100%; height: 100%; }

/* 地图占位符 */
.map-placeholder {
  width: 100%;
  height: 100%;
  position: relative;
}
.map-image {
  width: 100%;
  height: 100%;
  object-fit: contain;
}
.map-legend {
  position: absolute;
  bottom: 10px;
  right: 20px;
  display: flex;
  gap: 20px;
  background: rgba(255, 255, 255, 0.8);
  padding: 8px 15px;
  border-radius: 20px;
}
.legend-item {
  display: flex;
  align-items: center;
  font-size: 12px;
  color: #5a7255;
}
.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  margin-right: 5px;
}
.legend-color.high { background-color: #f56c6c; }
.legend-color.medium { background-color: #e6a23c; }
.legend-color.low { background-color: #67c23a; }

/* 数据表格 */
.table-card {
  background-color: white;
  border-radius: 12px;
  padding: 20px;
}
.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.table-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a5632;
}
.amount {
  font-weight: bold;
  color: #e6a23c;
}

/* 响应式 */
@media (max-width: 1200px) {
  .el-row { flex-direction: column; }
  .el-col { width: 100% !important; margin-bottom: 20px; }
  .chart-container { height: 250px; }
}

@media (max-width: 768px) {
  .chart-container { height: 200px; }
  .indicator-value { font-size: 24px; }
}
</style>