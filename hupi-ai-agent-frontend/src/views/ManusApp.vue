<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

// 生成聊天室ID
const chatId = ref('')
// 聊天记录
const messages = ref([])
// 用户输入的消息
const userInput = ref('')
// 加载状态
const isLoading = ref(false)
// SSE连接实例
let eventSource = null

// 生成唯一的聊天室ID
const generateChatId = () => {
  const timestamp = Date.now()
  const random = Math.random().toString(36).substring(2, 10)
  return `manus_chat_${timestamp}_${random}`
}

// 发送消息并通过SSE接收响应
const sendMessage = async () => {
  if (!userInput.value.trim() || isLoading.value) return

  // 添加用户消息到聊天记录
  const userMessage = {
    id: Date.now(),
    content: userInput.value.trim(),
    sender: 'user',
    timestamp: new Date().toLocaleTimeString()
  }
  messages.value.push(userMessage)

  // 清空输入框
  userInput.value = ''
  
  // 设置加载状态
  isLoading.value = true

  try {
    // 创建AI响应消息
    const aiMessage = {
      id: Date.now() + 1,
      content: '',
      sender: 'ai',
      timestamp: new Date().toLocaleTimeString()
    }
    messages.value.push(aiMessage)

    // 确保消息列表滚动到底部
    setTimeout(() => {
      scrollToBottom()
    }, 100)

    // 创建SSE连接，调用doChatWithManus接口
    const url = `http://localhost:8123/api/ai/manus/chat?message=${encodeURIComponent(userMessage.content)}`
    eventSource = new EventSource(url)

    // 处理接收到的消息
    eventSource.onmessage = (event) => {
      if (event.data) {
        // 累加AI响应内容 - 实现打字机效果
        aiMessage.content += event.data
        
        // 每次更新内容后滚动到底部
        setTimeout(() => {
          scrollToBottom()
        }, 10)
      }
    }

    // 处理连接错误
    eventSource.onerror = (error) => {
      console.error('SSE连接错误:', error)
      isLoading.value = false
      eventSource.close()
    }

    // 处理连接关闭
    eventSource.onclose = () => {
      isLoading.value = false
    }
  } catch (error) {
    console.error('发送消息失败:', error)
    isLoading.value = false
  }
}

// 滚动聊天窗口到底部
const scrollToBottom = () => {
  const chatContainer = document.querySelector('.chat-messages')
  if (chatContainer) {
    chatContainer.scrollTop = chatContainer.scrollHeight
  }
}

// 监听键盘事件
const handleKeyPress = (event) => {
  if (event.key === 'Enter' && !event.shiftKey) {
    event.preventDefault()
    sendMessage()
  }
}

// 组件挂载时生成聊天室ID
onMounted(() => {
  chatId.value = generateChatId()
  
  // 添加欢迎消息
  messages.value.push({
    id: Date.now(),
    content: '你好！我是AI超级智能体，有什么可以帮助你的吗？',
    sender: 'ai',
    timestamp: new Date().toLocaleTimeString()
  })
})

// 组件卸载时关闭SSE连接
const onUnmounted = () => {
  if (eventSource) {
    eventSource.close()
  }
}
</script>

<template>
  <div class="chat-container">
    <div class="chat-header">
      <h2>AI 超级智能体</h2>
      <div class="chat-info">
        <span>会话ID: {{ chatId }}</span>
      </div>
    </div>
    
    <div class="chat-messages">
      <div v-for="message in messages" :key="message.id" :class="['message', message.sender]">
        <div class="message-content">
          <p>{{ message.content }}</p>
          <span class="message-time">{{ message.timestamp }}</span>
        </div>
      </div>
      <div v-if="isLoading" class="loading-indicator">
        <span>AI正在思考...</span>
      </div>
    </div>
    
    <div class="chat-input">
      <textarea
        v-model="userInput"
        placeholder="请输入您的问题..."
        @keydown="handleKeyPress"
        :disabled="isLoading"
      ></textarea>
      <button @click="sendMessage" :disabled="isLoading || !userInput.trim()">
        {{ isLoading ? '发送中...' : '发送' }}
      </button>
    </div>
  </div>
</template>

