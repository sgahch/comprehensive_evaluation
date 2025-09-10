<template>
  <el-container class="home-container">
    <!-- 顶部导航栏 -->
    <el-header class="home-header">
      <div class="header-left">
        <el-button type="text" class="menu-toggle-btn" @click="toggleMenu">
          <el-icon><Menu /></el-icon>
        </el-button>
        <span class="system-title">大学生综合测评系统</span>
      </div>
      <div class="header-right">
        <!-- 通知图标 -->
        <el-dropdown class="notification-dropdown">
          <el-button type="text" class="notification-btn">
            <el-icon><Bell /></el-icon>
            <el-badge :value="unreadNotifications" class="notification-badge" />
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <!-- ... 通知下拉内容 ... -->
            </el-dropdown-menu>
          </template>
        </el-dropdown>

        <!-- 用户信息 -->
        <el-dropdown class="user-dropdown">
          <span class="user-info">
            <el-avatar :src="userAvatar" class="user-avatar">{{ userName.charAt(0) }}</el-avatar>
            <span class="user-name">{{ userName }}</span>
            <el-icon class="el-icon--right"><arrow-down /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="goToProfile">个人信息</el-dropdown-item>
              <el-dropdown-item @click="changePassword">修改密码</el-dropdown-item>
              <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </el-header>

    <el-container class="home-body">
      <!-- 侧边栏 -->
      <el-aside class="home-sidebar" :width="menuCollapsed ? '64px' : '200px'">
        <el-scrollbar>
          <el-menu :default-active="activeMenu" class="sidebar-menu" :collapse="menuCollapsed" router>
            <!-- 学生菜单 -->
            <template v-if="userRoleId === 2">
              <el-menu-item index="/student/dashboard"><el-icon><Grid /></el-icon><template #title>控制台</template></el-menu-item>
              <el-menu-item index="/student/personal-info"><el-icon><User /></el-icon><template #title>个人信息</template></el-menu-item>
              <el-menu-item index="/student/evaluation-application"><el-icon><EditPen /></el-icon><template #title>测评填报</template></el-menu-item>
              <el-menu-item index="/student/score-query"><el-icon><DocumentChecked /></el-icon><template #title>成绩查询</template></el-menu-item>
              <el-menu-item index="/student/appeal"><el-icon><Warning /></el-icon><template #title>成绩申诉</template></el-menu-item>
              <el-menu-item index="/notifications"><el-icon><Bell /></el-icon><template #title>通知公告</template></el-menu-item>
            </template>

            <!-- 管理员菜单 -->
            <template v-if="userRoleId === 1">
              <el-menu-item index="/admin/dashboard"><el-icon><Grid /></el-icon><template #title>控制台</template></el-menu-item>
              <!-- ... 其他管理员菜单 ... -->
            </template>

            <!-- 领导菜单 -->
            <template v-if="userRoleId === 3">
              <el-menu-item index="/leader/dashboard"><el-icon><Grid /></el-icon><template #title>数据驾驶舱</template></el-menu-item>
              <!-- ... 其他领导菜单 ... -->
            </template>
          </el-menu>
        </el-scrollbar>
      </el-aside>

      <!-- 主内容区域 -->
      <el-main class="home-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore, useSystemStore } from '../store' // 导入依然在这里
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Grid, Menu, User, EditPen, DocumentChecked, Warning, Bell, ArrowDown
  // ... 其他需要的图标
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
// [MODIFIED] 不在顶层立即调用 useStore()
// const userStore = useUserStore()
// const systemStore = useSystemStore()

// [MODIFIED] 在 computed 属性内部调用 useStore()
const menuCollapsed = computed(() => useSystemStore().menuCollapsed)
const userRoleId = computed(() => useUserStore().getRoleId)
const userName = computed(() => {
  const userInfo = useUserStore().getUserInfo;
  return userInfo ? userInfo.realName || userInfo.username : '用户';
})
const userAvatar = computed(() => useUserStore().getUserInfo?.avatar)
const activeMenu = computed(() => route.path)

// 在方法内部调用 useStore()
const toggleMenu = () => {
  useSystemStore().toggleMenu()
}

const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    useUserStore().logout() // 在这里调用
    ElMessage.success('已成功退出登录')
  }).catch(() => {})
}

// 在生命周期钩子内部调用 useStore()
onMounted(() => {
  if (!useUserStore().isLoggedIn) {
    router.push('/login')
  }
})

// 对于不需要响应式更新的简单数据，可以保持原样
const unreadNotifications = ref(3)
const notifications = ref([ /* ... */ ])

// 其他普通函数
const goToProfile = () => { /* ... */ }
const goToNotifications = () => router.push('/notifications')
const changePassword = () => { /* ... */ }
const formatTime = (timestamp) => { /* ... */ }

</script>

<style scoped>
/* 您的样式代码无需修改 */
</style>