<template>
  <div class="student-dashboard">
    <!-- 欢迎区域 -->
    <el-card class="welcome-card">
      <div class="welcome-content">
        <div class="welcome-text">
          <h1>欢迎回来，{{ userName }}同学！</h1>
          <p>{{ welcomeMessage }}</p>
        </div>
        <div class="welcome-actions">
          <el-button type="primary" @click="goToEvaluation">开始测评填报</el-button>
          <el-button @click="goToScoreQuery">查看我的成绩</el-button>
        </div>
      </div>
    </el-card>
    
    <!-- 数据概览 -->
    <div class="stats-container">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon><DocumentCheck /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ completedEvaluations }}</div>
            <div class="stat-label">已完成测评</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon><Clock /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ pendingEvaluations }}</div>
            <div class="stat-label">待完成测评</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon><Star /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ currentScore }}</div>
            <div class="stat-label">当前综测分数</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon">
            <el-icon><Bell /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ unreadNotifications }}</div>
            <div class="stat-label">未读通知</div>
          </div>
        </div>
      </el-card>
    </div>
    
    <!-- 主要内容区 -->
    <div class="main-content">
      <!-- 待办事项 -->
      <el-card class="todo-card">
        <template #header>
          <div class="card-header">
            <span>待办事项</span>
            <el-button type="text" size="small" @click="viewAllTodos">查看全部</el-button>
          </div>
        </template>
        <el-list v-if="todos.length > 0" class="todo-list">
          <el-list-item v-for="todo in todos.slice(0, 3)" :key="todo.id" class="todo-item">
            <div class="todo-content">
              <div class="todo-title">{{ todo.title }}</div>
              <div class="todo-meta">
                <span class="todo-status" :class="todo.status">{{ getStatusText(todo.status) }}</span>
                <span class="todo-deadline">{{ formatDate(todo.deadline) }}</span>
              </div>
            </div>
          </el-list-item>
        </el-list>
        <div v-else class="no-data">暂无待办事项</div>
      </el-card>
      
      <!-- 成绩趋势 -->
      <el-card class="score-trend-card">
        <template #header>
          <div class="card-header">
            <span>成绩趋势</span>
            <el-select v-model="selectedSemester" placeholder="选择学期" size="small" style="width: 120px;">
              <el-option label="全部学期" value="all"></el-option>
              <el-option label="2023-2024春季" value="2024-spring"></el-option>
              <el-option label="2023-2024秋季" value="2023-autumn"></el-option>
              <el-option label="2022-2023春季" value="2023-spring"></el-option>
            </el-select>
          </div>
        </template>
        <div class="chart-container">
          <div ref="scoreTrendChart" class="score-trend-chart"></div>
        </div>
      </el-card>
    </div>
    
    <!-- 最新通知 -->
    <el-card class="notifications-card">
      <template #header>
        <div class="card-header">
          <span>最新通知</span>
          <el-button type="text" size="small" @click="viewAllNotifications">查看全部</el-button>
        </div>
      </template>
      <el-list v-if="notifications.length > 0" class="notification-list">
        <el-list-item v-for="notification in notifications.slice(0, 5)" :key="notification.id" class="notification-item">
          <div class="notification-content">
            <div class="notification-title">{{ notification.title }}</div>
            <div class="notification-time">{{ formatTime(notification.timestamp) }}</div>
          </div>
          <el-button v-if="!notification.read" type="text" size="small" class="read-btn">标记已读</el-button>
        </el-list-item>
      </el-list>
      <div v-else class="no-data">暂无通知</div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, nextTick } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../../store'
import { ElMessage } from 'element-plus'
import { DocumentCheck, Clock, Star, Bell, ArrowRight } from '@element-plus/icons-vue'
import * as echarts from 'echarts'

const router = useRouter()
const userStore = useUserStore()

// 用户信息
const userName = computed(() => {
  const userInfo = userStore.getUserInfo
  return userInfo ? userInfo.name || userInfo.username : ''
})

