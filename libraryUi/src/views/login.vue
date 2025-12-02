<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-card">
        <!-- Logo和标题 -->
        <div class="login-header">
          <img src="https://p26-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/c4b53e67c8be4e8eab289b6caf65b91e.png~tplv-a9rns2rl98-24:720:720.png?rcl=202511211147439A4FB2D197ED2A48CF40&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1764301663&x-signature=1mymMjL77ccVyvrERBgej9IHdsc%3D"
               alt="赣乡直选"
               class="login-logo" />
          <h1 class="login-title">赣乡直选</h1>
          <p class="login-subtitle">好农产智能整合平台</p>
        </div>

        <!-- 角色选择卡片 -->
        <div class="role-selection">
          <h2 class="role-title">选择身份进入系统</h2>
          <p class="role-desc">选择您的角色身份快速进入系统（开发测试阶段）</p>

          <div class="role-cards">
            <!-- 采购商卡片 -->
            <div class="role-card purchaser" @click="loginAs('purchaser')">
              <div class="role-icon">
                <el-icon size="48"><ShoppingCart /></el-icon>
              </div>
              <h3>采购商</h3>
              <p class="role-desc">企业/商超/批发商</p>
              <ul class="role-features">
                <li>发布采购需求</li>
                <li>查看匹配方案</li>
                <li>管理订单</li>
                <li>浏览县域产品</li>
              </ul>
              <el-button type="success" class="login-btn">进入采购商系统</el-button>
            </div>

            <!-- 供应商卡片 -->
            <div class="role-card supplier" @click="loginAs('supplier')">
              <div class="role-icon">
                <el-icon size="48"><User /></el-icon>
              </div>
              <h3>供应商</h3>
              <p class="role-desc">农户/合作社/企业</p>
              <ul class="role-features">
                <li>发布供应信息</li>
                <li>响应需求邀请</li>
                <li>管理产品展示</li>
                <li>处理订单</li>
              </ul>
              <el-button type="primary" class="login-btn">进入供应商系统</el-button>
            </div>

            <!-- 管理员卡片 -->
            <div class="role-card admin" @click="loginAs('admin')">
              <div class="role-icon">
                <el-icon size="48"><Setting /></el-icon>
              </div>
              <h3>管理员</h3>
              <p class="role-desc">系统管理员</p>
              <ul class="role-features">
                <li>用户管理</li>
                <li>数据监控</li>
                <li>品质分级</li>
                <li>系统配置</li>
              </ul>
              <el-button type="warning" class="login-btn">进入管理系统</el-button>
            </div>
          </div>
        </div>

        <!-- 开发提示 -->
        <div class="dev-tip">
          <el-alert
              title="开发测试阶段提示"
              description="当前为前端开发测试阶段，点击对应角色按钮可直接进入系统，无需真实登录验证"
              type="info"
              :closable="false"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ShoppingCart, User, Setting } from '@element-plus/icons-vue'

const router = useRouter()

const loginAs = (role) => {
  // 模拟登录，存储用户角色信息
  localStorage.setItem('token', 'dev-token-' + Date.now())
  localStorage.setItem('userRole', role)
  localStorage.setItem('userInfo', JSON.stringify({
    name: role === 'purchaser' ? '测试采购商' :
        role === 'supplier' ? '测试供应商' : '系统管理员',
    companyName: role === 'purchaser' ? '江西农产品批发有限公司' :
        role === 'supplier' ? '信丰果业合作社' : '平台管理员',
    avatar: 'https://via.placeholder.com/100x100?text=' + (role === 'purchaser' ? '采购商' :
        role === 'supplier' ? '供应商' : '管理员')
  }))

  ElMessage.success(`已以${getRoleName(role)}身份登录`)

  // 跳转到对应角色的工作台
  setTimeout(() => {
    router.push(`/${role}/dashboard`)
  }, 500)
}

const getRoleName = (role) => {
  const roleMap = {
    purchaser: '采购商',
    supplier: '供应商',
    admin: '管理员'
  }
  return roleMap[role] || '用户'
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #1a5632 0%, #2d7a4d 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-container {
  width: 100%;
  max-width: 1200px;
}

.login-card {
  background: white;
  border-radius: 20px;
  padding: 40px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
}

.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.login-logo {
  height: 80px;
  width: auto;
  margin-bottom: 20px;
}

.login-title {
  font-size: 32px;
  font-weight: bold;
  color: #1a5632;
  margin: 0 0 8px 0;
}

.login-subtitle {
  color: #5a7255;
  font-size: 16px;
  margin: 0;
}

.role-selection {
  margin-bottom: 30px;
}

.role-title {
  text-align: center;
  font-size: 24px;
  color: #1a5632;
  margin-bottom: 8px;
}

.role-desc {
  text-align: center;
  color: #5a7255;
  margin-bottom: 40px;
}

.role-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  margin-bottom: 30px;
}

.role-card {
  background: #f8fff8;
  border: 2px solid #e8f5e8;
  border-radius: 16px;
  padding: 30px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}

.role-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
}

