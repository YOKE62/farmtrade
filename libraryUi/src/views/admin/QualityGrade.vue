<template>
  <div class="quality-grade-page">
    <!-- 公共导航栏 -->
    <Navbar />

    <!-- 主体内容 -->
    <main class="main-container">
      <div class="page-header">
        <h1 class="page-title">品质分级管理</h1>
        <p class="page-desc">设置各类农产品的品质分级标准，用于采购需求匹配与产品质量审核</p>
      </div>

      <!-- 操作栏 -->
      <div class="operation-bar">
        <el-button type="success" @click="openAddGradeDialog">
          <el-icon><Plus /></el-icon> 新增分级标准
        </el-button>
        <el-button type="primary" @click="handleImport">
          <el-icon><Upload /></el-icon> 批量导入
        </el-button>
        <el-button type="default" @click="handleExport">
          <el-icon><Download /></el-icon> 导出标准
        </el-button>
      </div>

      <!-- 分级标准列表 -->
      <div class="grade-list mt-20">
        <el-card shadow="hover" class="list-card">
          <el-table
              :data="gradeList"
              border
              stripe
              class="w-full"
              :header-cell-style="{ background: '#f8fff8', color: '#1a5632' }"
              @selection-change="handleSelectionChange"
          >
            <el-table-column type="selection" width="55" />
            <el-table-column label="标准ID" prop="id" width="120" />
            <el-table-column label="产品品类" prop="categoryName" width="150" />
            <el-table-column label="分级名称" prop="gradeName" width="150" />
            <el-table-column label="核心指标" width="250">
              <template #default="scope">
                <div class="indicator-list">
                  <div v-for="(item, idx) in scope.row.indicators" :key="idx" class="indicator-item">
                    {{ item.name }}：{{ item.min }} - {{ item.max }} {{ item.unit }}
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="分级描述" prop="description" width="200" />
            <el-table-column label="状态" width="120">
              <template #default="scope">
                <el-switch
                    v-model="scope.row.status"
                    :active-value="1"
                    :inactive-value="0"
                    @change="handleStatusChange(scope.row.id, scope.row.status)"
                />
              </template>
            </el-table-column>
            <el-table-column label="操作" width="180">
              <template #default="scope">
                <el-button type="text" @click="openEditGradeDialog(scope.row)">编辑</el-button>
                <el-button type="text" @click="handleDelete(scope.row.id)" class="text-danger">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 分页 -->
          <div class="pagination mt-20">
            <el-pagination
                @size-change="handleSizeChange"
                @current-change="handleCurrentChange"
                :current-page="currentPage"
                :page-sizes="[10, 20, 50]"
                :page-size="pageSize"
                layout="total, sizes, prev, pager, next, jumper"
                :total="totalCount"
            />
          </div>
        </el-card>
      </div>
    </main>

    <!-- 新增/编辑分级标准弹窗 -->
    <el-dialog
        v-model="gradeDialogVisible"
        :title="isEditMode ? '编辑分级标准' : '新增分级标准'"
        width="700px"
    >
      <el-form
          :model="gradeForm"
          ref="gradeFormRef"
          :rules="gradeRules"
          label-width="120px"
          class="grade-form"
      >
        <el-form-item label="产品品类" prop="categoryId">
          <el-select
              v-model="gradeForm.categoryId"
              placeholder="选择产品品类"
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

        <el-form-item label="分级名称" prop="gradeName">
          <el-input
              v-model="gradeForm.gradeName"
              placeholder="例如：特级、一级、二级"
              class="w-full"
          />
        </el-form-item>

        <el-form-item label="核心指标" prop="indicators">
          <div class="indicators-container">
            <div
                class="indicator-item"
                v-for="(item, index) in gradeForm.indicators"
                :key="index"
            >
              <el-row :gutter="15">
                <el-col :span="8">
                  <el-select
                      v-model="item.name"
                      placeholder="选择指标"
                      class="w-full"
                  >
                    <el-option label="甜度" value="甜度" />
                    <el-option label="含水率" value="含水率" />
                    <el-option label="果径" value="果径" />
                    <el-option label="长度" value="长度" />
                    <el-option label="纯度" value="纯度" />
                  </el-select>
                </el-col>
                <el-col :span="6">
                  <el-input
                      v-model="item.min"
                      placeholder="最小值"
                      type="number"
                      class="w-full"
                  />
                </el-col>
                <el-col :span="6">
                  <el-input
                      v-model="item.max"
                      placeholder="最大值"
                      type="number"
                      class="w-full"
                  />
                </el-col>
                <el-col :span="4">
                  <el-input
                      v-model="item.unit"
                      placeholder="单位"
                      class="w-full"
                  />
                </el-col>
                <el-col :span="1">
                  <el-button
                      type="text"
                      class="text-danger"
                      @click="removeIndicator(index)"
                  >
                    <el-icon><Delete /></el-icon>
                  </el-button>
                </el-col>
              </el-row>
            </div>
            <el-button
                type="text"
                class="add-indicator-btn"
                @click="addIndicator"
            >
              <el-icon><Plus /></el-icon> 添加指标
            </el-button>
          </div>
        </el-form-item>

        <el-form-item label="分级描述" prop="description">
          <el-input
              v-model="gradeForm.description"
              type="textarea"
              placeholder="描述该分级的具体要求（如：果形端正、无病虫害、甜度≥14%）"
              rows="3"
              class="w-full"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="gradeDialogVisible = false">取消</el-button>
        <el-button type="success" @click="submitGradeForm">确认</el-button>
      </template>
    </el-dialog>

    <!-- 公共页脚 -->
    <Footer />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElForm, ElMessage, ElMessageBox, ElDialog } from 'element-plus'
