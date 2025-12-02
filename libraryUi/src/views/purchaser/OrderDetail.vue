<template>
  <div class="order-detail-page">
    <!-- 公共导航栏 -->
    <Navbar />

    <!-- 主体内容 -->
    <main class="main-container">
      <div class="page-header">
        <h1 class="page-title">订单详情</h1>
        <p class="page-desc">订单编号：{{ orderId }} | 下单时间：{{ orderInfo.createTime }}</p>
      </div>

      <!-- 订单状态概览 -->
      <el-card shadow="hover" class="status-card">
        <div class="status-header">
          <el-tag :type="orderStatusTagType" size="large" class="order-status-tag">
            {{ orderInfo.status === 'pending_pay' ? '待支付' :
              orderInfo.status === 'pending_ship' ? '待发货' :
                  orderInfo.status === 'pending_receive' ? '待收货' : '已完成' }}
          </el-tag>
          <div class="order-actions">
            <el-button
                v-if="orderInfo.status === 'pending_pay'"
                type="success"
                @click="handlePay"
            >
              立即支付
            </el-button>
            <el-button
                v-if="orderInfo.status === 'pending_receive'"
                type="primary"
                @click="handleConfirmReceive"
            >
              确认收货
            </el-button>
            <el-button type="default" @click="goToOrderList">返回订单列表</el-button>
          </div>
        </div>

        <!-- 订单进度条 -->
        <div class="order-timeline mt-20">
          <el-timeline>
            <el-timeline-item
                :timestamp="orderInfo.createTime"
                placement="top"
                :icon="orderInfo.status !== 'pending_pay' ? 'el-icon-check' : 'el-icon-time'"
                :color="orderInfo.status !== 'pending_pay' ? 'success' : 'gray'"
            >
              订单创建成功，等待支付
            </el-timeline-item>
            <el-timeline-item
                :timestamp="orderInfo.payTime || '待支付'"
                placement="top"
                :icon="orderInfo.status !== 'pending_pay' && orderInfo.status !== 'pending_ship' ? 'el-icon-check' : 'el-icon-time'"
                :color="orderInfo.status !== 'pending_pay' && orderInfo.status !== 'pending_ship' ? 'success' : 'gray'"
            >
              支付完成，等待供应商发货
            </el-timeline-item>
            <el-timeline-item
                :timestamp="orderInfo.shipTime || '待发货'"
                placement="top"
                :icon="orderInfo.status !== 'pending_pay' && orderInfo.status !== 'pending_ship' && orderInfo.status !== 'pending_receive' ? 'el-icon-check' : 'el-icon-time'"
                :color="orderInfo.status !== 'pending_pay' && orderInfo.status !== 'pending_ship' && orderInfo.status !== 'pending_receive' ? 'success' : 'gray'"
            >
              全部供应商已发货，等待收货
            </el-timeline-item>
            <el-timeline-item
                :timestamp="orderInfo.completeTime || '待收货'"
                placement="top"
                :icon="orderInfo.status === 'completed' ? 'el-icon-check' : 'el-icon-time'"
                :color="orderInfo.status === 'completed' ? 'success' : 'gray'"
            >
              已确认收货，订单完成
            </el-timeline-item>
          </el-timeline>
        </div>
      </el-card>

      <!-- 订单基础信息 -->
      <div class="order-info-section mt-30">
        <h2 class="section-title">基础信息</h2>
        <el-card shadow="hover" class="info-card">
          <el-row :gutter="30">
            <el-col :span="12">
              <div class="info-group">
                <h3 class="info-title">采购商信息</h3>
                <div class="info-content">
                  <p><span class="label">公司名称：</span>{{ orderInfo.purchaser.companyName }}</p>
                  <p><span class="label">联系人：</span>{{ orderInfo.purchaser.contactPerson }}</p>
                  <p><span class="label">联系电话：</span>{{ orderInfo.purchaser.contactPhone }}</p>
                  <p><span class="label">电子邮箱：</span>{{ orderInfo.purchaser.email }}</p>
                </div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="info-group">
                <h3 class="info-title">交付信息</h3>
                <div class="info-content">
                  <p><span class="label">交付地址：</span>{{ orderInfo.deliveryAddr }}</p>
                  <p><span class="label">交付截止日期：</span>{{ orderInfo.deliveryDeadline }}</p>
                  <p><span class="label">物流方式：</span>{{ orderInfo.logisticsType }}</p>
                  <p><span class="label">物流单号：</span>{{ orderInfo.logisticsNo || '待发货后生成' }}</p>
                </div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </div>

      <!-- 供应商拆分明细 -->
      <div class="supplier-detail-section mt-30">
        <h2 class="section-title">供应商拆分明细（共{{ orderInfo.supplierList.length }}家）</h2>
        <el-card shadow="hover" class="detail-card" v-for="(supplier, index) in orderInfo.supplierList" :key="index">
          <div class="supplier-header">
            <h3 class="supplier-name">
              供应商{{ index + 1 }}：{{ supplier.name }}
              <el-tag size="small" class="supplier-status-tag" :type="supplier.status === 'shipped' ? 'success' : 'warning'">
                {{ supplier.status === 'shipped' ? '已发货' : '待发货' }}
              </el-tag>
            </h3>
            <el-button type="text" @click="goToSupplierTrace(supplier.id)">查看产地溯源</el-button>
          </div>

          <el-table
              :data="[supplier.product]"
              border
              stripe
              class="mt-10"
              :header-cell-style="{ background: '#f8fff8', color: '#1a5632' }"
          >
            <el-table-column label="产品名称" prop="name" width="200" />
            <el-table-column label="品种" prop="variety" width="120" />
            <el-table-column label="质量等级" prop="qualityGrade" width="120" />
            <el-table-column label="数量" width="120">
              <template #default="scope">
                {{ scope.row.quantity }} {{ scope.row.unit }}
              </template>
            </el-table-column>
            <el-table-column label="单价（元）" prop="unitPrice" width="120" />
            <el-table-column label="小计（元）" prop="subtotal" width="120" />
            <el-table-column label="物流成本（元）" prop="logisticsCost" width="120" />
          </el-table>

          <div class="supplier-summary mt-10">
            <p>
              <span class="label">供应商联系人：</span>{{ supplier.contactPerson }}
              <span class="label ml-20">联系电话：</span>{{ supplier.contactPhone }}
            </p>
            <p>
              <span class="label">发货时间：</span>{{ supplier.shipTime || '待发货' }}
              <span class="label ml-20">物流单号：</span>{{ supplier.logisticsNo || '待生成' }}
            </p>
            <p class="total">
              <span class="label">供应商订单小计：</span>
              <span class="amount">¥{{ supplier.totalAmount }}</span>
            </p>
          </div>
        </el-card>
      </div>

      <!-- 订单金额汇总 -->
      <div class="order-summary-section mt-30">
        <h2 class="section-title">金额汇总</h2>
        <el-card shadow="hover" class="summary-card">
          <el-table
              :data="[orderSummary]"
              border
              class="w-full"
              :header-cell-style="{ background: '#f8fff8', color: '#1a5632' }"
          >
            <el-table-column label="订单总数量" width="200">
              <template #default="scope">
                {{ scope.row.totalQuantity }} {{ scope.row.unit }}
              </template>
            </el-table-column>
            <el-table-column label="产品总金额（元）" prop="productTotal" width="200" />
            <el-table-column label="物流总费用（元）" prop="logisticsTotal" width="200" />
            <el-table-column label="订单总金额（元）" width="200">
              <template #default="scope">
                <span class="total-amount">¥{{ scope.row.orderTotal }}</span>
              </template>
            </el-table-column>
            <el-table-column label="支付方式" prop="payMethod" width="200" />
            <el-table-column label="支付时间" prop="payTime" width="200" />
          </el-table>
        </el-card>
      </div>
    </main>

    <!-- 公共页脚 -->
    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
