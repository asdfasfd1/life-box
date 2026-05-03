<template>
  <div>
    <h2>📦 物品管理</h2>
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6"><el-card><div class="alert-card"><div class="alert-title">保修到期提醒</div><div class="alert-count" style="color: #e6a23c;">{{ warrantyItems.length }}</div></div></el-card></el-col>
      <el-col :span="6"><el-card><div class="alert-card"><div class="alert-title">闲置物品</div><div class="alert-count" style="color: #909399;">{{ idleItems.length }}</div></div></el-card></el-col>
    </el-row>
    <el-card>
      <template #header><el-button type="primary" @click="dialogVisible = true">添加物品</el-button></template>
      <el-table :data="items" stripe style="width: 100%;">
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="purchaseDate" label="购买日期" width="120" />
        <el-table-column prop="price" label="价格" width="100" />
        <el-table-column label="保修到期" width="120">
          <template #default="{ row }">
            <span v-if="row.warrantyMonths">{{ row.purchaseDate ? getWarrantyEnd(row) : '-' }}</span>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="isIdle" label="闲置" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.isIdle" type="info">闲置</el-tag>
            <el-tag v-else type="success">在用</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-button size="small" @click="editItem(row)">编辑</el-button>
            <el-button size="small" type="primary" @click="toggleIdle(row)">{{ row.isIdle ? '标记在用' : '标记闲置' }}</el-button>
            <el-button size="small" type="danger" @click="deleteItem(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editing ? '编辑物品' : '添加物品'" width="400px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="购买日期"><el-date-picker v-model="form.purchaseDate" type="date" value-format="YYYY-MM-DD" /></el-form-item>
        <el-form-item label="价格"><el-input-number v-model="form.price" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="保修期限"><el-input-number v-model="form.warrantyMonths" :min="0" /> 个月</el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveItem">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as itemsApi from '../api/items'

const items = ref([])
const warrantyItems = ref([])
const idleItems = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, name: '', purchaseDate: '', price: 0, warrantyMonths: 0 })

function getWarrantyEnd(row) {
  if (!row.purchaseDate || !row.warrantyMonths) return '-'
  const d = new Date(row.purchaseDate)
  d.setMonth(d.getMonth() + row.warrantyMonths)
  return d.toISOString().slice(0, 10)
}

async function loadData() {
  try {
    items.value = await itemsApi.getItems()
    warrantyItems.value = await itemsApi.getWarrantyExpiring()
    idleItems.value = await itemsApi.getIdleItems()
  } catch { ElMessage.error('加载物品数据失败') }
}

function editItem(row) { editing.value = true; form.value = { ...row }; dialogVisible.value = true }
async function toggleIdle(row) { try { await itemsApi.updateItem(row.id, { ...row, isIdle: !row.isIdle }); loadData() } catch { ElMessage.error('操作失败') } }
async function saveItem() {
  try {
    if (editing.value) { await itemsApi.updateItem(form.value.id, form.value) } else { await itemsApi.createItem(form.value) }
    dialogVisible.value = false; editing.value = false; form.value = { id: null, name: '', purchaseDate: '', price: 0, warrantyMonths: 0 }; loadData()
    ElMessage.success(editing.value ? '更新成功' : '添加成功')
  } catch { ElMessage.error('保存失败') }
}
async function deleteItem(id) { try { await itemsApi.deleteItem(id); loadData() } catch { ElMessage.error('删除失败') } }

onMounted(loadData)
</script>

<style scoped>
.alert-card { text-align: center; }
.alert-title { font-size: 14px; color: #909399; }
.alert-count { font-size: 32px; font-weight: bold; margin-top: 8px; }
</style>
