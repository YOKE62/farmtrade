<template>
  <footer class="footer">
    <div class="container">
      <!-- 页脚顶部 -->
      <div class="footer-top">
        <div class="footer-column">
          <h3 class="column-title">关于我们</h3>
          <ul class="column-links">
            <li><a href="javascript:;">平台介绍</a></li>
            <li><a href="javascript:;">团队成员</a></li>
            <li><a href="javascript:;">合作伙伴</a></li>
            <li><a href="javascript:;">招贤纳士</a></li>
          </ul>
        </div>
        <div class="footer-column">
          <h3 class="column-title">帮助中心</h3>
          <ul class="column-links">
            <li><a href="javascript:;">采购商指南</a></li>
            <li><a href="javascript:;">供应商指南</a></li>
            <li><a href="javascript:;">常见问题</a></li>
            <li><a href="javascript:;">联系客服</a></li>
          </ul>
        </div>
        <div class="footer-column">
          <h3 class="column-title">法律条款</h3>
          <ul class="column-links">
            <li><a href="javascript:;">用户协议</a></li>
            <li><a href="javascript:;">隐私政策</a></li>
            <li><a href="javascript:;">交易规则</a></li>
            <li><a href="javascript:;">知识产权声明</a></li>
          </ul>
        </div>
        <div class="footer-column contact-column">
          <h3 class="column-title">联系我们</h3>
          <ul class="contact-links">
            <li class="contact-item">
              <el-icon class="contact-icon"><Phone /></el-icon>
              <span class="contact-text">400-888-9999</span>
            </li>
            <li class="contact-item">
              <el-icon class="contact-icon"><Message /></el-icon>
              <span class="contact-text">service@ganxiangzhixuan.com</span>
            </li>
            <li class="contact-item">
              <el-icon class="contact-icon"><Location /></el-icon>
              <span class="contact-text">江西省南昌市红谷滩新区农业大厦15楼</span>
            </li>
          </ul>
          <div class="wechat-qrcode">
            <!-- 使用第一个图片链接作为微信公众号二维码 -->
            <img src="https://p26-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/c4b53e67c8be4e8eab289b6caf65b91e.png~tplv-a9rns2rl98-24:720:720.png?rcl=202511211147439A4FB2D197ED2A48CF40&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1764301663&x-signature=1mymMjL77ccVyvrERBgej9IHdsc%3D"
                 alt="微信公众号"
                 class="qrcode-image" />
            <p class="qrcode-text">微信公众号</p>
          </div>
        </div>
      </div>

      <!-- 页脚底部 -->
      <div class="footer-bottom">
        <div class="copyright">
          © 2025 赣乡直选 版权所有 | 赣ICP备12345678号-1
        </div>
        <div class="certification">
          <!-- 使用第二个图片链接作为认证图片 -->
          <img src="/images/carousel/2.png"
               alt="ICP备案"
               class="cert-icon" />
          <img src="/images/carousel/2.png"
               alt="安全认证"
               class="cert-icon" />
          <img src="/images/carousel/2.png"
               alt="支付认证"
               class="cert-icon" />
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup lang="ts">
import { Phone, Message, Location } from '@element-plus/icons-vue'
</script>

<style scoped>
.footer {
  background-color: #1a5632;
  color: white;
  padding: 50px 0 20px;
  margin-top: 50px;
}

.container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 20px;
}

.footer-top {
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  padding-bottom: 30px;
  margin-bottom: 20px;
}

.footer-column {
  flex: 1;
  min-width: 200px;
  margin-bottom: 20px;
}

.column-title {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  position: relative;
  padding-bottom: 10px;
}

.column-title::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 40px;
  height: 3px;
  background-color: #e6a23c;
  border-radius: 3px;
}

.column-links {
  list-style: none;
  padding: 0;
  margin: 0;
}

.column-links li {
  margin-bottom: 12px;
}

.column-links a {
  color: rgba(255, 255, 255, 0.8);
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s;
}

.column-links a:hover {
  color: white;
  text-decoration: underline;
}

/* 联系我们列 */
.contact-column {
  display: flex;
  flex-direction: column;
}

.contact-links {
  list-style: none;
  padding: 0;
  margin: 0 0 20px;
}

.contact-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 15px;
  font-size: 14px;
  color: rgba(255, 255, 255, 0.8);
}

.contact-icon {
  margin-right: 10px;
  margin-top: 2px;
  color: #e6a23c;
}

.contact-text {
  line-height: 1.5;
}

.wechat-qrcode {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 120px;
}

.qrcode-image {
  width: 100%;
  height: auto;
  border-radius: 8px;
  margin-bottom: 8px;
}

.qrcode-text {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.8);
}

/* 页脚底部 */
.footer-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 20px;
  font-size: 12px;
  color: rgba(255, 255, 255, 0.6);
}

.certification {
  display: flex;
  gap: 15px;
}

.cert-icon {
  height: 24px;
  width: auto;
  opacity: 0.8;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .footer-top {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }
  .column-title::after {
    left: 50%;
    transform: translateX(-50%);
  }
  .contact-item {
    justify-content: center;
  }
  .footer-bottom {
    flex-direction: column;
    text-align: center;
  }
}
</style>