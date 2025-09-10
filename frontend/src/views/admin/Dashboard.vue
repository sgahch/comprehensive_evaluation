<template>
  <div class="admin-dashboard">
    <!-- 顶部欢迎区 -->
    <div class="dashboard-header">
      <div>
        <h1>欢迎回来，管理员</h1>
        <p>今天是 {{ new Date().toLocaleDateString() }}，祝你工作愉快！</p>
      </div>
      <el-button type="primary" size="large">发布通知</el-button>
    </div>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <div class="stat-card blue">
          <el-icon><User /></el-icon>
          <div>
            <h2>120</h2>
            <p>学生用户</p>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card green">
          <el-icon><CheckCircle /></el-icon>
          <div>
            <h2>45</h2>
            <p>已完成测评</p>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card orange">
          <el-icon><Bell /></el-icon>
          <div>
            <h2>8</h2>
            <p>待处理申诉</p>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card purple">
          <el-icon><MessageSquare /></el-icon>
          <div>
            <h2>15</h2>
            <p>系统通知</p>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 下方区域：图表 + 通知 -->
    <el-row :gutter="20" class="content-row">
      <el-col :span="16">
        <el-card shadow="hover">
          <h3>学生人数趋势</h3>
          <LineChart />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <h3>最新通知</h3>
          <el-timeline>
            <el-timeline-item
                v-for="(item, index) in notifications"
                :key="index"
                :timestamp="item.time"
                placement="top"
            >
              {{ item.content }}
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { User, CheckCircle, Bell, MessageSquare } from '@element-plus/icons-vue'
import { ref } from 'vue'

// 模拟通知数据
const notifications = ref([
  { time: '今天', content: '发布新的测评日程安排' },
  { time: '昨天', content: '系统维护完成' },
  { time: '2天前', content: '新增 20 名学生用户' }
])

// 图表组件 - 注意用默认导入，不要解构
import LineChart from '@/components/charts/LineChart.vue'
</script>


<style scoped>
.admin-dashboard {
  padding: 24px;
  background: #f5f7fa;
  min-height: 100vh;
}

.dashboard-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding: 20px;
  background: linear-gradient(135deg, #409eff, #66b1ff);
  border-radius: 12px;
  color: #fff;
}

.dashboard-header h1 {
  margin: 0;
  font-size: 24px;
}

.dashboard-header p {
  margin: 4px 0 0;
  font-size: 14px;
  opacity: 0.9;
}

/* 统计卡片 */
.stat-card {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 20px;
  border-radius: 12px;
  color: #fff;
  font-weight: bold;
  font-size: 18px;
  transition: all 0.3s;
}
.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.stat-card h2 {
  margin: 0;
  font-size: 24px;
}
.stat-card p {
  margin: 2px 0 0;
  font-size: 14px;
  opacity: 0.9;
}
.stat-card.blue { background: linear-gradient(135deg, #409eff, #66b1ff); }
.stat-card.green { background: linear-gradient(135deg, #67c23a, #95d475); }
.stat-card.orange { background: linear-gradient(135deg, #e6a23c, #ebb563); }
.stat-card.purple { background: linear-gradient(135deg, #a26bff, #c08fff); }

.content-row {
  margin-top: 24px;
}
</style>
