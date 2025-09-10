<template>
  <v-chart class="chart" :option="chartOption" autoresize />
</template>

<script setup>
import { ref } from 'vue'
// 直接引入 vue-echarts 的默认导出
import VChart from 'vue-echarts'
// 引入 echarts 核心（必须有，不然运行时报错）
import * as echarts from 'echarts'

// 注册组件（全局或局部都行，这里局部用 defineOptions）
defineOptions({
  components: { VChart }
})

const chartOption = ref({
  tooltip: { trigger: 'axis' },
  xAxis: { type: 'category', data: ['1月', '2月', '3月', '4月', '5月'] },
  yAxis: { type: 'value' },
  series: [
    {
      name: '学生人数',
      type: 'line',
      smooth: true,
      data: [50, 80, 120, 150, 200],
      areaStyle: {}
    }
  ]
})
</script>

<style scoped>
.chart {
  height: 300px;
  width: 100%;
}
</style>