// 欢迎消息
const welcomeMessage = computed(() => {
  const hour = new Date().getHours()
  if (hour < 12) return '祝您上午学习愉快！'
  if (hour < 18) return '祝您下午学习愉快！'
  return '祝您晚上学习愉快！'
})

// 统计数据
const completedEvaluations = ref(5)
const pendingEvaluations = ref(2)
const currentScore = ref(89.5)
const unreadNotifications = ref(3)

// 待办事项
const todos = ref([
  {
    id: 1,
    title: '2024年春季学期综合测评填报',
    status: 'pending',
    deadline: new Date('2024-06-30').toISOString()
  },
  {
    id: 2,
    title: '上传社会实践证明材料',
    status: 'pending',
    deadline: new Date('2024-06-15').toISOString()
  },
  {
    id: 3,
    title: '填写志愿服务时长',
    status: 'pending',
    deadline: new Date('2024-06-20').toISOString()
  }
])

// 通知列表
const notifications = ref([
  {
    id: 1,
    title: '2024年春季学期综合测评开始啦，请及时完成填报',
    timestamp: new Date().toISOString(),
    read: false
  },
  {
    id: 2,
    title: '系统将于本周六进行维护升级，请提前安排工作',
    timestamp: new Date(Date.now() - 86400000).toISOString(),
    read: false
  },
  {
    id: 3,
    title: '您的2023-2024学年秋季学期综测成绩已发布',
    timestamp: new Date(Date.now() - 172800000).toISOString(),
    read: false
  },
  {
    id: 4,
    title: '关于开展2024年度校园文化活动的通知',
    timestamp: new Date(Date.now() - 259200000).toISOString(),
    read: true
  },
  {
    id: 5,
    title: '综合测评系统使用指南已更新，请查阅',
    timestamp: new Date(Date.now() - 345600000).toISOString(),
    read: true
  }
])

// 选中的学期
const selectedSemester = ref('all')

// 成绩趋势图表
const scoreTrendChart = ref(null)
let chartInstance = null

// 跳转到测评填报页面
const goToEvaluation = () => {
  router.push('/student/evaluation-application')
}

// 跳转到成绩查询页面
const goToScoreQuery = () => {
  router.push('/student/score-query')
}

// 查看全部待办事项
const viewAllTodos = () => {
  // 这里可以跳转到待办事项列表页面
  ElMessage.info('查看全部待办事项')
}

// 查看全部通知
const viewAllNotifications = () => {
  router.push('/notifications')
}

// 获取状态文本
const getStatusText = (status) => {
  const statusMap = {
    pending: '待处理',
    inProgress: '进行中',
    completed: '已完成'
  }
  return statusMap[status] || status
}

// 格式化日期
const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN')
}

// 格式化时间
const formatTime = (timestamp) => {
  const now = new Date()
  const time = new Date(timestamp)
  const diff = now - time
  
  if (diff < 60000) {
    return '刚刚'
  } else if (diff < 3600000) {
    return Math.floor(diff / 60000) + '分钟前'
  } else if (diff < 86400000) {
    return Math.floor(diff / 3600000) + '小时前'
  } else if (diff < 604800000) {
    return Math.floor(diff / 86400000) + '天前'
  } else {
    return time.toLocaleDateString('zh-CN')
  }
}

