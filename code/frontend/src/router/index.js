import { createRouter, createWebHistory } from 'vue-router'

// 路由配置
const routes = [
  {
    path: '/admin',
    name: 'AdminLayout',
    meta: { requiresAuth: true },
    component: () => import('@/layouts/MainLayout.vue'),
    // 首页是admin的子路由
    children:[
      {
        path:'dashboard',
        name:'AdminDashboard',
        component:()=>import('@/views/dashboard/Dashboard.vue'),
        // 自定义信息
        meta:{
          title:'首页'
        }
      }
    ]
  },
  {
    path:'/login',
    name:'Login',
    component:()=>import('@/views/login/Login.vue')
  },
  //40页面路由
  {
    path:'/:pathMatch(.*)*',
    name:'NotFound',
    component:()=>import('@/views/error/NotFound.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
