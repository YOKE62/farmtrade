<template>
  <div class="demand-publish-page">
    <!-- 公共导航栏 -->
    <Navbar />

    <!-- 主体内容 -->
    <main class="main-container">
      <div class="page-header">
        <h1 class="page-title">发布大额采购需求</h1>
        <p class="page-desc">填写需求信息，系统将在10分钟内生成智能匹配方案</p>
      </div>

      <!-- 需求发布表单 -->
      <el-card shadow="hover" class="form-card">
        <el-form
            :model="demandForm"
            ref="demandFormRef"
            :rules="demandRules"
            label-width="140px"
            class="demand-form"
        >
          <!-- 基础信息 -->
          <el-form-item label="需求标题" prop="title">
            <el-input
                v-model="demandForm.title"
                placeholder="例如：采购信丰脐橙10000斤"
                maxlength="100"
                class="w-full"
            />
          </el-form-item>

          <el-row :gutter="24">
            <el-col :span="12">
              <el-form-item label="产品分类" prop="categoryId">
                <el-select
                    v-model="demandForm.categoryId"
                    placeholder="选择产品分类"
                    class="w-full"
                >
                  <el-option
                      v-for="category in categoryList"
                      :key="category.id"
                      :label="category.name"
                      :value="category.id"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="产品品种" prop="variety">
                <el-input
                    v-model="demandForm.variety"
                    placeholder="例如：纽荷尔脐橙、湘早籼45号"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
          </el-row>

          <!-- 数量与价格 -->
          <el-row :gutter="24">
            <el-col :span="8">
              <el-form-item label="需求数量" prop="quantity">
                <el-input-number
                    v-model="demandForm.quantity"
                    :min="100"
                    :step="100"
                    placeholder="最小100公斤"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="计量单位" prop="unit">
                <el-select
                    v-model="demandForm.unit"
                    placeholder="选择单位"
                    class="w-full"
                >
                  <el-option label="公斤" value="公斤" />
                  <el-option label="斤" value="斤" />
                  <el-option label="吨" value="吨" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="质量等级" prop="qualityGrade">
                <el-select
                    v-model="demandForm.qualityGrade"
                    placeholder="选择质量等级"
                    class="w-full"
                >
                  <el-option label="特级" value="特级" />
                  <el-option label="一级" value="一级" />
                  <el-option label="二级" value="二级" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="24">
            <el-col :span="12">
              <el-form-item label="最低报价（元）" prop="minPrice">
                <el-input
                    v-model="demandForm.minPrice"
                    placeholder="例如：4.5"
                    prefix-icon="el-icon-money"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="最高报价（元）" prop="maxPrice">
                <el-input
                    v-model="demandForm.maxPrice"
                    placeholder="例如：6.0"
                    prefix-icon="el-icon-money"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
          </el-row>

          <!-- 交付要求 -->
          <el-row :gutter="24">
            <el-col :span="12">
              <el-form-item label="交付截止日期" prop="deliveryDate">
                <el-date-picker
                    v-model="demandForm.deliveryDate"
                    type="date"
                    placeholder="选择截止日期"
                    :min-date="new Date()"
                    class="w-full"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="是否限定县域" prop="limitCounty">
                <el-switch
                    v-model="demandForm.limitCounty"
                    active-text="是"
                    inactive-text="否"
                />
              </el-form-item>
            </el-col>
          </el-row>

          <el-form-item
              label="限定县域"
              prop="countyIds"
              v-if="demandForm.limitCounty"
          >
            <el-select
                v-model="demandForm.countyIds"
                placeholder="选择县域（可多选）"
                multiple
                collapse-tags
                class="w-full"
            >
              <el-option
                  v-for="county in countyList"
                  :key="county.id"
                  :label="county.name"
                  :value="county.id"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="交付地址" prop="deliveryAddr">
            <el-input
                v-model="demandForm.deliveryAddr"
                type="textarea"
                placeholder="详细填写交付地址（如：南昌市青云谱区深圳农产品中心批发市场A10栋）"
                rows="2"
                class="w-full"
            />
          </el-form-item>

          <el-form-item label="特殊要求">
            <el-input
                v-model="demandForm.specialReq"
                type="textarea"
                placeholder="例如：需冷链运输、精美礼盒包装、提供质检报告"
                rows="3"
                class="w-full"
            />
          </el-form-item>

          <!-- 表单操作 -->
          <el-form-item class="form-actions">
            <el-upload
                class="upload-btn"
                action="#"
                :file-list="fileList"
                :before-upload="handleBeforeUpload"
                accept=".xlsx,.xls"
                :auto-upload="false"
            >
              <el-button type="primary" icon="el-icon-upload">批量导入需求</el-button>
            </el-upload>
            <div class="submit-group">
              <el-button type="default" @click="handleSaveDraft">保存草稿</el-button>
              <el-button type="warning" @click="handlePreview">预览</el-button>
              <el-button type="success" @click="handleSubmit">提交需求</el-button>
            </div>
          </el-form-item>
        </el-form>
      </el-card>
    </main>

    <!-- 公共页脚 -->
    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElForm, ElMessage } from 'element-plus'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