<style scoped>
.chat-container {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: var(--background-secondary);
}

.chat-header {
  background-color: var(--background-primary);
  padding: clamp(0.75rem, 3vw, 1rem) clamp(1rem, 4vw, 2rem);
  border-bottom: 1px solid var(--border-color);
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.chat-header h2 {
  margin: 0;
  color: var(--text-primary);
  font-size: clamp(1.2rem, 3vw, 1.5rem);
}

.chat-info {
  font-size: clamp(0.75rem, 2vw, 0.875rem);
  color: var(--text-secondary);
  display: flex;
  align-items: center;
}

.chat-messages {
  flex: 1;
  padding: clamp(1rem, 5vw, 2rem);
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.message {
  max-width: 70%;
  padding: 1rem;
  border-radius: 18px;
  position: relative;
  animation: fadeIn 0.3s ease-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.message.user {
  align-self: flex-end;
  background-color: var(--secondary-color);
  color: white;
  border-bottom-right-radius: 4px;
}

.message.ai {
  align-self: flex-start;
  background-color: var(--background-primary);
  color: var(--text-primary);
  border: 1px solid var(--border-color);
  border-bottom-left-radius: 4px;
}

.message-content {
  position: relative;
}

.message-content p {
  margin: 0 0 0.25rem 0;
  word-wrap: break-word;
  line-height: 1.5;
}

.message-time {
  font-size: clamp(0.7rem, 1.5vw, 0.75rem);
  opacity: 0.7;
  display: block;
}

.message.ai .message-time {
  color: var(--text-secondary);
}

.loading-indicator {
  align-self: flex-start;
  color: var(--text-secondary);
  padding: 0.5rem 1rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.loading-indicator::before {
  content: '';
  width: 16px;
  height: 16px;
  border: 2px solid var(--text-secondary);
  border-top: 2px solid transparent;
  border-radius: 50%;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

.chat-input {
  background-color: var(--background-primary);
  padding: clamp(0.75rem, 3vw, 1rem) clamp(1rem, 4vw, 2rem);
  border-top: 1px solid var(--border-color);
  display: flex;
  gap: 1rem;
  align-items: flex-end;
  min-height: 100px;
}

.chat-input textarea {
  flex: 1;
  padding: clamp(0.75rem, 2vw, 1rem);
  border: 1px solid var(--border-color);
  border-radius: 12px;
  resize: none;
  min-height: 40px;
  max-height: 150px;
  font-family: inherit;
  font-size: clamp(0.9rem, 2vw, 1rem);
  line-height: 1.5;
  background-color: var(--background-primary);
  color: var(--text-primary);
}

.chat-input textarea:focus {
  outline: none;
  border-color: var(--secondary-color);
}

.chat-input button {
  padding: 0 clamp(1rem, 4vw, 1.5rem);
  background-color: var(--secondary-color);
  color: white;
  border: none;
  border-radius: 12px;
  cursor: pointer;
  font-size: clamp(0.9rem, 2vw, 1rem);
  font-weight: 500;
  transition: all 0.2s ease;
  height: 45px;
  min-width: 80px;
  flex-shrink: 0;
}

.chat-input button:hover:not(:disabled) {
  background-color: var(--secondary-hover);
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.chat-input button:disabled {
  background-color: var(--text-secondary);
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

/* 响应式设计 - 平板和手机 */
@media (max-width: 768px) {
  .message {
    max-width: 85%;
    padding: 0.8rem;
  }
  
  .chat-messages {
    gap: 0.8rem;
  }
}

@media (max-width: 480px) {
  .message {
    max-width: 90%;
    padding: 0.75rem;
  }
  
  .chat-header {
    padding: 0.75rem 0.8rem;
  }
  
  .chat-input {
    padding: 0.75rem 0.8rem;
    gap: 0.75rem;
  }
  
  .chat-messages {
    padding: 0.8rem;
    gap: 0.75rem;
  }
  
  .chat-input button {
    min-width: 65px;
    height: 40px;
  }
}

/* 深色模式优化 */
@media (prefers-color-scheme: dark) {
  .message.ai {
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  }
  
  .loading-indicator::before {
    border-color: var(--text-secondary);
    border-top-color: transparent;
  }
}
</style>