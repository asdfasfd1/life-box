<template>
  <div>
    <h2>😊 心情</h2>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>今日心情</template>
          <div style="text-align: center; padding: 20px;">
            <div style="font-size: 64px; margin-bottom: 10px;">{{ todayRecord ? getEmoji(todayRecord.score) : '-' }}</div>
            <el-rate v-model="todayScore" :max="5" @change="saveTodayMood" />
            <div style="margin-top: 10px; color: #909399;">点击星星记录今日心情</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>本周均分</template>
          <div style="text-align: center; padding: 20px;">
            <div style="font-size: 64px;">{{ weeklyAvg > 0 ? getEmoji(Math.round(weeklyAvg)) : '-' }}</div>
            <div style="font-size: 24px;">{{ weeklyAvg > 0 ? weeklyAvg.toFixed(1) : '--' }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>月选择</template>
          <el-date-picker v-model="currentMonth" type="month" value-format="YYYY-MM" @change="loadMonthData" style="width: 100%;" />
        </el-card>
      </el-col>
    </el-row>
    <el-card style="margin-top: 20px;">
      <template #header>{{ currentMonth }} 心情日历</template>
      <div style="display: flex; flex-wrap: wrap; gap: 8px;">
        <div v-for="day in daysInMonth" :key="day"
          :style="{ width: '40px', height: '40px', display: 'flex', alignItems: 'center', justifyContent: 'center', borderRadius: '8px', backgroundColor: getDayColor(day), color: '#fff', fontWeight: 'bold', fontSize: '14px' }">
          {{ day }}
        </div>
      </div>
    </el-card>
  </div>
</template>
<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as moodApi from '../api/mood'
const todayRecord = ref(null)
const todayScore = ref(0)
const weeklyAvg = ref(0)
const currentMonth = ref(new Date().toISOString().slice(0, 7))
const monthRecords = ref([])
const daysInMonth = computed(() => { const [y, m] = currentMonth.value.split('-').map(Number); return new Date(y, m, 0).getDate() })
function getEmoji(score) { const emojis = ['', '😢', '😟', '😐', '😊', '😄']; return emojis[score] || '😐' }
function getDayColor(day) {
  const [y, m] = currentMonth.value.split('-').map(Number)
  const dateStr = `${y}-${String(m).padStart(2, '0')}-${String(day).padStart(2, '0')}`
  const record = monthRecords.value.find(r => r.date === dateStr)
  if (!record) return '#ebeef5'
  const colors = ['', '#e74c3c', '#e67e22', '#f1c40f', '#2ecc71', '#27ae60']
  return colors[record.score] || '#ebeef5'
}
async function saveTodayMood(score) {
  try {
    await moodApi.saveMood({ date: new Date().toISOString().slice(0, 10), score })
    await loadMonthData(); weeklyAvg.value = await moodApi.getWeeklyAverage()
    ElMessage.success('已记录')
  } catch { ElMessage.error('保存失败') }
}
async function loadMonthData() {
  try {
    const [y, m] = currentMonth.value.split('-').map(Number)
    monthRecords.value = await moodApi.getMoodByMonth(y, m)
    const todayStr = new Date().toISOString().slice(0, 10)
    todayRecord.value = monthRecords.value.find(r => r.date === todayStr) || null
    todayScore.value = todayRecord.value ? todayRecord.value.score : 0
  } catch { ElMessage.error('加载心情数据失败') }
}
onMounted(async () => { await loadMonthData(); weeklyAvg.value = await moodApi.getWeeklyAverage() })
</script>
