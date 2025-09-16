<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

const navigateToDevOpsApp = () => {
  router.push('/devops-app')
}

const navigateToManusApp = () => {
  router.push('/manus-app')
}
</script>

<template>
  <div class="home-container">
    <h1>欢迎使用 AI 应用平台</h1>
    <div class="app-cards">
      <div class="app-card" @click="navigateToDevOpsApp">
        <div class="app-icon">🤖</div>
        <h2>AI 运维工程师</h2>
        <p>智能分析和解决运维问题</p>
      </div>
      <div class="app-card" @click="navigateToManusApp">
        <div class="app-icon">🧠</div>
        <h2>AI 超级智能体</h2>
        <p>强大的通用智能助手</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home-container {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, var(--primary-color) 0%, #764ba2 100%);
  color: white;
  padding: 1rem;
  position: relative;
  overflow: hidden;
}

/* 添加背景装饰 */
.home-container::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(255,255,255,0.1) 0%, transparent 70%);
  animation: rotate 20s linear infinite;
}

@keyframes rotate {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

.home-container h1 {
  font-size: clamp(1.8rem, 5vw, 2.5rem);
  margin-bottom: 3rem;
  text-align: center;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
  position: relative;
  z-index: 1;
}

.app-cards {
  display: flex;
  gap: 2rem;
  flex-wrap: wrap;
  justify-content: center;
  position: relative;
  z-index: 1;
  max-width: 800px;
  width: 100%;
}

.app-card {
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  padding: 2rem;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  min-width: 280px;
  flex: 1;
  min-height: 240px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.app-card:hover {
  transform: translateY(-5px) scale(1.02);
  box-shadow: 0 15px 30px rgba(0, 0, 0, 0.25);
  background: rgba(255, 255, 255, 0.18);
  border-color: rgba(255, 255, 255, 0.3);
}

.app-icon {
  font-size: clamp(2.5rem, 8vw, 3.5rem);
  margin-bottom: 1.5rem;
  transition: transform 0.3s ease;
}

.app-card:hover .app-icon {
  transform: scale(1.1);
}

.app-card h2 {
  font-size: clamp(1.2rem, 3vw, 1.5rem);
  margin-bottom: 0.8rem;
  color: white;
}

.app-card p {
  opacity: 0.85;
  line-height: 1.5;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .app-cards {
    flex-direction: column;
    gap: 1.5rem;
    padding: 0 1rem;
  }
  
  .app-card {
    min-width: 100%;
    min-height: 220px;
  }
}

@media (max-width: 480px) {
  .home-container {
    padding: 1rem;
  }
  
  .home-container h1 {
    margin-bottom: 2rem;
  }
  
  .app-card {
    padding: 1.5rem;
  }
}

/* 添加动画效果 */
.app-card {
  animation: fadeInUp 0.6s ease-out;
}

.app-card:nth-child(1) {
  animation-delay: 0.2s;
}

.app-card:nth-child(2) {
  animation-delay: 0.4s;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.home-container h1 {
  animation: fadeIn 0.8s ease-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}
</style>