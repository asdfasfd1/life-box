<template>
  <div>
    <h2>📅 计划</h2>
    <el-card>
      <template #header><el-button type="primary" @click="dialogVisible = true">创建计划</el-button></template>
      <el-table :data="plans" stripe>
        <el-table-column prop="title" label="计划" />
        <el-table-column prop="planDate" label="日期" width="120" />
        <el-table-column label="倒计时" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.countdownDays > 0" type="warning">{{ row.countdownDays }}天</el-tag>
            <el-tag v-else-if="row.countdownDays === 0" type="success">今天</el-tag>
            <el-tag v-else type="info">已过期</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="budget" label="预算" width="100">
          <template #default="{ row }">{{ row.budget ? '¥' + row.budget : '-' }}</template>
        </el-table-column>
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-switch :model-value="row.status === 'done'" active-text="已去" inactive-text="待去" @change="toggleStatus(row)" />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button size="small" @click="editPlan(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deletePlan(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editing ? '编辑计划' : '创建计划'" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="计划名称"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="日期"><el-date-picker v-model="form.planDate" type="date" value-format="YYYY-MM-DD" /></el-form-item>
        <el-form-item label="预算"><el-input-number v-model="form.budget" :min="0" :precision="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="savePlan">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as plansApi from '../api/plans'
const plans = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, title: '', planDate: '', budget: 0 })
async function loadData() { try { plans.value = await plansApi.getPlans() } catch { ElMessage.error('加载计划数据失败') } }
function editPlan(row) { editing.value = true; form.value = { ...row }; dialogVisible.value = true }
async function savePlan() {
  try {
    if (editing.value) { await plansApi.updatePlan(form.value.id, form.value) } else { await plansApi.createPlan(form.value) }
    dialogVisible.value = false; editing.value = false; form.value = { id: null, title: '', planDate: '', budget: 0 }; loadData()
    ElMessage.success(editing.value ? '更新成功' : '创建成功')
  } catch { ElMessage.error('保存失败') }
}
async function toggleStatus(row) { try { await plansApi.togglePlanStatus(row.id, row.status === 'done' ? 'pending' : 'done'); loadData() } catch { ElMessage.error('操作失败') } }
async function deletePlan(id) { try { await plansApi.deletePlan(id); loadData() } catch { ElMessage.error('删除失败') } }
onMounted(loadData)
</script>
