import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '../store' // 导入Pinia Store
import { ElMessage } from 'element-plus' // 导入ElMessage用于提示

// 导入组件
const Login = () => import('../views/Login.vue')
const Home = () => import('../views/Home.vue')
const StudentDashboard = () => import('../views/student/Dashboard.vue')
const AdminDashboard = () => import('../views/admin/Dashboard.vue')
const LeaderDashboard = () => import('../views/leader/Dashboard.vue')
const PersonalInfo = () => import('../views/student/PersonalInfo.vue')
const EvaluationApplication = () => import('../views/student/EvaluationApplication.vue')
const ScoreQuery = () => import('../views/student/ScoreQuery.vue')
const AppealSubmission = () => import('../views/student/AppealSubmission.vue')
const Schedule = () => import('../views/student/Schedule.vue')
const Notifications = () => import('../views/shared/Notifications.vue')

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: { requiresAuth: false }
  },
  {
    path: '/home',
    name: 'Home',
    component: Home,
    meta: {
      requiresAuth: true,
      title: '首页'
    },
    children: [
      // 学生端路由
      { path: '/student/dashboard', name: 'StudentDashboard', component: StudentDashboard, meta: { requiresAuth: true, role: 'student', title: '学生控制台' } },
      { path: '/student/personal-info', name: 'PersonalInfo', component: PersonalInfo, meta: { requiresAuth: true, role: 'student', title: '个人信息' } },
      { path: '/student/evaluation-application', name: 'EvaluationApplication', component: EvaluationApplication, meta: { requiresAuth: true, role: 'student', title: '测评项目周报' } },
      { path: '/student/score-query', name: 'ScoreQuery', component: ScoreQuery, meta: { requiresAuth: true, role: 'student', title: '成绩查询' } },
      { path: '/student/appeal', name: 'AppealSubmission', component: AppealSubmission, meta: { requiresAuth: true, role: 'student', title: '成绩申诉' } },
      { path: '/student/schedule', name: 'Schedule', component: Schedule, meta: { requiresAuth: true, role: 'student', title: '测评日程安排' } },
      // 管理端路由
      { path: '/admin/dashboard', name: 'AdminDashboard', component: AdminDashboard, meta: { requiresAuth: true, role: 'admin', title: '管理控制台' } },
      // 领导端路由
      { path: '/leader/dashboard', name: 'LeaderDashboard', component: LeaderDashboard, meta: { requiresAuth: true, role: 'leader', title: '领导控制台' } },
      // 共享路由
      { path: '/notifications', name: 'Notifications', component: Notifications, meta: { requiresAuth: true, title: '通知公告' } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})
//
// // [MODIFIED] 路由守卫 (最终安全版)
// router.beforeEach((to, from, next) => {
//   // 设置页面标题
//   document.title = to.meta.title ? `${to.meta.title} - 大学生综合测评系统` : '大学生综合测评系统';
//
//   const userStore = useUserStore();
//   const isLoggedIn = userStore.isLoggedIn; // 从 Pinia store 的 getter 获取登录状态
//
//   if (to.meta.requiresAuth) {
//     // 目标路由需要认证
//     if (!isLoggedIn) {
//       // 但用户未登录，重定向到登录页
//       // 我们添加一个查询参数，以便登录后可以重定向回来
//       next({ name: 'Login', query: { redirect: to.fullPath } });
//     } else {
//       // 用户已登录，检查角色权限
//       if (to.meta.role) {
//         const userRoleId = userStore.getRoleId; // 从 store 获取用户的真实 roleId (数字)
//
//         // 定义前端角色字符串与后端角色ID的映射关系
//         const roleMap = {
//           'admin': 1,
//           'student': 2,
//           'leader': 3
//         };
//
//         const requiredRoleId = roleMap[to.meta.role]; // 获取路由元信息中 'admin' 字符串对应的数字ID
//
//         if (userRoleId === requiredRoleId) {
//           // 角色匹配，允许访问
//           next();
//         } else {
//           // 角色不匹配，提示无权限并阻止导航
//           ElMessage.error('您没有权限访问此页面');
//           // 留在当前页面，或者可以导航到一个专门的403无权限页面
//           // 如果from.path是登录页，则导航到首页避免死循环
//           next(from.path === '/login' ? '/' : false);
//         }
//       } else {
//         // 页面需要认证但不需要特定角色，直接放行
//         next();
//       }
//     }
//   } else {
//     // 目标页面不需要认证（例如登录页本身）
//     if (isLoggedIn && to.name === 'Login') {
//       // 如果用户已登录，但试图访问登录页，则重定向到首页
//       next('/');
//     } else {
//       next();
//     }
//   }
// });

export default router;