const route = useRoute()
// 接收订单ID参数
const orderId = ref(route.params.orderId as string)

// 订单状态标签类型（计算属性）
const orderStatusTagType = computed(() => {
  if (orderInfo.status === 'pending_pay') return 'warning'
  if (orderInfo.status === 'pending_ship' || orderInfo.status === 'pending_receive') return 'primary'
  return 'success'
})

// 模拟订单信息
const orderInfo = reactive({
  createTime: '2024-06-01 10:30:00',
  payTime: '2024-06-01 11:15:00',
  shipTime: '2024-06-02 09:00:00',
  completeTime: '',
  status: 'pending_receive', // pending_pay:待支付, pending_ship:待发货, pending_receive:待收货, completed:已完成
  purchaser: {
    companyName: '南昌市赣鄱农产品批发有限公司',
    contactPerson: '刘达',
    contactPhone: '13970890123',
    email: 'liuda@ncps.com'
  },
  deliveryAddr: '南昌市青云谱区深圳农产品中心批发市场A10栋',
  deliveryDeadline: '2024-06-05',
  logisticsType: '抱团物流（顺丰）',
  logisticsNo: 'SF123456789012',
  supplierList: [
    {
      id: 'GY2024001',
      name: '信丰县脐橙种植基地',
      contactPerson: '黄勇',
      contactPhone: '13766456789',
      status: 'shipped', // shipped:已发货, pending:待发货
      shipTime: '2024-06-02 09:00:00',
      logisticsNo: 'SF123456789012-01',
      product: {
        name: '信丰县精品脐橙',
        variety: '纽荷尔',
        qualityGrade: '特级',
        quantity: '10000',
        unit: '斤',
        unitPrice: '5.80',
        subtotal: '58000.00',
        logisticsCost: '1000.00'
      },
      totalAmount: '59000.00'
    }
  ]
})