.role-card.purchaser::before {
  background: linear-gradient(90deg, #67C23A, #85CE61);
}

.role-card.supplier::before {
  background: linear-gradient(90deg, #409EFF, #66b1ff);
}

.role-card.admin::before {
  background: linear-gradient(90deg, #E6A23C, #ebb563);
}

.role-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  border-color: #67C23A;
}

.role-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  color: white;
}

.role-card.purchaser .role-icon {
  background: linear-gradient(135deg, #67C23A, #85CE61);
}

.role-card.supplier .role-icon {
  background: linear-gradient(135deg, #409EFF, #66b1ff);
}

.role-card.admin .role-icon {
  background: linear-gradient(135deg, #E6A23C, #ebb563);
}

.role-card h3 {
  font-size: 20px;
  font-weight: 600;
  color: #1a5632;
  margin: 0 0 8px 0;
}

.role-card .role-desc {
  color: #5a7255;
  margin-bottom: 20px;
  font-size: 14px;
}

.role-features {
  list-style: none;
  padding: 0;
  margin: 0 0 25px 0;
  text-align: left;
}

.role-features li {
  padding: 6px 0;
  color: #5a7255;
  font-size: 14px;
  position: relative;
  padding-left: 20px;
}

.role-features li::before {
  content: '✓';
  position: absolute;
  left: 0;
  color: #67C23A;
  font-weight: bold;
}

.login-btn {
  width: 100%;
  padding: 12px;
  font-weight: 500;
  border-radius: 8px;
  border: none;
}

.dev-tip {
  max-width: 600px;
  margin: 0 auto;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .login-card {
    padding: 20px;
  }

  .role-cards {
    grid-template-columns: 1fr;
  }

  .login-title {
    font-size: 24px;
  }
}
</style>
<!--<template>-->
<!--  <div class="login-container">-->
<!--    <div class="login-background"></div>-->

<!--    <div class="login-content">-->
<!--      <div class="login-left">-->
<!--        <h2>选择您的角色</h2>-->
<!--        <div class="role-cards">-->
<!--          <div-->
<!--              v-for="role in roles"-->
<!--              :key="role.id"-->
<!--              :class="['role-card', { 'active': selectedRole === role.id }]"-->
<!--              @click="selectRole(role.id)"-->
<!--          >-->
<!--            <div class="role-selector">-->
<!--              <div class="radio-circle">-->
<!--                <div class="radio-inner" v-if="selectedRole === role.id"></div>-->
<!--              </div>-->
<!--            </div>-->
<!--            <div class="role-info">-->
<!--              <div class="role-icon">{{ role.icon }}</div>-->
<!--              <h3>{{ role.title }}</h3>-->
<!--              <p>{{ role.description }}</p>-->
<!--            </div>-->
<!--          </div>-->
<!--        </div>-->
<!--      </div>-->

<!--      <div class="login-right">-->
<!--        <div class="login-form">-->
<!--          <h1>农产品销售系统登录</h1>-->

<!--          <form @submit.prevent="handleLogin">-->
<!--            <div class="form-group">-->
<!--              <label for="username">用户名</label>-->
<!--              <input-->
<!--                  type="text"-->
<!--                  id="username"-->
<!--                  v-model="loginForm.username"-->
<!--                  placeholder="请输入用户名"-->
<!--                  required-->
<!--              />-->
<!--            </div>-->

<!--            <div class="form-group">-->
<!--              <label for="password">密码</label>-->
<!--              <input-->
<!--                  type="password"-->
<!--                  id="password"-->
<!--                  v-model="loginForm.password"-->
<!--                  placeholder="请输入密码"-->
<!--                  required-->
<!--              />-->
<!--            </div>-->

<!--            <button type="submit" class="login-btn">登录</button>-->
<!--          </form>-->

<!--          <div class="register-link">-->
<!--            <a href="#">注册农商</a>-->
<!--          </div>-->
<!--        </div>-->
<!--      </div>-->
<!--    </div>-->
<!--  </div>-->
<!--</template>-->

<!--<style scoped>-->
<!--.login-container {-->
<!--  min-height: 100vh;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--  position: relative;-->
<!--  overflow: hidden;-->
<!--  padding: 20px;-->
<!--}-->

<!--.login-background {-->
<!--  position: absolute;-->
<!--  top: 0;-->
<!--  left: 0;-->
<!--  width: 100%;-->
<!--  height: 100%;-->
<!--  background-image: url('https://images.unsplash.com/photo-1500382017468-9049fed747ef?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=2000&q=80');-->
<!--  background-size: cover;-->
<!--  background-position: center;-->
<!--  background-repeat: no-repeat;-->
<!--  z-index: -1;-->
<!--  opacity: 0.9;-->
<!--}-->

<!--.login-content {-->
<!--  display: flex;-->
<!--  width: 900px;-->
<!--  height: 550px;-->
<!--  background: rgba(255, 255, 255, 0.92);-->
<!--  border-radius: 15px;-->
<!--  box-shadow:-->
<!--      0 10px 30px rgba(0, 0, 0, 0.15),-->
<!--      0 0 0 1px rgba(255, 255, 255, 0.8),-->
<!--      0 0 20px rgba(46, 204, 113, 0.3),-->
<!--      0 0 40px rgba(52, 152, 219, 0.2);-->
<!--  overflow: hidden;-->
<!--  backdrop-filter: blur(5px);-->
<!--  position: relative;-->
<!--}-->

<!--.login-content::before {-->
<!--  content: '';-->
<!--  position: absolute;-->
<!--  top: -2px;-->
<!--  left: -2px;-->
<!--  right: -2px;-->
<!--  bottom: -2px;-->
<!--  background: linear-gradient(45deg,-->
<!--  rgba(46, 204, 113, 0.4),-->
<!--  rgba(52, 152, 219, 0.4),-->
<!--  rgba(155, 89, 182, 0.4),-->
<!--  rgba(241, 196, 15, 0.4));-->
<!--  border-radius: 17px;-->
<!--  z-index: -1;-->
<!--  animation: glowing 3s ease-in-out infinite alternate;-->
<!--}-->

<!--@keyframes glowing {-->
<!--  0% {-->
<!--    box-shadow:-->
<!--        0 0 10px rgba(46, 204, 113, 0.4),-->
<!--        0 0 20px rgba(52, 152, 219, 0.3);-->
<!--  }-->
<!--  100% {-->
<!--    box-shadow:-->
<!--        0 0 15px rgba(46, 204, 113, 0.6),-->
<!--        0 0 30px rgba(52, 152, 219, 0.5),-->
<!--        0 0 45px rgba(155, 89, 182, 0.4);-->
<!--  }-->
<!--}-->

<!--.login-left {-->
<!--  flex: 1;-->
<!--  padding: 30px;-->
<!--  background: linear-gradient(135deg, rgba(245, 247, 250, 0.9) 0%, rgba(228, 237, 245, 0.9) 100%);-->
<!--  display: flex;-->
<!--  flex-direction: column;-->
<!--  backdrop-filter: blur(3px);-->
<!--}-->

<!--.login-left h2 {-->
<!--  text-align: center;-->
<!--  margin-bottom: 25px;-->
<!--  color: #2c3e50;-->
<!--  font-size: 22px;-->
<!--  text-shadow: 0 1px 2px rgba(255, 255, 255, 0.8);-->
<!--}-->

<!--.role-cards {-->
<!--  display: flex;-->
<!--  flex-direction: column;-->
<!--  gap: 15px;-->
<!--  flex: 1;-->
<!--  justify-content: center;-->
<!--}-->

<!--.role-card {-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  padding: 15px;-->
<!--  border: 2px solid rgba(224, 230, 237, 0.8);-->
<!--  border-radius: 10px;-->
<!--  cursor: pointer;-->
<!--  transition: all 0.3s ease;-->
<!--  background: rgba(255, 255, 255, 0.95);-->
<!--  height: 80px;-->
<!--  backdrop-filter: blur(2px);-->
<!--}-->

<!--.role-card:hover {-->
<!--  border-color: #3498db;-->
<!--  transform: translateY(-2px);-->
<!--  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);-->
<!--  background: rgba(255, 255, 255, 0.98);-->
<!--}-->

<!--.role-card.active {-->
<!--  border-color: #3498db;-->
<!--  background-color: rgba(240, 247, 255, 0.95);-->
<!--  box-shadow: 0 3px 10px rgba(52, 152, 219, 0.2);-->
<!--}-->

<!--.role-selector {-->
<!--  margin-right: 15px;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--}-->

<!--.radio-circle {-->
<!--  width: 20px;-->
<!--  height: 20px;-->
<!--  border: 2px solid #bdc3c7;-->
<!--  border-radius: 50%;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--  transition: all 0.3s ease;-->
<!--}-->

<!--.role-card.active .radio-circle {-->
<!--  border-color: #3498db;-->
<!--}-->

<!--.radio-inner {-->
<!--  width: 10px;-->
<!--  height: 10px;-->
<!--  background: #3498db;-->
<!--  border-radius: 50%;-->
<!--}-->

<!--.role-info {-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  flex: 1;-->
<!--}-->

<!--.role-icon {-->
<!--  font-size: 28px;-->
<!--  margin-right: 15px;-->
<!--  filter: drop-shadow(0 1px 2px rgba(0, 0, 0, 0.1));-->
<!--}-->

<!--.role-card h3 {-->
<!--  margin-bottom: 5px;-->
<!--  color: #2c3e50;-->
<!--  font-size: 16px;-->
<!--  width: 80px;-->
<!--  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);-->
<!--}-->

<!--.role-card p {-->
<!--  font-size: 12px;-->
<!--  color: #7f8c8d;-->
<!--  flex: 1;-->
<!--  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);-->
<!--}-->

<!--.login-right {-->
<!--  flex: 1;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--  padding: 40px;-->
<!--  backdrop-filter: blur(3px);-->
<!--}-->

<!--.login-form {-->
<!--  width: 100%;-->
<!--  max-width: 320px;-->
<!--}-->

<!--.login-form h1 {-->
<!--  text-align: center;-->
<!--  margin-bottom: 30px;-->
<!--  color: #2c3e50;-->
<!--  font-size: 24px;-->
<!--  text-shadow: 0 1px 2px rgba(255, 255, 255, 0.8);-->
<!--}-->

<!--.form-group {-->
<!--  margin-bottom: 20px;-->
<!--}-->

<!--.form-group label {-->
<!--  display: block;-->
<!--  margin-bottom: 8px;-->
<!--  font-weight: 500;-->
<!--  color: #2c3e50;-->
<!--  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);-->
<!--}-->

