// 【负责人】Member A
// 【核心职责】Vue Router 配置，挂接各功能页路由
import { createRouter, createWebHistory } from 'vue-router'
import ProgramList from '../views/ProgramList.vue'
import Apply from '../views/Apply.vue'
import AdminDashboard from '../views/AdminDashboard.vue'
import Statistics from '../views/Statistics.vue'

const routes = [
  { path: '/', redirect: '/programs' },
  { path: '/programs', name: 'programs', component: ProgramList },
  { path: '/apply', name: 'apply', component: Apply },
  { path: '/admin', name: 'admin', component: AdminDashboard },
  { path: '/statistics', name: 'statistics', component: Statistics },
]

export const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
})

export default router
