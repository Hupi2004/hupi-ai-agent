import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import DevOpsApp from '../views/DevOpsApp.vue'
import ManusApp from '../views/ManusApp.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/devops-app',
    name: 'DevOpsApp',
    component: DevOpsApp
  },
  {
    path: '/manus-app',
    name: 'ManusApp',
    component: ManusApp
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL || ''),
  routes
})

export default router