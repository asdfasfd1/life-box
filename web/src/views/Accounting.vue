<template>
  <div>
    <h2>💰 记账</h2>
    <el-card style="margin-bottom: 20px;">
      <template #header>本月概览</template>
      <el-row :gutter="20" v-if="summary">
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">总支出</div>
            <div class="stat-value" style="color: #f56c6c;">¥{{ summary.totalExpense }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">总收入</div>
            <div class="stat-value" style="color: #67c23a;">¥{{ summary.totalIncome }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">预算</div>
            <div class="stat-value">¥{{ summary.budgetAmount }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">剩余</div>
            <div class="stat-value" :style="{ color: summary.budgetUsagePercent >= 80 ? '#f56c6c' : '#67c23a' }">
              ¥{{ summary.remaining }}
            </div>
          </div>
        </el-col>
      </el-row>
      <el-progress v-if="summary && summary.budgetAmount > 0" :percentage="Math.round(summary.budgetUsagePercent)" :status="summary.budgetUsagePercent >= 80 ? 'exception' : 'success'" style="margin-top: 10px;" />
      <div v-if="summary && summary.budgetUsagePercent >= 80" style="color: #f56c6c; margin-top: 8px;">
        ⚠️ 预算使用已超过80%，请注意控制支出
      </div>
    </el-card>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header><span>快速记账</span></template>
          <el-form :model="form" label-width="80px">
            <el-form-item label="金额">
              <el-input-number v-model="form.amount" :min="0.01" :precision="2" style="width: 200px;" />
            </el-form-item>
            <el-form-item label="分类">
              <el-select v-model="form.categoryId" placeholder="选择分类" style="width: 200px;">
                <el-option v-for="cat in categories" :key="cat.id" :label="cat.name" :value="cat.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="日期">
              <el-date-picker v-model="form.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="备注">
              <el-input v-model="form.note" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitTransaction">保存</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header><span>设置预算</span></template>
          <el-form :model="budgetForm" label-width="80px">
            <el-form-item label="月份">
              <el-date-picker v-model="budgetForm.month" type="month" value-format="YYYY-MM" @change="loadBudget" />
            </el-form-item>
            <el-form-item label="预算金额">
              <el-input-number v-model="budgetForm.amount" :min="0" :precision="2" style="width: 200px;" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitBudget">设置预算</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>
    <el-card style="margin-top: 20px;">
      <template #header><span>交易记录</span></template>
      <el-table :data="transactions" stripe style="width: 100%;">
        <el-table-column prop="date" label="日期" width="120" />
        <el-table-column label="分类" width="100">
          <template #default="{ row }">{{ row.category?.name }}</template>
        </el-table-column>
        <el-table-column prop="amount" label="金额" width="120">
          <template #default="{ row }">
            <span :style="{ color: row.category?.isExpense ? '#f56c6c' : '#67c23a' }">
              {{ row.category?.isExpense ? '-' : '+' }}¥{{ row.amount }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="note" label="备注" />
        <el-table-column label="操作" width="80">
          <template #default="{ row }">
            <el-button type="danger" size="small" @click="removeTransaction(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as accApi from '../api/accounting'

const categories = ref([])
const transactions = ref([])
const summary = ref(null)
const form = ref({ amount: 0, categoryId: null, date: new Date().toISOString().slice(0, 10), note: '' })
const budgetForm = ref({ month: new Date().toISOString().slice(0, 7), amount: 0 })

async function loadData() {
  try {
    const month = budgetForm.value.month
    summary.value = await accApi.getMonthlySummary(month)
    transactions.value = await accApi.getTransactions()
    categories.value = await accApi.getCategories()
  } catch {
    ElMessage.error('加载数据失败')
  }
}

async function loadBudget() {
  try {
    const budget = await accApi.getBudget(budgetForm.value.month)
    budgetForm.value.amount = budget.amount
  } catch { budgetForm.value.amount = 0 }
  summary.value = await accApi.getMonthlySummary(budgetForm.value.month)
  transactions.value = await accApi.getTransactions()
}

async function submitTransaction() {
  try {
    await accApi.createTransaction({
      amount: form.value.amount,
      category: { id: form.value.categoryId },
      date: form.value.date,
      note: form.value.note
    })
    form.value.amount = 0; form.value.note = ''
    ElMessage.success('记录成功')
    loadData()
  } catch {
    ElMessage.error('保存失败')
  }
}

async function removeTransaction(id) { try { await accApi.deleteTransaction(id); loadData() } catch { ElMessage.error('删除失败') } }
async function submitBudget() { try { await accApi.setBudget({ month: budgetForm.value.month, amount: budgetForm.value.amount }); ElMessage.success('预算已设置'); loadData() } catch { ElMessage.error('设置预算失败') } }

onMounted(loadData)
</script>

<style scoped>
.stat-item { text-align: center; }
.stat-label { font-size: 14px; color: #909399; }
.stat-value { font-size: 24px; font-weight: bold; margin-top: 4px; }
</style>
