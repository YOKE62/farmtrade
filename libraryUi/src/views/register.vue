<template>
  <div class="register-container">
    <div class="register-background"></div>

    <div class="register-content">
      <div class="register-left">
        <h2>选择注册类型</h2>
        <div class="type-cards">
          <div
              v-for="type in registerTypes"
              :key="type.id"
              :class="['type-card', { 'active': selectedType === type.id }]"
              @click="selectType(type.id)"
          >
            <div class="type-selector">
              <div class="radio-circle">
                <div class="radio-inner" v-if="selectedType === type.id"></div>
              </div>
            </div>
            <div class="type-info">
              <div class="type-icon">{{ type.icon }}</div>
              <h3>{{ type.title }}</h3>
              <p>{{ type.description }}</p>
            </div>
          </div>
        </div>
      </div>

      <div class="register-right">
        <div class="register-form">
          <h1>农商注册</h1>

          <form @submit.prevent="handleRegister">
            <div class="form-row">
              <div class="form-group">
                <label for="name">姓名</label>
                <input
                    type="text"
                    id="name"
                    v-model="registerForm.name"
                    placeholder="请输入真实姓名"
                    required
                />
              </div>
              <div class="form-group">
                <label for="phone">手机号</label>
                <input
                    type="tel"
                    id="phone"
                    v-model="registerForm.phone"
                    placeholder="请输入手机号"
                    required
                />
              </div>
            </div>

            <div class="form-group">
              <label for="farmName">农场/合作社名称</label>
              <input
                  type="text"
                  id="farmName"
                  v-model="registerForm.farmName"
                  placeholder="请输入农场或合作社名称"
                  required
              />
            </div>

            <div class="form-group">
              <label for="farmType">农场类型</label>
              <select
                  id="farmType"
                  v-model="registerForm.farmType"
                  required
              >
                <option value="">请选择农场类型</option>
                <option value="vegetable">蔬菜种植</option>
                <option value="fruit">水果种植</option>
                <option value="grain">粮食种植</option>
                <option value="livestock">畜牧养殖</option>
                <option value="poultry">家禽养殖</option>
                <option value="aquaculture">水产养殖</option>
                <option value="tea">茶叶种植</option>
                <option value="flower">花卉种植</option>
                <option value="mixed">混合种养</option>
                <option value="other">其他类型</option>
              </select>
            </div>

            <div class="form-group">
              <label for="idCard">身份证号</label>
              <input
                  type="text"
                  id="idCard"
                  v-model="registerForm.idCard"
                  placeholder="请输入身份证号码"
                  required
              />
            </div>

            <div class="form-row">
              <div class="form-group">
                <label for="password">密码</label>
                <input
                    type="password"
                    id="password"
                    v-model="registerForm.password"
                    placeholder="请输入密码"
                    required
                />
              </div>
              <div class="form-group">
                <label for="confirmPassword">确认密码</label>
                <input
                    type="password"
                    id="confirmPassword"
                    v-model="registerForm.confirmPassword"
                    placeholder="请再次输入密码"
                    required
                />
              </div>
            </div>

            <div class="form-group">
              <label for="province">所在地区</label>
              <div class="address-row">
                <select v-model="registerForm.province" required>
                  <option value="">请选择省份</option>
                  <option v-for="province in provinces" :key="province" :value="province">{{ province }}</option>
                </select>
                <select v-model="registerForm.city" required :disabled="!registerForm.province">
                  <option value="">请选择城市</option>
                  <option v-for="city in cities" :key="city" :value="city">{{ city }}</option>
                </select>
                <select v-model="registerForm.district" required :disabled="!registerForm.city">
                  <option value="">请选择区县</option>
                  <option v-for="district in districts" :key="district" :value="district">{{ district }}</option>
                </select>
              </div>
            </div>

            <div class="form-group">
              <label for="address">详细地址</label>
              <input
                  type="text"
                  id="address"
                  v-model="registerForm.address"
                  placeholder="请输入详细地址（街道、门牌号等）"
                  required
              />
            </div>

            <div class="form-group">
              <label for="scale">种植/养殖规模</label>
              <select
                  id="scale"
                  v-model="registerForm.scale"
                  required
              >
                <option value="">请选择规模</option>
                <option value="small">小型（5亩以下）</option>
                <option value="medium">中型（5-50亩）</option>
                <option value="large">大型（50-200亩）</option>
                <option value="enterprise">企业级（200亩以上）</option>
              </select>
            </div>

            <div class="form-group">
              <label for="products">主要农产品</label>
              <select
                  id="products"
                  v-model="registerForm.products"
                  multiple
                  required
              >
                <option value="rice">水稻</option>
                <option value="wheat">小麦</option>
                <option value="corn">玉米</option>
                <option value="vegetables">蔬菜</option>
                <option value="fruits">水果</option>
                <option value="tea">茶叶</option>
                <option value="pork">猪肉</option>
                <option value="beef">牛肉</option>
                <option value="chicken">鸡肉</option>
                <option value="eggs">鸡蛋</option>
                <option value="fish">鱼类</option>
                <option value="shrimp">虾类</option>
              </select>
              <div class="select-hint">可多选（按住Ctrl键选择多个）</div>
            </div>

            <div class="agreement">
              <label class="agreement-checkbox">
                <input type="checkbox" v-model="registerForm.agreed" required />
                <span class="checkmark"></span>
                我已阅读并同意
                <a href="#" class="agreement-link">《用户服务协议》</a>
                和
                <a href="#" class="agreement-link">《隐私政策》</a>
              </label>
            </div>

            <button type="submit" class="register-btn">注册</button>
          </form>

          <div class="login-link">
            <p>已有账号？<a href="#" @click="goToLogin">立即登录</a></p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
  padding: 20px;
}