import { Plus, Upload, Download, Delete } from '@element-plus/icons-vue'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
// 弹窗相关
const gradeDialogVisible = ref(false)
const isEditMode = ref(false)
// 表单引用
const gradeFormRef = ref<InstanceType<typeof ElForm>>()
// 选中的数据
const selectedIds = ref<string[]>([])

// 分页数据
const currentPage = ref(1)
const pageSize = ref(10)
const totalCount = ref(23) // 模拟总条数

// 表单数据
const gradeForm = reactive({
  id: '',
  categoryId: '',
  gradeName: '',
  indicators: [
    { name: '', min: '', max: '', unit: '' }
  ],
  description: ''
})

// 验证规则
const gradeRules = reactive({
  categoryId: [{ required: true, message: '请选择产品品类', trigger: 'change' }],
  gradeName: [{ required: true, message: '请填写分级名称', trigger: 'blur' }],
  indicators: [
    {
      required: true,
      message: '请至少添加一个核心指标',
      trigger: 'change',
      validator: (rule: any, value: any[], callback: any) => {
        const valid = value.some(item => item.name && item.min !== '' && item.max !== '' && item.unit)
        valid ? callback() : callback(new Error('至少有一个指标需填写完整'))
      }
    }
  ],
  description: [{ required: true, message: '请填写分级描述', trigger: 'blur', min: 20 }]
})

// 模拟数据
const categoryList = reactive([
  { id: 'C001', name: '粮食作物' },
  { id: 'C002', name: '特色果蔬' },
  { id: 'C003', name: '中药材' },
  { id: 'C004', name: '水产养殖' },
  { id: 'C005', name: '地方特产' }
])

const gradeList = ref([
  {
    id: 'G001',
    categoryId: 'C002',
    categoryName: '特色果蔬',
    gradeName: '特级',
    indicators: [
      { name: '甜度', min: '14', max: '18', unit: '%' },
      { name: '果径', min: '80', max: '100', unit: 'mm' }
    ],
    description: '果形端正，色泽鲜艳，无病虫害，无畸形，甜度≥14%，果径≥80mm',
    status: 1
  },
  {
    id: 'G002',
    categoryId: 'C002',
    categoryName: '特色果蔬',
    gradeName: '一级',
    indicators: [
      { name: '甜度', min: '12', max: '14', unit: '%' },
      { name: '果径', min: '70', max: '80', unit: 'mm' }
    ],
    description: '果形较端正，色泽良好，无明显病虫害，甜度≥12%，果径≥70mm',
    status: 1
  },
  {
    id: 'G003',
    categoryId: 'C003',
    categoryName: '中药材',
    gradeName: '一级',
    indicators: [
      { name: '纯度', min: '95', max: '100', unit: '%' },
      { name: '含水率', min: '8', max: '12', unit: '%' }
    ],
    description: '无杂质，无霉变，纯度≥95%，含水率8%-12%，符合中药材药典标准',
    status: 1
  }
])