// 订单金额汇总
const orderSummary = reactive({
  totalQuantity: '10000',
  unit: '斤',
  productTotal: '58000.00',
  logisticsTotal: '1000.00',
  orderTotal: '59000.00',
  payMethod: '微信支付',
  payTime: '2024-06-01 11:15:00'
})

// 方法
const handlePay = () => {
  ElMessageBox.confirm(
      '确认支付订单金额¥59000.00元？',
      '支付确认',
      {
        confirmButtonText: '确认支付',
        cancelButtonText: '取消',
        type: 'warning'
      }
  ).then(() => {
    orderInfo.status = 'pending_ship'
    orderInfo.payTime = new Date().toLocaleString()
    orderSummary.payTime = orderInfo.payTime
    ElMessage.success('支付成功！')
  })
}

const handleConfirmReceive = () => {
  ElMessageBox.confirm(
      '确认已收到全部货物？',
      '收货确认',
      {
        confirmButtonText: '确认收货',
        cancelButtonText: '取消',
        type: 'info'
      }
  ).then(() => {
    orderInfo.status = 'completed'
    orderInfo.completeTime = new Date().toLocaleString()
    ElMessage.success('收货确认成功，订单已完成！')
  })
}

const goToOrderList = () => {
  router.push('/purchaser/order-list')
}

const goToSupplierTrace = (supplierId: string) => {
  router.push(`/purchaser/trace/${supplierId}`)
}
</script>

<style scoped>
.order-detail-page {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: #f8fff8;
  min-height: 100vh;
}

.main-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 30px 20px;
}

.page-header { margin-bottom: 30px; }
.page-title { font-size: 28px; font-weight: bold; color: #1a5632; margin-bottom: 8px; }
.page-desc { color: #5a7255; font-size: 15px; }

.status-card { background-color: white; border-radius: 12px; padding: 20px; }
.status-header { display: flex; justify-content: space-between; align-items: center; }
.order-status-tag { font-size: 16px; padding: 8px 16px; }
.order-actions { display: flex; gap: 15px; }

.mt-20 { margin-top: 20px; }
.mt-30 { margin-top: 30px; }

.section-title { font-size: 22px; font-weight: bold; color: #1a5632; margin-bottom: 15px; }

.info-card { background-color: white; border-radius: 12px; padding: 30px; }
.info-group { margin-bottom: 20px; }
.info-title { font-size: 18px; font-weight: 600; color: #1a5632; margin-bottom: 15px; }
.info-content { line-height: 2; }
.label { color: #5a7255; font-weight: 500; display: inline-block; width: 100px; }

.detail-card { background-color: white; border-radius: 12px; padding: 20px; margin-bottom: 20px; }
.supplier-header { display: flex; justify-content: space-between; align-items: center; }
.supplier-name { font-size: 16px; font-weight: 600; color: #1a5632; }
.supplier-status-tag { margin-left: 10px; }
.supplier-summary { line-height: 2; margin-top: 10px; }
.total { margin-top: 10px; font-weight: 500; }
.amount { color: #e6a23c; font-weight: bold; }

.summary-card { background-color: white; border-radius: 12px; padding: 20px; }
.total-amount { font-size: 18px; font-weight: bold; color: #e6a23c; }

/* 响应式 */
@media (max-width: 1024px) {
  .el-row { flex-direction: column; }
  .el-col { width: 100% !important; margin-bottom: 20px; }
  .status-header { flex-direction: column; align-items: flex-start; gap: 20px; }
}
</style>