.register-background {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-image: url('https://images.unsplash.com/photo-1500382017468-9049fed747ef?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=2000&q=80');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  z-index: -1;
  opacity: 0.9;
}

.register-content {
  display: flex;
  width: 900px;
  height: 550px;
  background: rgba(255, 255, 255, 0.92);
  border-radius: 15px;
  box-shadow:
      0 10px 30px rgba(0, 0, 0, 0.15),
      0 0 0 1px rgba(255, 255, 255, 0.8),
      0 0 20px rgba(46, 204, 113, 0.3),
      0 0 40px rgba(52, 152, 219, 0.2);
  overflow: hidden;
  backdrop-filter: blur(5px);
  position: relative;
}

.register-content::before {
  content: '';
  position: absolute;
  top: -2px;
  left: -2px;
  right: -2px;
  bottom: -2px;
  background: linear-gradient(45deg,
  rgba(46, 204, 113, 0.4),
  rgba(52, 152, 219, 0.4),
  rgba(155, 89, 182, 0.4),
  rgba(241, 196, 15, 0.4));
  border-radius: 17px;
  z-index: -1;
  animation: glowing 3s ease-in-out infinite alternate;
}

@keyframes glowing {
  0% {
    box-shadow:
        0 0 10px rgba(46, 204, 113, 0.4),
        0 0 20px rgba(52, 152, 219, 0.3);
  }
  100% {
    box-shadow:
        0 0 15px rgba(46, 204, 113, 0.6),
        0 0 30px rgba(52, 152, 219, 0.5),
        0 0 45px rgba(155, 89, 182, 0.4);
  }
}

.register-left {
  flex: 1;
  padding: 30px;
  background: linear-gradient(135deg, rgba(245, 247, 250, 0.9) 0%, rgba(228, 237, 245, 0.9) 100%);
  display: flex;
  flex-direction: column;
  backdrop-filter: blur(3px);
}

.register-left h2 {
  text-align: center;
  margin-bottom: 25px;
  color: #2c3e50;
  font-size: 22px;
  text-shadow: 0 1px 2px rgba(255, 255, 255, 0.8);
}

.type-cards {
  display: flex;
  flex-direction: column;
  gap: 15px;
  flex: 1;
  justify-content: center;
}

.type-card {
  display: flex;
  align-items: center;
  padding: 15px;
  border: 2px solid rgba(224, 230, 237, 0.8);
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.3s ease;
  background: rgba(255, 255, 255, 0.95);
  height: 80px;
  backdrop-filter: blur(2px);
}

.type-card:hover {
  border-color: #27ae60;
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  background: rgba(255, 255, 255, 0.98);
}

