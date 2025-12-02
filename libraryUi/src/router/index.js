import { createRouter, createWebHistory } from 'vue-router'
import Home from '@/views/home.vue'

const routes = [
    {
        path: '/',
        name: 'Home',
        component: Home
    },
    {
        path: '/login',
        name: 'Login',
        component: () => import('@/views/Login.vue'),
        meta: { title: '登录 - 赣乡直选' }
    },
    {
        path: '/register',
        name: 'Register',
        component: () => import('@/views/register.vue') // 如果登录页面存在
    },

    // 采购商专属页面
    {
        path: '/purchaser',
        name: 'PurchaserLayout',
        component: () => import('@/views/purchaser/PurchaserLayout.vue'),
        meta: { requireAuth: true, role: 'purchaser' },
        children: [
            {
                path: 'dashboard',
                name: 'PurchaserDashboard',
                component: () => import('@/views/purchaser/Dashboard.vue'),
                meta: { title: '采购商工作台' }
            },
            {
                path: 'demand-publish',
                name: 'PurchaserDemandPublish',
                component: () => import('@/views/purchaser/DemandPublish.vue'),
                meta: { title: '发布采购需求' }
            },
            {
                path: 'solution-list',
                name: 'PurchaserSolutionList',
                component: () => import('@/views/purchaser/SolutionList.vue'),
                meta: { title: '智能匹配方案' }
            },
            {
                path: 'order-list',
                name: 'PurchaserOrderList',
                component: () => import('@/views/purchaser/OrderList.vue'),
                meta: { title: '我的订单' }
            },
            {
                path: 'county-product',
                name: 'PurchaserCountyProduct',
                component: () => import('@/views/purchaser/CountyProduct.vue'),
                meta: { title: '县域产品浏览' }
            },
            {
                path: 'supplier-info',
                name: 'PurchaserSupplierInfo',
                component: () => import('@/views/purchaser/SupplierInfo.vue'),
                meta: { title: '供应商信息' }
            }
        ]
    },
    // 供应商专属页面
    {
        path: '/supplier',
        name: 'SupplierLayout',
        component: () => import('@/views/supplier/SupplierLayout.vue'),
        meta: { requireAuth: true, role: 'supplier' },
        children: [
            {
                path: 'dashboard',
                name: 'SupplierDashboard',
                component: () => import('@/views/supplier/Dashboard.vue'),
                meta: { title: '供应商工作台' }
            },
            {
                path: 'supply-publish',
                name: 'SupplierSupplyPublish',
                component: () => import('@/views/supplier/SupplyPublish.vue'),
                meta: { title: '发布供应信息' }
            },
            {
                path: 'demand-invite',
                name: 'SupplierDemandInvite',
                component: () => import('@/views/supplier/DemandInvite.vue'),
                meta: { title: '需求邀请' }
            },
            {
                path: 'order-list',
                name: 'SupplierOrderList',
                component: () => import('@/views/supplier/OrderList.vue'),
                meta: { title: '我的订单' }
            },
            {
                path: 'product-show',
                name: 'SupplierProductShow',
                component: () => import('@/views/supplier/ProductShow.vue'),
                meta: { title: '产品展示' }
            },
            {
                path: 'supply-list',
                name: 'SupplierSupplyList',
                component: () => import('@/views/supplier/SupplyList.vue'),
                meta: { title: '供应管理' }
            }
        ]
    },

    // // 管理员专属页面
    // {
    //     path: '/admin',
    //     name: 'AdminLayout',
    //     component: () => import('@/views/admin/AdminLayout.vue'),
    //     meta: { requireAuth: true, role: 'admin' },
    //     children: [
    //         {
    //             path: 'dashboard',
    //             name: 'AdminDashboard',
    //             component: () => import('@/views/admin/Dashboard.vue'),
    //             meta: { title: '管理控制台' }
    //         },
    //         {
    //             path: 'quality-grade',
    //             name: 'AdminQualityGrade',
    //             component: () => import('@/views/admin/QualityGrade.vue'),
    //             meta: { title: '品质分级管理' }
    //         },
    //         {
    //             path: 'data-board',
    //             name: 'AdminDataBoard',
    //             component: () => import('@/views/admin/DataBoard.vue'),
    //             meta: { title: '数据看板' }
    //         },
    //         {
    //             path: 'credit-management',
    //             name: 'AdminCreditManagement',
    //             component: () => import('@/views/admin/CreditManagement.vue'),
    //             meta: { title: '诚信积分管理' }
    //         },
    //         {
    //             path: 'user-management',
    //             name: 'AdminUserManagement',
    //             component: () => import('@/views/admin/UserManagement.vue'),
    //             meta: { title: '用户管理' }
    //         }
    //     ]
    // },
    ,{
        path: '/',
        redirect: '/login'
    }

]



// 创建路由实例
const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes
})
// 路由守卫
router.beforeEach((to, from, next) => {
    // 设置页面标题
    if (to.meta.title) {
        document.title = to.meta.title
    }

    // 权限验证
    if (to.meta.requireAuth) {
        const token = localStorage.getItem('token')
        const userRole = localStorage.getItem('userRole')

        if (!token) {
            next('/login')
            return
        }

        if (to.meta.role && to.meta.role !== userRole) {
            next('/')
            return
        }
    }

    next()
})

export default router