// 初始化成绩趋势图表
const initScoreTrendChart = async () => {
  await nextTick()
  
  if (!scoreTrendChart.value) return
  
  // 销毁已存在的图表实例
  if (chartInstance) {
    chartInstance.dispose()
  }
  
  // 创建新的图表实例
  chartInstance = echarts.init(scoreTrendChart.value)
  
  // 图表配置
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        label: {
          backgroundColor: '#6a7985'
        }
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: [
      {
        type: 'category',
        boundaryGap: false,
        data: ['2022-2023春季', '2022-2023秋季', '2023-2024春季', '2023-2024秋季'],
        axisLabel: {
          rotate: 30
        }
      }
    ],
    yAxis: [
      {
        type: 'value',
        min: 60,
        max: 100
      }
    ],
    series: [
      {
        name: '综测分数',
        type: 'line',
        stack: 'Total',
        areaStyle: {
          opacity: 0.3
        },
        emphasis: {
          focus: 'series'
        },
        data: [82, 85, 87, 89.5],
        lineStyle: {
          width: 3,
          color: '#409EFF'
        },
        itemStyle: {
          color: '#409EFF'
        }
      }
    ]
  }
  
  // 设置图表配置
  chartInstance.setOption(option)
  
  // 监听窗口大小变化，重新调整图表大小
  const handleResize = () => {
    if (chartInstance) {
      chartInstance.resize()
    }
  }
  
  window.addEventListener('resize', handleResize)
  
  // 组件卸载时清理事件监听
  onUnmounted(() => {
    window.removeEventListener('resize', handleResize)
    if (chartInstance) {
      chartInstance.dispose()
    }
  })
}

// 页面挂载时初始化图表
onMounted(() => {
  initScoreTrendChart()
})
</script>

<style scoped>
.student-dashboard {
  width: 100%;
}

/* 欢迎区域 */
.welcome-card {
  margin-bottom: 20px;
}

.welcome-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.welcome-text h1 {
  margin: 0 0 10px 0;
  font-size: 24px;
  color: #303133;
}

.welcome-text p {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.welcome-actions .el-button {
  margin-left: 12px;
}

/* 数据概览 */
.stats-container {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  flex: 1;
  min-width: 200px;
}

.stat-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  font-size: 32px;
  margin-right: 20px;
  color: #409EFF;
}

.stat-info .stat-number {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.stat-info .stat-label {
  font-size: 14px;
  color: #909399;
}

/* 主要内容区 */
.main-content {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.todo-card,
.score-trend-card {
  flex: 1;
}

/* 卡片头部 */
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

/* 待办事项 */
.todo-list .todo-item {
  padding: 12px 0;
}

.todo-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.todo-title {
  font-size: 14px;
  color: #303133;
  margin-bottom: 4px;
}

.todo-meta {
  display: flex;
  gap: 12px;
  font-size: 12px;
}

.todo-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
}

.todo-status.pending {
  background-color: #fef0f0;
  color: #f56c6c;
}

.todo-status.inProgress {
  background-color: #f0f9ff;
  color: #409eff;
}

.todo-status.completed {
  background-color: #f0f9ff;
  color: #67c23a;
}

.todo-deadline {
  color: #909399;
}

/* 成绩趋势 */
.chart-container {
  height: 300px;
}

.score-trend-chart {
  width: 100%;
  height: 100%;
}

/* 通知列表 */
.notifications-card {
  margin-bottom: 20px;
}

.notification-list .notification-item {
  padding: 12px 0;
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.notification-content {
  flex: 1;
  margin-right: 12px;
}

.notification-title {
  font-size: 14px;
  color: #303133;
  margin-bottom: 4px;
}

.notification-time {
  font-size: 12px;
  color: #909399;
}

.read-btn {
  color: #409eff;
  font-size: 12px;
}

/* 暂无数据 */
.no-data {
  text-align: center;
  color: #909399;
  padding: 40px 0;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .stats-container {
    flex-wrap: wrap;
  }
  
  .stat-card {
    min-width: calc(50% - 10px);
  }
  
  .main-content {
    flex-direction: column;
  }
}

@media (max-width: 768px) {
  .welcome-content {
    flex-direction: column;
    align-items: flex-start;
    gap: 20px;
  }
  
  .welcome-actions .el-button {
    margin-left: 0;
    margin-right: 12px;
  }
  
  .stat-card {
    min-width: 100%;
  }
}
</style>