.type-card.active {
  border-color: #27ae60;
  background-color: rgba(239, 252, 242, 0.95);
  box-shadow: 0 3px 10px rgba(39, 174, 96, 0.2);
}

.type-selector {
  margin-right: 15px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.radio-circle {
  width: 20px;
  height: 20px;
  border: 2px solid #bdc3c7;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
}

.type-card.active .radio-circle {
  border-color: #27ae60;
}

.radio-inner {
  width: 10px;
  height: 10px;
  background: #27ae60;
  border-radius: 50%;
}

.type-info {
  display: flex;
  align-items: center;
  flex: 1;
}

.type-icon {
  font-size: 28px;
  margin-right: 15px;
  filter: drop-shadow(0 1px 2px rgba(0, 0, 0, 0.1));
}

.type-card h3 {
  margin-bottom: 5px;
  color: #2c3e50;
  font-size: 16px;
  width: 80px;
  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);
}

.type-card p {
  font-size: 12px;
  color: #7f8c8d;
  flex: 1;
  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);
}

.register-right {
  flex: 1.2;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 30px;
  backdrop-filter: blur(3px);
  overflow-y: auto;
}

.register-form {
  width: 100%;
  max-width: 380px;
}

.register-form h1 {
  text-align: center;
  margin-bottom: 25px;
  color: #2c3e50;
  font-size: 24px;
  text-shadow: 0 1px 2px rgba(255, 255, 255, 0.8);
}

.form-row {
  display: flex;
  gap: 15px;
  margin-bottom: 5px;
}

.form-row .form-group {
  flex: 1;
}

.form-group {
  margin-bottom: 18px;
}

.form-group label {
  display: block;
  margin-bottom: 10px;
  font-weight: 500;
  color: #2c3e50;
  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.8);
  font-size: 14px;
}

.form-group input,
.form-group select {
  width: 100%;
  padding: 14px 16px;
  border: 1px solid rgba(221, 221, 221, 0.8);
  border-radius: 8px;
  font-size: 14px;
  transition: all 0.3s;
  box-sizing: border-box;
  background: rgba(255, 255, 255, 0.85);
  backdrop-filter: blur(2px);
}

.form-group input:focus,
.form-group select:focus {
  border-color: #27ae60;
  outline: none;
  background: rgba(255, 255, 255, 0.98);
  box-shadow: 0 0 0 3px rgba(39, 174, 96, 0.15);
}

.form-group select {
  appearance: none;
  background-image: url("data:image/svg+xml;charset=UTF-8,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='none' stroke='%237f8c8d' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3e%3cpolyline points='6 9 12 15 18 9'%3e%3c/polyline%3e%3c/svg%3e");
  background-repeat: no-repeat;
  background-position: right 16px center;
  background-size: 16px;
  padding-right: 45px;
}

.form-group select[multiple] {
  background-image: none;
  padding-right: 16px;
  height: 120px;
  min-height: 120px;
}

.address-row {
  display: flex;
  gap: 10px;
}

.address-row select {
  flex: 1;
}

.select-hint {
  font-size: 12px;
  color: #7f8c8d;
  margin-top: 6px;
  font-style: italic;
}

.agreement {
  margin: 20px 0;
  padding: 18px;
  background: rgba(245, 247, 250, 0.8);
  border-radius: 8px;
  border: 1px solid rgba(224, 230, 237, 0.6);
}

.agreement-checkbox {
  display: flex;
  align-items: flex-start;
  cursor: pointer;
  font-size: 14px;
  color: #5d6d7e;
  line-height: 1.4;
}

.agreement-checkbox input {
  display: none;
}

.checkmark {
  width: 18px;
  height: 18px;
  border: 2px solid #bdc3c7;
  border-radius: 3px;
  margin-right: 10px;
  margin-top: 2px;
  position: relative;
  transition: all 0.3s;
  flex-shrink: 0;
}

.agreement-checkbox input:checked + .checkmark {
  background: #27ae60;
  border-color: #27ae60;
}

