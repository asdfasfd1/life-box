<template>
  <div>
    <h2>🏃 健康</h2>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>😴 睡眠记录</template>
          <el-form :model="sleepForm" inline>
            <el-form-item label="日期"><el-date-picker v-model="sleepForm.date" type="date" value-format="YYYY-MM-DD" /></el-form-item>
            <el-form-item label="小时"><el-input-number v-model="sleepForm.hours" :min="0" :max="24" :precision="1" :step="0.5" /></el-form-item>
            <el-form-item><el-button type="primary" @click="saveSleep">记录</el-button></el-form-item>
          </el-form>
          <el-table :data="sleepRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="hours" label="时长(h)" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>⚖️ 体重记录</template>
          <el-form :model="weightForm" inline>
            <el-form-item label="日期"><el-date-picker v-model="weightForm.date" type="date" value-format="YYYY-MM-DD" /></el-form-item>
            <el-form-item label="体重(kg)"><el-input-number v-model="weightForm.weight" :min="20" :max="300" :precision="1" :step="0.1" /></el-form-item>
            <el-form-item><el-button type="primary" @click="saveWeight">记录</el-button></el-form-item>
          </el-form>
          <el-table :data="weightRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="weight" label="体重(kg)" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <template #header>🔥 热量摄入</template>
          <el-form :model="calorieForm" inline>
            <el-form-item label="日期"><el-date-picker v-model="calorieForm.date" type="date" value-format="YYYY-MM-DD" /></el-form-item>
            <el-form-item label="千卡"><el-input-number v-model="calorieForm.calories" :min="0" :max="10000" /></el-form-item>
            <el-form-item><el-button type="primary" @click="saveCalorie">记录</el-button></el-form-item>
          </el-form>
          <el-table :data="calorieRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="calories" label="千卡" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>📝 每日健康自评</template>
          <el-form :model="ratingForm" inline>
            <el-form-item label="日期"><el-date-picker v-model="ratingForm.date" type="date" value-format="YYYY-MM-DD" /></el-form-item>
            <el-form-item label="评分"><el-rate v-model="ratingForm.rating" :max="5" show-score /></el-form-item>
            <el-form-item><el-button type="primary" @click="saveRating">记录</el-button></el-form-item>
          </el-form>
          <el-table :data="ratingRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column label="评分"><template #default="{ row }"><el-rate :model-value="row.rating" :max="5" disabled /></template></el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as healthApi from '../api/health'

const sleepForm = ref({ date: new Date().toISOString().slice(0, 10), hours: 8 })
const weightForm = ref({ date: new Date().toISOString().slice(0, 10), weight: 70 })
const calorieForm = ref({ date: new Date().toISOString().slice(0, 10), calories: 2000 })
const ratingForm = ref({ date: new Date().toISOString().slice(0, 10), rating: 3 })
const sleepRecords = ref([])
const weightRecords = ref([])
const calorieRecords = ref([])
const ratingRecords = ref([])

async function loadData() {
  try {
    sleepRecords.value = await healthApi.getSleep()
    weightRecords.value = await healthApi.getWeight()
    calorieRecords.value = await healthApi.getCalorie()
    ratingRecords.value = await healthApi.getRating()
  } catch { ElMessage.error('加载健康数据失败') }
}
async function saveSleep() { try { await healthApi.saveSleep(sleepForm.value); sleepRecords.value = await healthApi.getSleep(); ElMessage.success('记录成功') } catch { ElMessage.error('保存失败') } }
async function saveWeight() { try { await healthApi.saveWeight(weightForm.value); weightRecords.value = await healthApi.getWeight(); ElMessage.success('记录成功') } catch { ElMessage.error('保存失败') } }
async function saveCalorie() { try { await healthApi.saveCalorie(calorieForm.value); calorieRecords.value = await healthApi.getCalorie(); ElMessage.success('记录成功') } catch { ElMessage.error('保存失败') } }
async function saveRating() { try { await healthApi.saveRating(ratingForm.value); ratingRecords.value = await healthApi.getRating(); ElMessage.success('记录成功') } catch { ElMessage.error('保存失败') } }

onMounted(loadData)
</script>