// 方法
const openAddGradeDialog = () => {
  // 重置表单
  gradeForm.id = ''
  gradeForm.categoryId = ''
  gradeForm.gradeName = ''
  gradeForm.indicators = [{ name: '', min: '', max: '', unit: '' }]
  gradeForm.description = ''
  isEditMode.value = false
  gradeDialogVisible.value = true
}

const openEditGradeDialog = (row: any) => {
  // 填充表单数据
  gradeForm.id = row.id
  gradeForm.categoryId = row.categoryId
  gradeForm.gradeName = row.gradeName
  gradeForm.indicators = JSON.parse(JSON.stringify(row.indicators)) // 深拷贝
  gradeForm.description = row.description
  isEditMode.value = true
  gradeDialogVisible.value = true
}

const addIndicator = () => {
  gradeForm.indicators.push({ name: '', min: '', max: '', unit: '' })
}

const removeIndicator = (index: number) => {
  if (gradeForm.indicators.length <= 1) {
    ElMessage.warning('至少保留一个核心指标')
    return
  }
  gradeForm.indicators.splice(index, 1)
}

const submitGradeForm = async () => {
  // 表单验证
  await gradeFormRef?.validate()
  // 模拟提交
  if (isEditMode.value) {
    // 编辑
    const index = gradeList.value.findIndex(item => item.id === gradeForm.id)
    if (index !== -1) {
      gradeList.value[index] = {
        ...gradeList.value[index],
        categoryName: categoryList.find(c => c.id === gradeForm.categoryId)?.name || '',
        gradeName: gradeForm.gradeName,
        indicators: gradeForm.indicators,
        description: gradeForm.description
      }
    }
    ElMessage.success('分级标准编辑成功')
  } else {
    // 新增
    const newGrade = {
      id: `G${Math.floor(Math.random() * 1000).toString().padStart(3, '0')}`,
      categoryId: gradeForm.categoryId,
      categoryName: categoryList.find(c => c.id === gradeForm.categoryId)?.name || '',
      gradeName: gradeForm.gradeName,
      indicators: gradeForm.indicators,
      description: gradeForm.description,
      status: 1
    }
    gradeList.value.unshift(newGrade)
    totalCount.value++
    ElMessage.success('分级标准新增成功')
  }
  gradeDialogVisible.value = false
}

const handleStatusChange = (id: string, status: number) => {
  const grade = gradeList.value.find(item => item.id === id)
  if (grade) {
    grade.status = status
    ElMessage.success(`分级标准${id}已${status === 1 ? '启用' : '禁用'}`)
  }
}

const handleDelete = (id: string) => {
  ElMessageBox.confirm(
      '确认删除该分级标准？删除后将无法恢复',
      '删除确认',
      {
        confirmButtonText: '确认删除',
        cancelButtonText: '取消',
        type: 'danger'
      }
  ).then(() => {
    gradeList.value = gradeList.value.filter(item => item.id !== id)
    totalCount.value--
    ElMessage.success(`分级标准${id}已删除`)
  })
}

const handleSelectionChange = (val: any[]) => {
  selectedIds.value = val.map(item => item.id)
}

const handleImport = () => {
  ElMessage.info('批量导入功能（开发中）')
}

const handleExport = () => {
  ElMessage.info('导出分级标准功能（开发中）')
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
}
</script>

<style scoped>
.quality-grade-page {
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

.operation-bar { display: flex; gap: 15px; }

.mt-20 { margin-top: 20px; }

.list-card { background-color: white; border-radius: 12px; padding: 20px; }

.indicator-list { line-height: 1.8; }
.indicator-item { font-size: 13px; color: #5a7255; }

.grade-form { margin-top: 20px; }
.indicators-container { margin-top: 10px; }
.indicator-item { margin-bottom: 15px; padding-bottom: 15px; border-bottom: 1px dashed #f0f0f0; }
.indicator-item:last-child { margin-bottom: 0; padding-bottom: 0; border-bottom: none; }
.add-indicator-btn { margin-top: 10px; }

.pagination { display: flex; justify-content: center; }

/* 响应式 */
@media (max-width: 1024px) {
  .el-table { font-size: 12px; }
  .indicator-list { max-height: 80px; overflow-y: auto; }
}
</style>