.agreement-checkbox input:checked + .checkmark::after {
  content: '✓';
  position: absolute;
  color: white;
  font-size: 12px;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.agreement-link {
  color: #27ae60;
  text-decoration: none;
}

.agreement-link:hover {
  text-decoration: underline;
}

.register-btn {
  width: 100%;
  padding: 14px;
  background: linear-gradient(135deg, #27ae60, #219a52);
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
  margin-bottom: 20px;
  box-shadow: 0 2px 10px rgba(39, 174, 96, 0.3);
  text-shadow: 0 1px 1px rgba(0, 0, 0, 0.2);
  font-weight: 600;
}

.register-btn:hover {
  background: linear-gradient(135deg, #219a52, #27ae60);
  transform: translateY(-1px);
  box-shadow: 0 4px 15px rgba(39, 174, 96, 0.4);
}

.register-btn:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

.login-link {
  text-align: center;
}

.login-link p {
  color: #7f8c8d;
  font-size: 14px;
}

.login-link a {
  color: #27ae60;
  text-decoration: none;
  font-weight: 500;
}

.login-link a:hover {
  text-decoration: underline;
}

@media (max-width: 768px) {
  .register-content {
    flex-direction: column;
    width: 95%;
    height: auto;
    max-height: 90vh;
  }

  .register-left, .register-right {
    padding: 20px;
  }

  .type-card {
    height: auto;
    min-height: 70px;
  }

  .type-info {
    flex-wrap: wrap;
  }

  .type-card h3 {
    width: auto;
    margin-right: 10px;
  }

  .form-row {
    flex-direction: column;
    gap: 0;
  }

  .address-row {
    flex-direction: column;
    gap: 10px;
  }

  .register-right {
    overflow-y: visible;
  }
}
</style>

<script>
export default {
  name: 'RegisterPage',
  data() {
    return {
      selectedType: 'individual',
      registerForm: {
        name: '',
        phone: '',
        farmName: '',
        farmType: '',
        idCard: '',
        password: '',
        confirmPassword: '',
        province: '',
        city: '',
        district: '',
        address: '',
        scale: '',
        products: [],
        agreed: false
      },
      provinces: ['北京市', '天津市', '河北省', '山西省', '内蒙古自治区', '辽宁省', '吉林省', '黑龙江省', '上海市', '江苏省', '浙江省', '安徽省', '福建省', '江西省', '山东省', '河南省', '湖北省', '湖南省', '广东省', '广西壮族自治区', '海南省', '重庆市', '四川省', '贵州省', '云南省', '西藏自治区', '陕西省', '甘肃省', '青海省', '宁夏回族自治区', '新疆维吾尔自治区'],
      cities: ['北京市', '天津市', '石家庄市', '太原市', '呼和浩特市', '沈阳市', '长春市', '哈尔滨市', '上海市', '南京市', '杭州市', '合肥市', '福州市', '南昌市', '济南市', '郑州市', '武汉市', '长沙市', '广州市', '南宁市', '海口市', '重庆市', '成都市', '贵阳市', '昆明市', '拉萨市', '西安市', '兰州市', '西宁市', '银川市', '乌鲁木齐市'],
      districts: ['东城区', '西城区', '朝阳区', '丰台区', '石景山区', '海淀区', '门头沟区', '房山区', '通州区', '顺义区', '昌平区', '大兴区', '怀柔区', '平谷区', '密云区', '延庆区'],
      registerTypes: [
        {
          id: 'individual',
          title: '个体农户',
          description: '个人农户注册',
          icon: '👨‍🌾'
        },
        {
          id: 'cooperative',
          title: '合作社',
          description: '农业合作社注册',
          icon: '🤝'
        },
        {
          id: 'enterprise',
          title: '农业企业',
          description: '农业企业注册',
          icon: '🏢'
        }
      ]
    }
  },
  methods: {
    selectType(typeId) {
      this.selectedType = typeId;
    },
    handleRegister() {
      // 这里处理注册逻辑
      console.log('注册信息:', {
        type: this.selectedType,
        ...this.registerForm
      });

      // 实际应用中，这里会调用API进行注册
      // this.$store.dispatch('user/register', this.registerForm)
      //   .then(() => {
      //     this.$router.push('/login');
      //   })
      //   .catch(error => {
      //     console.error('注册失败:', error);
      //   });
    },
    goToLogin() {
      // 跳转到登录页面
      // this.$router.push('/login');
      console.log('跳转到登录页面');
    }
  }
}
</script>