<!--.form-group input {-->
<!--  width: 100%;-->
<!--  padding: 12px 15px;-->
<!--  border: 1px solid rgba(221, 221, 221, 0.8);-->
<!--  border-radius: 5px;-->
<!--  font-size: 16px;-->
<!--  transition: all 0.3s;-->
<!--  box-sizing: border-box;-->
<!--  background: rgba(255, 255, 255, 0.85);-->
<!--  backdrop-filter: blur(2px);-->
<!--}-->

<!--.form-group input:focus {-->
<!--  border-color: #3498db;-->
<!--  outline: none;-->
<!--  background: rgba(255, 255, 255, 0.98);-->
<!--  box-shadow: 0 0 0 2px rgba(52, 152, 219, 0.2);-->
<!--}-->

<!--.login-btn {-->
<!--  width: 100%;-->
<!--  padding: 12px;-->
<!--  background: linear-gradient(135deg, #3498db, #2980b9);-->
<!--  color: white;-->
<!--  border: none;-->
<!--  border-radius: 5px;-->
<!--  font-size: 16px;-->
<!--  cursor: pointer;-->
<!--  transition: all 0.3s;-->
<!--  margin-bottom: 20px;-->
<!--  box-shadow: 0 2px 10px rgba(52, 152, 219, 0.3);-->
<!--  text-shadow: 0 1px 1px rgba(0, 0, 0, 0.2);-->
<!--}-->

<!--.login-btn:hover {-->
<!--  background: linear-gradient(135deg, #2980b9, #3498db);-->
<!--  transform: translateY(-1px);-->
<!--  box-shadow: 0 4px 15px rgba(52, 152, 219, 0.4);-->
<!--}-->

<!--.register-link {-->
<!--  text-align: center;-->
<!--}-->

<!--.register-link a {-->
<!--  color: #3498db;-->
<!--  text-decoration: none;-->
<!--  font-size: 16px;-->
<!--  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);-->
<!--  transition: all 0.3s;-->
<!--}-->

<!--.register-link a:hover {-->
<!--  text-decoration: underline;-->
<!--  color: #2980b9;-->
<!--}-->

<!--@media (max-width: 768px) {-->
<!--  .login-content {-->
<!--    flex-direction: column;-->
<!--    width: 95%;-->
<!--    height: auto;-->
<!--  }-->

<!--  .login-left, .login-right {-->
<!--    padding: 20px;-->
<!--  }-->

<!--  .role-card {-->
<!--    height: auto;-->
<!--    min-height: 70px;-->
<!--  }-->

<!--  .role-info {-->
<!--    flex-wrap: wrap;-->
<!--  }-->

<!--  .role-card h3 {-->
<!--    width: auto;-->
<!--    margin-right: 10px;-->
<!--  }-->
<!--}-->
<!--</style>-->

<!--<script>-->
<!--export default {-->
<!--  name: 'LoginPage',-->
<!--  data() {-->
<!--    return {-->
<!--      selectedRole: 'platform',-->
<!--      loginForm: {-->
<!--        username: '',-->
<!--        password: ''-->
<!--      },-->
<!--      roles: [-->
<!--        {-->
<!--          id: 'platform',-->
<!--          title: '平台管理员',-->
<!--          description: '系统管理与维护',-->
<!--          icon: '👨‍💼'-->
<!--        },-->
<!--        {-->
<!--          id: 'government',-->
<!--          title: '政府单位',-->
<!--          description: '政府部门/事业单位',-->
<!--          icon: '🏛️'-->
<!--        },-->
<!--        {-->
<!--          id: 'supplier',-->
<!--          title: '供应商',-->
<!--          description: '个体农户/合作社/农业企业',-->
<!--          icon: '👨‍🌾'-->
<!--        },-->
<!--        {-->
<!--          id: 'buyer',-->
<!--          title: '采购商',-->
<!--          description: '企业/商超/批发商',-->
<!--          icon: '🏢'-->
<!--        }-->
<!--      ]-->
<!--    }-->
<!--  },-->
<!--  methods: {-->
<!--    selectRole(roleId) {-->
<!--      this.selectedRole = roleId;-->
<!--    },-->
<!--    handleLogin() {-->
<!--      // 这里处理登录逻辑-->
<!--      console.log('登录信息:', {-->
<!--        role: this.selectedRole,-->
<!--        ...this.loginForm-->
<!--      });-->

<!--      // 实际应用中，这里会调用API进行登录验证-->
<!--      // this.$store.dispatch('user/login', this.loginForm)-->
<!--      //   .then(() => {-->
<!--      //     this.$router.push('/dashboard');-->
<!--      //   })-->
<!--      //   .catch(error => {-->
<!--      //     console.error('登录失败:', error);-->
<!--      //   });-->
<!--    }-->
<!--  }-->
<!--}-->
<!--</script>-->



<!--&lt;!&ndash;<template>&ndash;&gt;-->
<!--&lt;!&ndash;  <div class="login-container">&ndash;&gt;-->
<!--&lt;!&ndash;    <div class="login-background"></div>&ndash;&gt;-->

<!--&lt;!&ndash;    <div class="login-content">&ndash;&gt;-->
<!--&lt;!&ndash;      <div class="login-left">&ndash;&gt;-->
<!--&lt;!&ndash;        <h2>选择您的角色</h2>&ndash;&gt;-->
<!--&lt;!&ndash;        <div class="role-cards">&ndash;&gt;-->
<!--&lt;!&ndash;          <div&ndash;&gt;-->
<!--&lt;!&ndash;              v-for="role in roles"&ndash;&gt;-->
<!--&lt;!&ndash;              :key="role.id"&ndash;&gt;-->
<!--&lt;!&ndash;              :class="['role-card', { 'active': selectedRole === role.id }]"&ndash;&gt;-->
<!--&lt;!&ndash;              @click="selectRole(role.id)"&ndash;&gt;-->
<!--&lt;!&ndash;          >&ndash;&gt;-->
<!--&lt;!&ndash;            <div class="role-selector">&ndash;&gt;-->
<!--&lt;!&ndash;              <div class="radio-circle">&ndash;&gt;-->
<!--&lt;!&ndash;                <div class="radio-inner" v-if="selectedRole === role.id"></div>&ndash;&gt;-->
<!--&lt;!&ndash;              </div>&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->
<!--&lt;!&ndash;            <div class="role-info">&ndash;&gt;-->
<!--&lt;!&ndash;              <div class="role-icon">{{ role.icon }}</div>&ndash;&gt;-->
<!--&lt;!&ndash;              <h3>{{ role.title }}</h3>&ndash;&gt;-->
<!--&lt;!&ndash;              <p>{{ role.description }}</p>&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->
<!--&lt;!&ndash;          </div>&ndash;&gt;-->
<!--&lt;!&ndash;        </div>&ndash;&gt;-->
<!--&lt;!&ndash;      </div>&ndash;&gt;-->

<!--&lt;!&ndash;      <div class="login-right">&ndash;&gt;-->
<!--&lt;!&ndash;        <div class="login-form">&ndash;&gt;-->
<!--&lt;!&ndash;          <h1>农产品销售系统登录</h1>&ndash;&gt;-->

<!--&lt;!&ndash;          <form @submit.prevent="handleLogin">&ndash;&gt;-->
<!--&lt;!&ndash;            <div class="form-group">&ndash;&gt;-->
<!--&lt;!&ndash;              <label for="username">用户名</label>&ndash;&gt;-->
<!--&lt;!&ndash;              <input&ndash;&gt;-->
<!--&lt;!&ndash;                  type="text"&ndash;&gt;-->
<!--&lt;!&ndash;                  id="username"&ndash;&gt;-->
<!--&lt;!&ndash;                  v-model="loginForm.username"&ndash;&gt;-->
<!--&lt;!&ndash;                  placeholder="请输入用户名"&ndash;&gt;-->
<!--&lt;!&ndash;                  required&ndash;&gt;-->
<!--&lt;!&ndash;              />&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->

<!--&lt;!&ndash;            <div class="form-group">&ndash;&gt;-->
<!--&lt;!&ndash;              <label for="password">密码</label>&ndash;&gt;-->
<!--&lt;!&ndash;              <input&ndash;&gt;-->
<!--&lt;!&ndash;                  type="password"&ndash;&gt;-->
<!--&lt;!&ndash;                  id="password"&ndash;&gt;-->
<!--&lt;!&ndash;                  v-model="loginForm.password"&ndash;&gt;-->
<!--&lt;!&ndash;                  placeholder="请输入密码"&ndash;&gt;-->
<!--&lt;!&ndash;                  required&ndash;&gt;-->
<!--&lt;!&ndash;              />&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->

<!--&lt;!&ndash;            <button type="submit" class="login-btn">登录</button>&ndash;&gt;-->
<!--&lt;!&ndash;          </form>&ndash;&gt;-->

<!--&lt;!&ndash;          <div class="register-link">&ndash;&gt;-->
<!--&lt;!&ndash;            <a href="#">注册农商</a>&ndash;&gt;-->
<!--&lt;!&ndash;          </div>&ndash;&gt;-->
<!--&lt;!&ndash;        </div>&ndash;&gt;-->
<!--&lt;!&ndash;      </div>&ndash;&gt;-->
<!--&lt;!&ndash;    </div>&ndash;&gt;-->
<!--&lt;!&ndash;  </div>&ndash;&gt;-->
<!--&lt;!&ndash;</template>&ndash;&gt;-->

<!--&lt;!&ndash;<style scoped>&ndash;&gt;-->
<!--&lt;!&ndash;.login-container {&ndash;&gt;-->
<!--&lt;!&ndash;  min-height: 100vh;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  position: relative;&ndash;&gt;-->
<!--&lt;!&ndash;  overflow: hidden;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-background {&ndash;&gt;-->
<!--&lt;!&ndash;  position: absolute;&ndash;&gt;-->
<!--&lt;!&ndash;  top: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  left: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  background-image: url('https://images.unsplash.com/photo-1500382017468-9049fed747ef?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=2000&q=80');&ndash;&gt;-->
<!--&lt;!&ndash;  background-size: cover;&ndash;&gt;-->
<!--&lt;!&ndash;  background-position: center;&ndash;&gt;-->
<!--&lt;!&ndash;  background-repeat: no-repeat;&ndash;&gt;-->
<!--&lt;!&ndash;  z-index: -1;&ndash;&gt;-->
<!--&lt;!&ndash;  opacity: 0.9;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-background::after {&ndash;&gt;-->
<!--&lt;!&ndash;  content: '';&ndash;&gt;-->
<!--&lt;!&ndash;  position: absolute;&ndash;&gt;-->
<!--&lt;!&ndash;  top: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  left: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  //background: rgba(255, 255, 255, 0.75);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-content {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 900px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 550px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: white;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.15);&ndash;&gt;-->
<!--&lt;!&ndash;  overflow: hidden;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-left {&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 30px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: linear-gradient(135deg, #f5f7fa 0%, #e4edf5 100%);&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-left h2 {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 25px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 22px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-cards {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;  gap: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 2px solid #e0e6ed;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  cursor: pointer;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: all 0.3s ease;&ndash;&gt;-->
<!--&lt;!&ndash;  background: white;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 80px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  transform: translateY(-2px);&ndash;&gt;-->
<!--&lt;!&ndash;  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card.active {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #f0f7ff;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-selector {&ndash;&gt;-->
<!--&lt;!&ndash;  margin-right: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-circle {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 2px solid #bdc3c7;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: all 0.3s ease;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card.active .radio-circle {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-inner {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-info {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-icon {&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 28px;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-right: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card h3 {&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 5px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 80px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card p {&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 12px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #7f8c8d;&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-right {&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 40px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  max-width: 320px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form h1 {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 30px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 24px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group {&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group label {&ndash;&gt;-->
<!--&lt;!&ndash;  display: block;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 8px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-weight: 500;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group input {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 12px 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 1px solid #ddd;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 5px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: border-color 0.3s;&ndash;&gt;-->
<!--&lt;!&ndash;  box-sizing: border-box;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group input:focus {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  outline: none;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-btn {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 12px;&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  color: white;&ndash;&gt;-->
<!--&lt;!&ndash;  border: none;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 5px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  cursor: pointer;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: background-color 0.3s;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-btn:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #2980b9;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link a {&ndash;&gt;-->
<!--&lt;!&ndash;  color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  text-decoration: none;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link a:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  text-decoration: underline;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;@media (max-width: 768px) {&ndash;&gt;-->
<!--&lt;!&ndash;  .login-content {&ndash;&gt;-->
<!--&lt;!&ndash;    flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;    width: 95%;&ndash;&gt;-->
<!--&lt;!&ndash;    height: auto;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .login-left, .login-right {&ndash;&gt;-->
<!--&lt;!&ndash;    padding: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .role-card {&ndash;&gt;-->
<!--&lt;!&ndash;    height: auto;&ndash;&gt;-->
<!--&lt;!&ndash;    min-height: 70px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .role-info {&ndash;&gt;-->
<!--&lt;!&ndash;    flex-wrap: wrap;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .role-card h3 {&ndash;&gt;-->
<!--&lt;!&ndash;    width: auto;&ndash;&gt;-->
<!--&lt;!&ndash;    margin-right: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</style>&ndash;&gt;-->

<!--&lt;!&ndash;<script>&ndash;&gt;-->
<!--&lt;!&ndash;export default {&ndash;&gt;-->
<!--&lt;!&ndash;  name: 'LoginPage',&ndash;&gt;-->
<!--&lt;!&ndash;  data() {&ndash;&gt;-->
<!--&lt;!&ndash;    return {&ndash;&gt;-->
<!--&lt;!&ndash;      selectedRole: 'platform',&ndash;&gt;-->
<!--&lt;!&ndash;      loginForm: {&ndash;&gt;-->
<!--&lt;!&ndash;        username: '',&ndash;&gt;-->
<!--&lt;!&ndash;        password: ''&ndash;&gt;-->
<!--&lt;!&ndash;      },&ndash;&gt;-->
<!--&lt;!&ndash;      roles: [&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'platform',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '平台管理员',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '系统管理与维护',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '👨‍💼'&ndash;&gt;-->
<!--&lt;!&ndash;        },&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'government',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '政府单位',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '政府部门/事业单位',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '🏛️'&ndash;&gt;-->
<!--&lt;!&ndash;        },&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'supplier',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '供应商',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '个体农户/合作社/农业企业',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '👨‍🌾'&ndash;&gt;-->
<!--&lt;!&ndash;        },&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'buyer',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '采购商',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '企业/商超/批发商',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '🏢'&ndash;&gt;-->
<!--&lt;!&ndash;        }&ndash;&gt;-->
<!--&lt;!&ndash;      ]&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  },&ndash;&gt;-->
<!--&lt;!&ndash;  methods: {&ndash;&gt;-->
<!--&lt;!&ndash;    selectRole(roleId) {&ndash;&gt;-->
<!--&lt;!&ndash;      this.selectedRole = roleId;&ndash;&gt;-->
<!--&lt;!&ndash;    },&ndash;&gt;-->
<!--&lt;!&ndash;    handleLogin() {&ndash;&gt;-->
<!--&lt;!&ndash;      // 这里处理登录逻辑&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('登录信息:', {&ndash;&gt;-->
<!--&lt;!&ndash;        role: this.selectedRole,&ndash;&gt;-->
<!--&lt;!&ndash;        ...this.loginForm&ndash;&gt;-->
<!--&lt;!&ndash;      });&ndash;&gt;-->

<!--&lt;!&ndash;      // 实际应用中，这里会调用API进行登录验证&ndash;&gt;-->
<!--&lt;!&ndash;      // this.$store.dispatch('user/login', this.loginForm)&ndash;&gt;-->
<!--&lt;!&ndash;      //   .then(() => {&ndash;&gt;-->
<!--&lt;!&ndash;      //     this.$router.push('/dashboard');&ndash;&gt;-->
<!--&lt;!&ndash;      //   })&ndash;&gt;-->
<!--&lt;!&ndash;      //   .catch(error => {&ndash;&gt;-->
<!--&lt;!&ndash;      //     console.error('登录失败:', error);&ndash;&gt;-->
<!--&lt;!&ndash;      //   });&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</script>&ndash;&gt;-->




<!--&lt;!&ndash;<template>&ndash;&gt;-->
<!--&lt;!&ndash;  <div class="login-container">&ndash;&gt;-->
<!--&lt;!&ndash;    <div class="login-background"></div>&ndash;&gt;-->

<!--&lt;!&ndash;    <div class="login-content">&ndash;&gt;-->
<!--&lt;!&ndash;      <div class="login-left">&ndash;&gt;-->
<!--&lt;!&ndash;        <h2>选择您的角色</h2>&ndash;&gt;-->
<!--&lt;!&ndash;        <div class="role-cards">&ndash;&gt;-->
<!--&lt;!&ndash;          <div&ndash;&gt;-->
<!--&lt;!&ndash;              v-for="role in roles"&ndash;&gt;-->
<!--&lt;!&ndash;              :key="role.id"&ndash;&gt;-->
<!--&lt;!&ndash;              :class="['role-card', { 'active': selectedRole === role.id }]"&ndash;&gt;-->
<!--&lt;!&ndash;              @click="selectRole(role.id)"&ndash;&gt;-->
<!--&lt;!&ndash;          >&ndash;&gt;-->
<!--&lt;!&ndash;            <div class="role-icon">{{ role.icon }}</div>&ndash;&gt;-->
<!--&lt;!&ndash;            <h3>{{ role.title }}</h3>&ndash;&gt;-->
<!--&lt;!&ndash;            <p>{{ role.description }}</p>&ndash;&gt;-->
<!--&lt;!&ndash;          </div>&ndash;&gt;-->
<!--&lt;!&ndash;        </div>&ndash;&gt;-->
<!--&lt;!&ndash;      </div>&ndash;&gt;-->

<!--&lt;!&ndash;      <div class="login-right">&ndash;&gt;-->
<!--&lt;!&ndash;        <div class="login-form">&ndash;&gt;-->
<!--&lt;!&ndash;          <h1>农产品销售系统登录</h1>&ndash;&gt;-->

<!--&lt;!&ndash;          <form @submit.prevent="handleLogin">&ndash;&gt;-->
<!--&lt;!&ndash;            <div class="form-group">&ndash;&gt;-->
<!--&lt;!&ndash;              <label for="username">用户名</label>&ndash;&gt;-->
<!--&lt;!&ndash;              <input&ndash;&gt;-->
<!--&lt;!&ndash;                  type="text"&ndash;&gt;-->
<!--&lt;!&ndash;                  id="username"&ndash;&gt;-->
<!--&lt;!&ndash;                  v-model="loginForm.username"&ndash;&gt;-->
<!--&lt;!&ndash;                  placeholder="请输入用户名"&ndash;&gt;-->
<!--&lt;!&ndash;                  required&ndash;&gt;-->
<!--&lt;!&ndash;              />&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->

<!--&lt;!&ndash;            <div class="form-group">&ndash;&gt;-->
<!--&lt;!&ndash;              <label for="password">密码</label>&ndash;&gt;-->
<!--&lt;!&ndash;              <input&ndash;&gt;-->
<!--&lt;!&ndash;                  type="password"&ndash;&gt;-->
<!--&lt;!&ndash;                  id="password"&ndash;&gt;-->
<!--&lt;!&ndash;                  v-model="loginForm.password"&ndash;&gt;-->
<!--&lt;!&ndash;                  placeholder="请输入密码"&ndash;&gt;-->
<!--&lt;!&ndash;                  required&ndash;&gt;-->
<!--&lt;!&ndash;              />&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->

<!--&lt;!&ndash;            <div class="role-radio-group">&ndash;&gt;-->
<!--&lt;!&ndash;              <label class="radio-option">&ndash;&gt;-->
<!--&lt;!&ndash;                <input&ndash;&gt;-->
<!--&lt;!&ndash;                    type="radio"&ndash;&gt;-->
<!--&lt;!&ndash;                    name="roleType"&ndash;&gt;-->
<!--&lt;!&ndash;                    value="admin"&ndash;&gt;-->
<!--&lt;!&ndash;                    v-model="loginForm.roleType"&ndash;&gt;-->
<!--&lt;!&ndash;                />&ndash;&gt;-->
<!--&lt;!&ndash;                <span class="radio-custom"></span>&ndash;&gt;-->
<!--&lt;!&ndash;                管理员&ndash;&gt;-->
<!--&lt;!&ndash;              </label>&ndash;&gt;-->
<!--&lt;!&ndash;              <label class="radio-option">&ndash;&gt;-->
<!--&lt;!&ndash;                <input&ndash;&gt;-->
<!--&lt;!&ndash;                    type="radio"&ndash;&gt;-->
<!--&lt;!&ndash;                    name="roleType"&ndash;&gt;-->
<!--&lt;!&ndash;                    value="business"&ndash;&gt;-->
<!--&lt;!&ndash;                    v-model="loginForm.roleType"&ndash;&gt;-->
<!--&lt;!&ndash;                />&ndash;&gt;-->
<!--&lt;!&ndash;                <span class="radio-custom"></span>&ndash;&gt;-->
<!--&lt;!&ndash;                农商&ndash;&gt;-->
<!--&lt;!&ndash;              </label>&ndash;&gt;-->
<!--&lt;!&ndash;            </div>&ndash;&gt;-->

<!--&lt;!&ndash;            <button type="submit" class="login-btn">登录</button>&ndash;&gt;-->
<!--&lt;!&ndash;          </form>&ndash;&gt;-->

<!--&lt;!&ndash;          <div class="register-link">&ndash;&gt;-->
<!--&lt;!&ndash;            <a href="#">注册农商</a>&ndash;&gt;-->
<!--&lt;!&ndash;          </div>&ndash;&gt;-->
<!--&lt;!&ndash;        </div>&ndash;&gt;-->
<!--&lt;!&ndash;      </div>&ndash;&gt;-->
<!--&lt;!&ndash;    </div>&ndash;&gt;-->
<!--&lt;!&ndash;  </div>&ndash;&gt;-->
<!--&lt;!&ndash;</template>&ndash;&gt;-->

<!--&lt;!&ndash;<style scoped>&ndash;&gt;-->
<!--&lt;!&ndash;.login-container {&ndash;&gt;-->
<!--&lt;!&ndash;  min-height: 100vh;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  position: relative;&ndash;&gt;-->
<!--&lt;!&ndash;  overflow: hidden;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-background {&ndash;&gt;-->
<!--&lt;!&ndash;  position: absolute;&ndash;&gt;-->
<!--&lt;!&ndash;  top: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  left: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  background-image: url('https://images.unsplash.com/photo-1500382017468-9049fed747ef?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=2000&q=80');&ndash;&gt;-->
<!--&lt;!&ndash;  background-size: cover;&ndash;&gt;-->
<!--&lt;!&ndash;  background-position: center;&ndash;&gt;-->
<!--&lt;!&ndash;  background-repeat: no-repeat;&ndash;&gt;-->
<!--&lt;!&ndash;  z-index: -1;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-background::after {&ndash;&gt;-->
<!--&lt;!&ndash;  content: '';&ndash;&gt;-->
<!--&lt;!&ndash;  position: absolute;&ndash;&gt;-->
<!--&lt;!&ndash;  top: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  left: 0;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  background: rgba(255, 255, 255, 0.85);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-content {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 900px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 550px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: white;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);&ndash;&gt;-->
<!--&lt;!&ndash;  overflow: hidden;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-left {&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 40px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: linear-gradient(135deg, #f5f7fa 0%, #e4edf5 100%);&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-left h2 {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 30px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 24px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-cards {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;  gap: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card {&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 2px solid #e0e6ed;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  cursor: pointer;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: all 0.3s ease;&ndash;&gt;-->
<!--&lt;!&ndash;  background: white;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  transform: translateY(-3px);&ndash;&gt;-->
<!--&lt;!&ndash;  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card.active {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #f0f7ff;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-icon {&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 36px;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card h3 {&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 8px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 18px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-card p {&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 14px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #7f8c8d;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-right {&ndash;&gt;-->
<!--&lt;!&ndash;  flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 40px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  max-width: 320px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form h1 {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 30px;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 24px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group {&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group label {&ndash;&gt;-->
<!--&lt;!&ndash;  display: block;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 8px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-weight: 500;&ndash;&gt;-->
<!--&lt;!&ndash;  color: #2c3e50;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group input {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 12px 15px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 1px solid #ddd;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 5px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: border-color 0.3s;&ndash;&gt;-->
<!--&lt;!&ndash;  box-sizing: border-box;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.form-group input:focus {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  outline: none;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.role-radio-group {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  gap: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 25px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-option {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  cursor: pointer;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-option input {&ndash;&gt;-->
<!--&lt;!&ndash;  display: none;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-custom {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 18px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 18px;&ndash;&gt;-->
<!--&lt;!&ndash;  border: 2px solid #ddd;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-right: 8px;&ndash;&gt;-->
<!--&lt;!&ndash;  position: relative;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: all 0.3s;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-option input:checked + .radio-custom {&ndash;&gt;-->
<!--&lt;!&ndash;  border-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.radio-option input:checked + .radio-custom::after {&ndash;&gt;-->
<!--&lt;!&ndash;  content: '';&ndash;&gt;-->
<!--&lt;!&ndash;  width: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  background: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;  position: absolute;&ndash;&gt;-->
<!--&lt;!&ndash;  top: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;  left: 50%;&ndash;&gt;-->
<!--&lt;!&ndash;  transform: translate(-50%, -50%);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-btn {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 12px;&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  color: white;&ndash;&gt;-->
<!--&lt;!&ndash;  border: none;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 5px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  cursor: pointer;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: background-color 0.3s;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-btn:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  background-color: #2980b9;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link a {&ndash;&gt;-->
<!--&lt;!&ndash;  color: #3498db;&ndash;&gt;-->
<!--&lt;!&ndash;  text-decoration: none;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.register-link a:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  text-decoration: underline;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;@media (max-width: 768px) {&ndash;&gt;-->
<!--&lt;!&ndash;  .login-content {&ndash;&gt;-->
<!--&lt;!&ndash;    flex-direction: column;&ndash;&gt;-->
<!--&lt;!&ndash;    width: 90%;&ndash;&gt;-->
<!--&lt;!&ndash;    height: auto;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .login-left, .login-right {&ndash;&gt;-->
<!--&lt;!&ndash;    padding: 30px 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .role-cards {&ndash;&gt;-->
<!--&lt;!&ndash;    flex-direction: row;&ndash;&gt;-->
<!--&lt;!&ndash;    flex-wrap: wrap;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->

<!--&lt;!&ndash;  .role-card {&ndash;&gt;-->
<!--&lt;!&ndash;    flex: 1;&ndash;&gt;-->
<!--&lt;!&ndash;    min-width: 150px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</style>&ndash;&gt;-->

<!--&lt;!&ndash;<script>&ndash;&gt;-->
<!--&lt;!&ndash;export default {&ndash;&gt;-->
<!--&lt;!&ndash;  name: 'LoginPage',&ndash;&gt;-->
<!--&lt;!&ndash;  data() {&ndash;&gt;-->
<!--&lt;!&ndash;    return {&ndash;&gt;-->
<!--&lt;!&ndash;      selectedRole: 'buyer',&ndash;&gt;-->
<!--&lt;!&ndash;      loginForm: {&ndash;&gt;-->
<!--&lt;!&ndash;        username: '',&ndash;&gt;-->
<!--&lt;!&ndash;        password: '',&ndash;&gt;-->
<!--&lt;!&ndash;        roleType: 'admin'&ndash;&gt;-->
<!--&lt;!&ndash;      },&ndash;&gt;-->
<!--&lt;!&ndash;      roles: [&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'buyer',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '采购商',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '企业/商超/批发商/政府单位',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '🏢'&ndash;&gt;-->
<!--&lt;!&ndash;        },&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'supplier',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '供应商',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '个体农户/合作社/农业企业',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '👨‍🌾'&ndash;&gt;-->
<!--&lt;!&ndash;        },&ndash;&gt;-->
<!--&lt;!&ndash;        {&ndash;&gt;-->
<!--&lt;!&ndash;          id: 'government',&ndash;&gt;-->
<!--&lt;!&ndash;          title: '政府单位',&ndash;&gt;-->
<!--&lt;!&ndash;          description: '政府部门/事业单位',&ndash;&gt;-->
<!--&lt;!&ndash;          icon: '🏛️'&ndash;&gt;-->
<!--&lt;!&ndash;        }&ndash;&gt;-->
<!--&lt;!&ndash;      ]&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  },&ndash;&gt;-->
<!--&lt;!&ndash;  methods: {&ndash;&gt;-->
<!--&lt;!&ndash;    selectRole(roleId) {&ndash;&gt;-->
<!--&lt;!&ndash;      this.selectedRole = roleId;&ndash;&gt;-->
<!--&lt;!&ndash;    },&ndash;&gt;-->
<!--&lt;!&ndash;    handleLogin() {&ndash;&gt;-->
<!--&lt;!&ndash;      // 这里处理登录逻辑&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('登录信息:', {&ndash;&gt;-->
<!--&lt;!&ndash;        role: this.selectedRole,&ndash;&gt;-->
<!--&lt;!&ndash;        ...this.loginForm&ndash;&gt;-->
<!--&lt;!&ndash;      });&ndash;&gt;-->

<!--&lt;!&ndash;      // 实际应用中，这里会调用API进行登录验证&ndash;&gt;-->
<!--&lt;!&ndash;      // this.$store.dispatch('user/login', this.loginForm)&ndash;&gt;-->
<!--&lt;!&ndash;      //   .then(() => {&ndash;&gt;-->
<!--&lt;!&ndash;      //     this.$router.push('/dashboard');&ndash;&gt;-->
<!--&lt;!&ndash;      //   })&ndash;&gt;-->
<!--&lt;!&ndash;      //   .catch(error => {&ndash;&gt;-->
<!--&lt;!&ndash;      //     console.error('登录失败:', error);&ndash;&gt;-->
<!--&lt;!&ndash;      //   });&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</script>&ndash;&gt;-->






<!--&lt;!&ndash;<template>&ndash;&gt;-->
<!--&lt;!&ndash;  <div class="login-container">&ndash;&gt;-->
<!--&lt;!&ndash;    <div class="login-form-wrapper">&ndash;&gt;-->
<!--&lt;!&ndash;      <div class="login-title">&ndash;&gt;-->
<!--&lt;!&ndash;        <h2>图书信息管理系统</h2>&ndash;&gt;-->
<!--&lt;!&ndash;      </div>&ndash;&gt;-->

<!--&lt;!&ndash;      <el-form&ndash;&gt;-->
<!--&lt;!&ndash;          :model="loginForm"&ndash;&gt;-->
<!--&lt;!&ndash;          :rules="rules"&ndash;&gt;-->
<!--&lt;!&ndash;          ref="loginFormRef"&ndash;&gt;-->
<!--&lt;!&ndash;          class="login-form"&ndash;&gt;-->
<!--&lt;!&ndash;      >&ndash;&gt;-->
<!--&lt;!&ndash;        <el-form-item prop="username">&ndash;&gt;-->
<!--&lt;!&ndash;          <el-input&ndash;&gt;-->
<!--&lt;!&ndash;              v-model="loginForm.userName"&ndash;&gt;-->
<!--&lt;!&ndash;              placeholder="请输入账号"&ndash;&gt;-->
<!--&lt;!&ndash;              @keyup.enter="handleLogin"&ndash;&gt;-->
<!--&lt;!&ndash;          ></el-input>&ndash;&gt;-->
<!--&lt;!&ndash;        </el-form-item>&ndash;&gt;-->

<!--&lt;!&ndash;        <el-form-item prop="password">&ndash;&gt;-->
<!--&lt;!&ndash;          <el-input&ndash;&gt;-->
<!--&lt;!&ndash;              v-model="loginForm.userPassword"&ndash;&gt;-->
<!--&lt;!&ndash;              placeholder="请输入密码"&ndash;&gt;-->
<!--&lt;!&ndash;              show-password&ndash;&gt;-->
<!--&lt;!&ndash;              @keyup.enter="handleLogin"&ndash;&gt;-->
<!--&lt;!&ndash;          ></el-input>&ndash;&gt;-->
<!--&lt;!&ndash;        </el-form-item>&ndash;&gt;-->

<!--&lt;!&ndash;        <el-form-item>&ndash;&gt;-->
<!--&lt;!&ndash;          <el-button&ndash;&gt;-->
<!--&lt;!&ndash;              type="primary"&ndash;&gt;-->
<!--&lt;!&ndash;              class="login-button"&ndash;&gt;-->
<!--&lt;!&ndash;              @click="handleLogin"&ndash;&gt;-->
<!--&lt;!&ndash;              :loading="loading"&ndash;&gt;-->
<!--&lt;!&ndash;          >&ndash;&gt;-->
<!--&lt;!&ndash;            登录&ndash;&gt;-->
<!--&lt;!&ndash;          </el-button>&ndash;&gt;-->
<!--&lt;!&ndash;        </el-form-item>&ndash;&gt;-->
<!--&lt;!&ndash;      </el-form>&ndash;&gt;-->
<!--&lt;!&ndash;    </div>&ndash;&gt;-->
<!--&lt;!&ndash;  </div>&ndash;&gt;-->
<!--&lt;!&ndash;</template>&ndash;&gt;-->

<!--&lt;!&ndash;<script setup>&ndash;&gt;-->
<!--&lt;!&ndash;import { ref, reactive } from 'vue'&ndash;&gt;-->
<!--&lt;!&ndash;import { ElMessage } from 'element-plus'&ndash;&gt;-->
<!--&lt;!&ndash;import axios from 'axios'&ndash;&gt;-->
<!--&lt;!&ndash;import router from '@/router'&ndash;&gt;-->

<!--&lt;!&ndash;// 表单引用&ndash;&gt;-->
<!--&lt;!&ndash;const loginFormRef = ref(null)&ndash;&gt;-->
<!--&lt;!&ndash;// 加载状态&ndash;&gt;-->
<!--&lt;!&ndash;const loading = ref(false)&ndash;&gt;-->

<!--&lt;!&ndash;// 登录表单数据&ndash;&gt;-->
<!--&lt;!&ndash;const loginForm = reactive({&ndash;&gt;-->
<!--&lt;!&ndash;  userName: '',&ndash;&gt;-->
<!--&lt;!&ndash;  userPassword: ''&ndash;&gt;-->
<!--&lt;!&ndash;})&ndash;&gt;-->

<!--&lt;!&ndash;// 表单验证规则&ndash;&gt;-->
<!--&lt;!&ndash;const rules = {&ndash;&gt;-->
<!--&lt;!&ndash;  userName: [&ndash;&gt;-->
<!--&lt;!&ndash;    { required: true, message: '请输入账号', trigger: 'blur' }&ndash;&gt;-->
<!--&lt;!&ndash;  ],&ndash;&gt;-->
<!--&lt;!&ndash;  userPassword: [&ndash;&gt;-->
<!--&lt;!&ndash;    { required: true, message: '请输入密码', trigger: 'blur' }&ndash;&gt;-->
<!--&lt;!&ndash;  ]&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;// 处理登录&ndash;&gt;-->
<!--&lt;!&ndash;const handleLogin = async () => {&ndash;&gt;-->
<!--&lt;!&ndash;  try {&ndash;&gt;-->
<!--&lt;!&ndash;    // 表单验证&ndash;&gt;-->
<!--&lt;!&ndash;    await loginFormRef.value.validate()&ndash;&gt;-->

<!--&lt;!&ndash;    loading.value = true&ndash;&gt;-->

<!--&lt;!&ndash;    console.log('发送登录请求:', {&ndash;&gt;-->
<!--&lt;!&ndash;      userName: loginForm.userName,&ndash;&gt;-->
<!--&lt;!&ndash;      userPassword: loginForm.userPassword&ndash;&gt;-->
<!--&lt;!&ndash;    })&ndash;&gt;-->

<!--&lt;!&ndash;    // 使用axios发送登录请求到后端接口&ndash;&gt;-->
<!--&lt;!&ndash;    const response = await axios.post('/api/login', {&ndash;&gt;-->
<!--&lt;!&ndash;      userName: loginForm.userName,&ndash;&gt;-->
<!--&lt;!&ndash;      userPassword: loginForm.userPassword&ndash;&gt;-->
<!--&lt;!&ndash;    })&ndash;&gt;-->

<!--&lt;!&ndash;    console.log('完整响应:', response)&ndash;&gt;-->
<!--&lt;!&ndash;    console.log('响应数据:', response.data)&ndash;&gt;-->

<!--&lt;!&ndash;    if (response.data && response.data.code === 200) {&ndash;&gt;-->
<!--&lt;!&ndash;      ElMessage.success('登录成功')&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('登录成功，用户数据:', response.data.data)&ndash;&gt;-->

<!--&lt;!&ndash;      // 保存用户信息到 localStorage&ndash;&gt;-->
<!--&lt;!&ndash;      const userData = response.data.data&ndash;&gt;-->
<!--&lt;!&ndash;      if (userData) {&ndash;&gt;-->
<!--&lt;!&ndash;        const userInfo = {&ndash;&gt;-->
<!--&lt;!&ndash;          username: userData.userName || loginForm.userName,&ndash;&gt;-->
<!--&lt;!&ndash;          userId: userData.userId,&ndash;&gt;-->
<!--&lt;!&ndash;          userRole: userData.userRole,&ndash;&gt;-->
<!--&lt;!&ndash;          userName: userData.userName,&ndash;&gt;-->
<!--&lt;!&ndash;          userEmail: userData.userEmail,&ndash;&gt;-->
<!--&lt;!&ndash;          userStatus: userData.userStatus&ndash;&gt;-->
<!--&lt;!&ndash;        }&ndash;&gt;-->

<!--&lt;!&ndash;        // 保存到 localStorage&ndash;&gt;-->
<!--&lt;!&ndash;        localStorage.setItem('currentUser', JSON.stringify(userInfo))&ndash;&gt;-->
<!--&lt;!&ndash;        console.log('用户信息已保存到 localStorage:', userInfo)&ndash;&gt;-->

<!--&lt;!&ndash;        // 同时保存token（如果有的话）&ndash;&gt;-->
<!--&lt;!&ndash;        if (userData.token) {&ndash;&gt;-->
<!--&lt;!&ndash;          localStorage.setItem('token', userData.token)&ndash;&gt;-->
<!--&lt;!&ndash;        }&ndash;&gt;-->
<!--&lt;!&ndash;      } else {&ndash;&gt;-->
<!--&lt;!&ndash;        // 如果后端没有返回用户数据，至少保存用户名&ndash;&gt;-->
<!--&lt;!&ndash;        localStorage.setItem('currentUser', JSON.stringify({&ndash;&gt;-->
<!--&lt;!&ndash;          username: loginForm.userName,&ndash;&gt;-->
<!--&lt;!&ndash;          userName: loginForm.userName&ndash;&gt;-->
<!--&lt;!&ndash;        }))&ndash;&gt;-->
<!--&lt;!&ndash;        console.log('使用默认用户信息保存')&ndash;&gt;-->
<!--&lt;!&ndash;      }&ndash;&gt;-->

<!--&lt;!&ndash;      // 跳转到首页&ndash;&gt;-->
<!--&lt;!&ndash;      setTimeout(() => {&ndash;&gt;-->
<!--&lt;!&ndash;        router.push('/home')&ndash;&gt;-->
<!--&lt;!&ndash;      }, 500)&ndash;&gt;-->
<!--&lt;!&ndash;    } else {&ndash;&gt;-->
<!--&lt;!&ndash;      const errorMsg = response.data?.msg || '登录失败，请检查账号密码'&ndash;&gt;-->
<!--&lt;!&ndash;      ElMessage.error(errorMsg)&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('登录失败原因:', errorMsg)&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  } catch (error) {&ndash;&gt;-->
<!--&lt;!&ndash;    console.error('登录请求失败:', error)&ndash;&gt;-->

<!--&lt;!&ndash;    // 更详细的错误信息&ndash;&gt;-->
<!--&lt;!&ndash;    if (error.response) {&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('错误响应数据:', error.response.data)&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('错误状态码:', error.response.status)&ndash;&gt;-->
<!--&lt;!&ndash;      ElMessage.error(error.response.data?.msg || `请求错误: ${error.response.status}`)&ndash;&gt;-->
<!--&lt;!&ndash;    } else if (error.request) {&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('未收到响应:', error.request)&ndash;&gt;-->
<!--&lt;!&ndash;      ElMessage.error('网络错误，请检查后端服务是否启动')&ndash;&gt;-->
<!--&lt;!&ndash;    } else {&ndash;&gt;-->
<!--&lt;!&ndash;      console.log('错误信息:', error.message)&ndash;&gt;-->
<!--&lt;!&ndash;      ElMessage.error('请求配置错误')&ndash;&gt;-->
<!--&lt;!&ndash;    }&ndash;&gt;-->
<!--&lt;!&ndash;  } finally {&ndash;&gt;-->
<!--&lt;!&ndash;    loading.value = false&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</script>&ndash;&gt;-->

<!--&lt;!&ndash;<style scoped>&ndash;&gt;-->
<!--&lt;!&ndash;.login-container {&ndash;&gt;-->
<!--&lt;!&ndash;  display: flex;&ndash;&gt;-->
<!--&lt;!&ndash;  justify-content: center;&ndash;&gt;-->
<!--&lt;!&ndash;  align-items: center;&ndash;&gt;-->
<!--&lt;!&ndash;  min-height: 100vh;&ndash;&gt;-->
<!--&lt;!&ndash;  background: #f5f7fa;&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-family: Arial, sans-serif;&ndash;&gt;-->
<!--&lt;!&ndash;  position: relative;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form-wrapper {&ndash;&gt;-->
<!--&lt;!&ndash;  background: white;&ndash;&gt;-->
<!--&lt;!&ndash;  border-radius: 12px;&ndash;&gt;-->
<!--&lt;!&ndash;  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);&ndash;&gt;-->
<!--&lt;!&ndash;  padding: 40px;&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  max-width: 450px;&ndash;&gt;-->
<!--&lt;!&ndash;  transition: transform 0.3s ease;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form-wrapper:hover {&ndash;&gt;-->
<!--&lt;!&ndash;  transform: translateY(-5px);&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-title {&ndash;&gt;-->
<!--&lt;!&ndash;  text-align: center;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 30px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-title h2 {&ndash;&gt;-->
<!--&lt;!&ndash;  color: #303133;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-bottom: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 24px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-title p {&ndash;&gt;-->
<!--&lt;!&ndash;  color: #909399;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 14px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-form {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;.login-button {&ndash;&gt;-->
<!--&lt;!&ndash;  width: 100%;&ndash;&gt;-->
<!--&lt;!&ndash;  height: 40px;&ndash;&gt;-->
<!--&lt;!&ndash;  font-size: 16px;&ndash;&gt;-->
<!--&lt;!&ndash;  margin-top: 10px;&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->

<!--&lt;!&ndash;@media (max-width: 768px) {&ndash;&gt;-->
<!--&lt;!&ndash;  .login-form-wrapper {&ndash;&gt;-->
<!--&lt;!&ndash;    padding: 30px 20px;&ndash;&gt;-->
<!--&lt;!&ndash;  }&ndash;&gt;-->
<!--&lt;!&ndash;}&ndash;&gt;-->
<!--&lt;!&ndash;</style>&ndash;&gt;-->