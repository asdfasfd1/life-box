<template>
  <div>
    <h2>⏰ 时间开销</h2>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>每日记录<el-date-picker v-model="currentDate" type="date" value-format="YYYY-MM-DD" @change="loadDayData" style="width: 140px; margin-left: 10px;" /></template>
          <el-form :model="form" inline>
            <el-form-item label="类别"><el-select v-model="form.category" style="width: 120px;"><el-option label="工作" value="工作" /><el-option label="睡眠" value="睡眠" /><el-option label="娱乐" value="娱乐" /><el-option label="其他" value="其他" /></el-select></el-form-item>
            <el-form-item label="小时"><el-input-number v-model="form.hours" :min="0.5" :max="24" :step="0.5" :precision="1" /></el-form-item>
            <el-form-item><el-button type="primary" @click="saveRecord">添加</el-button></el-form-item>
          </el-form>
          <el-table :data="dayRecords" size="small">
            <el-table-column prop="category" label="类别" width="100" />
            <el-table-column prop="hours" label="小时" width="100" />
            <el-table-column label="操作" width="80"><template #default="{ row }"><el-button size="small" type="danger" @click="removeRecord(row.id)">删除</el-button></template></el-table-column>
          </el-table>
          <div style="margin-top: 10px; color: #909399;">合计：{{ totalHours }}小时</div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>24小时分布</template>
          <div ref="ringChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-card style="margin-top: 20px;">
      <template #header>本周时间占比统计</template>
      <div ref="barChart" style="height: 300px;"></div>
    </el-card>
  </div>
</template>
<script setup>
import { ref, computed, onMounted, watch, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import * as echarts from 'echarts'
import * as timeApi from '../api/time'
const currentDate = ref(new Date().toISOString().slice(0, 10))
const dayRecords = ref([])
const weeklyStats = ref([])
const ringChart = ref(null)
const barChart = ref(null)
const form = ref({ category: '工作', hours: 8 })
const totalHours = computed(() => dayRecords.value.reduce((s, r) => s + r.hours, 0))
async function loadDayData() {
  try {
    dayRecords.value = await timeApi.getTimeRecords(currentDate.value)
    weeklyStats.value = await timeApi.getWeeklyStats()
    nextTick(initCharts)
  } catch { ElMessage.error('加载时间数据失败') }
}
async function saveRecord() { try { await timeApi.saveTimeRecord({ date: currentDate.value, category: form.value.category, hours: form.value.hours }); loadDayData() } catch { ElMessage.error('保存失败') } }
async function removeRecord(id) { try { await timeApi.deleteTimeRecord(id); loadDayData() } catch { ElMessage.error('删除失败') } }
function initCharts() {
  if (ringChart.value) {
    const ring = echarts.init(ringChart.value)
    const ringData = dayRecords.value.map(r => ({ name: r.category, value: r.hours }))
    ring.setOption({ tooltip: { trigger: 'item' }, series: [{ type: 'pie', radius: ['40%', '70%'], data: ringData.length > 0 ? ringData : [{ name: '无数据', value: 1 }], label: { show: true } }] })
  }
  if (barChart.value) {
    const bar = echarts.init(barChart.value)
    const categories = [...new Set(weeklyStats.value.map(s => s[0]))]
    const data = categories.map(c => { const found = weeklyStats.value.find(s => s[0] === c); return { name: c, value: found ? found[1] : 0 } })
    bar.setOption({ tooltip: { trigger: 'axis' }, xAxis: { type: 'category', data: data.map(d => d.name) }, yAxis: { type: 'value', name: '小时' }, series: [{ type: 'bar', data: data.map(d => d.value) }] })
  }
}
watch(ringChart, () => { if (ringChart.value) nextTick(initCharts) })
watch(barChart, () => { if (barChart.value) nextTick(initCharts) })
onMounted(loadDayData)
</script>