// 表单引用
const demandFormRef = ref<InstanceType<typeof ElForm>>()

// 表单数据
const demandForm = reactive({
  title: '',
  categoryId: '',
  variety: '',
  quantity: 1000,
  unit: '公斤',
  qualityGrade: '一级',
  minPrice: '',
  maxPrice: '',
  deliveryDate: '',
  limitCounty: false,
  countyIds: [],
  deliveryAddr: '',
  specialReq: ''
})

// 验证规则
const demandRules = reactive({
  title: [{ required: true, message: '请填写需求标题', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择产品分类', trigger: 'change' }],
  variety: [{ required: true, message: '请填写产品品种', trigger: 'blur' }],
  quantity: [{ required: true, message: '请填写需求数量', trigger: 'blur' }],
  unit: [{ required: true, message: '请选择计量单位', trigger: 'change' }],
  maxPrice: [{ required: true, message: '请填写最高报价', trigger: 'blur' }],
  deliveryDate: [{ required: true, message: '请选择交付截止日期', trigger: 'change' }],
  deliveryAddr: [{ required: true, message: '请填写交付地址', trigger: 'blur' }],
  countyIds: [
    {
      required: demandForm.limitCounty,
      message: '请选择限定县域',
      trigger: 'change'
    }
  ]
})

// 模拟数据
const categoryList = reactive([
  { id: 'C001', name: '粮食作物' },
  { id: 'C002', name: '特色果蔬' },
  { id: 'C003', name: '中药材' },
  { id: 'C004', name: '水产养殖' },
  { id: 'C005', name: '地方特产' }
])

const countyList = reactive([
  { id: '360722', name: '信丰县' },
  { id: '360121', name: '南昌县' },
  { id: '360424', name: '修水县' },
  { id: '360222', name: '浮梁县' },
  { id: '360821', name: '吉安县' }
])

const fileList = ref([])

// 方法
const handleBeforeUpload = (file: File) => {
  const isExcel = file.type.includes('excel')
  if (!isExcel) {
    ElMessage.error('请上传Excel文件（.xlsx/.xls）')
  }
  return isExcel
}

const handleSaveDraft = () => {
  ElMessage.success('草稿保存成功！可在"我的需求-草稿箱"查看')
}

const handlePreview = () => {
  ElMessage.info('需求预览弹窗（开发中）')
}

const handleSubmit = async () => {
  // 表单验证
  await demandFormRef?.validate()
  // 模拟提交接口
  ElMessage.success('需求发布成功！系统将在10分钟内生成匹配方案')
  // 跳转至方案列表页
  setTimeout(() => {
    router.push('/purchaser/solution-list')
  }, 1500)
}
</script>

<style scoped>
.demand-publish-page {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: #f8fff8;
  min-height: 100vh;
}

.main-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

.page-header { margin-bottom: 30px; }
.page-title { font-size: 28px; font-weight: bold; color: #1a5632; margin-bottom: 8px; }
.page-desc { color: #5a7255; font-size: 15px; }

.form-card { background-color: white; border-radius: 12px; padding: 30px; }
.demand-form { margin-top: 20px; }

.form-actions { display: flex; justify-content: space-between; align-items: center; margin-top: 20px; }
.upload-btn { margin-right: 20px; }
.submit-group { display: flex; gap: 15px; }

/* 响应式 */
@media (max-width: 768px) {
  .el-row { flex-direction: column; }
  .el-col { width: 100% !important; margin-bottom: 15px; }
  .form-actions { flex-direction: column; align-items: flex-start; gap: 20px; }
}
</style>