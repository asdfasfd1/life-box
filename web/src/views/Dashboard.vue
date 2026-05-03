<template>
  <div>
    <h2>📊 仪表盘</h2>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>本月收支</template>
          <div v-if="summary">
            <p>支出：<span style="color: #f56c6c;">¥{{ summary.totalExpense }}</span></p>
            <p>收入：<span style="color: #67c23a;">¥{{ summary.totalIncome }}</span></p>
            <p v-if="summary.budgetAmount > 0">
              预算剩余：<span :style="{ color: summary.budgetUsagePercent > 80 ? '#f56c6c' : '#909399' }">
                ¥{{ summary.remaining }}
              </span>
            </p>
            <el-progress
              v-if="summary.budgetUsagePercent > 0"
              :percentage="Math.round(summary.budgetUsagePercent)"
              :status="summary.budgetUsagePercent >= 80 ? 'exception' : 'success'"
            />
          </div>
          <el-empty v-else description="暂无数据" />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header><span style="color: #e6a23c;">⚠️ 保修即将到期</span></template>
          <div v-if="warrantyItems.length > 0">
            <p v-for="item in warrantyItems" :key="item.id">{{ item.name }} - {{ item.purchaseDate }}</p>
          </div>
          <el-empty v-else description="暂无到期提醒" />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>😊 本周心情</template>
          <div style="text-align: center; font-size: 48px;">
            {{ weeklyMood > 0 ? getMoodEmoji(weeklyMood) : '-' }}
          </div>
          <div style="text-align: center;">均分：{{ weeklyMood > 0 ? weeklyMood.toFixed(1) : '--' }}</div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="8">
        <el-card>
          <template #header>📚 进行中项目</template>
          <div v-if="activeProjects.length > 0">
            <div v-for="p in activeProjects" :key="p.id" style="margin-bottom: 12px;">
              <span>{{ p.name }}</span>
              <el-progress :percentage="p.progress" :stroke-width="12" />
            </div>
          </div>
          <el-empty v-else description="暂无进行中项目" />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>📦 闲置物品</template>
          <div v-if="idleItems.length > 0">
            <el-tag v-for="item in idleItems" :key="item.id" style="margin: 4px;">{{ item.name }}</el-tag>
          </div>
          <el-empty v-else description="暂无闲置物品" />
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>👤 久未联系（{{ overdueContacts.length }}人）</template>
          <div v-if="overdueContacts.length > 0">
            <p v-for="c in overdueContacts" :key="c.id">
              {{ c.name }}（{{ c.relationship }}）- {{ c.monthsSinceLastContact }}个月未联系
            </p>
          </div>
          <el-empty v-else description="暂无久未联系" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as dashApi from '../api/dashboard'

const summary = ref(null)
const warrantyItems = ref([])
const idleItems = ref([])
const weeklyMood = ref(0)
const overdueContacts = ref([])
const activeProjects = ref([])

function getMoodEmoji(score) {
  const emojis = ['', '😢', '😟', '😐', '😊', '😄']
  return emojis[Math.round(score)] || '😐'
}

onMounted(async () => {
  try {
    const now = new Date()
    const month = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`
    summary.value = await dashApi.getMonthlySummary(month)
    warrantyItems.value = await dashApi.getWarrantyExpiring()
    idleItems.value = await dashApi.getIdleItems()
    weeklyMood.value = await dashApi.getWeeklyMoodAverage()
    overdueContacts.value = await dashApi.getOverdueContacts()
    activeProjects.value = await dashApi.getActiveLearningProjects()
  } catch {
    ElMessage.error('加载仪表盘数据失败')
  }
})
</script>
