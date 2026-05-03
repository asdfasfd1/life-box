<template>
  <div>
    <h2>👤 关系维护</h2>
    <el-card>
      <template #header><el-button type="primary" @click="dialogVisible = true">添加联系人</el-button></template>
      <el-table :data="contacts" stripe>
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="relationship" label="关系" width="120" />
        <el-table-column prop="lastContactDate" label="上次联系" width="130" />
        <el-table-column label="未联系" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.monthsSinceLastContact >= 3" type="danger">{{ row.monthsSinceLastContact }}个月</el-tag>
            <span v-else>{{ row.monthsSinceLastContact }}个月</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" type="success" @click="recordedContact(row)">联系过了</el-button>
            <el-button size="small" @click="editContact(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="removeContact(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editing ? '编辑联系人' : '添加联系人'" width="400px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="关系"><el-input v-model="form.relationship" placeholder="朋友/家人/同事..." /></el-form-item>
        <el-form-item label="上次联系日期"><el-date-picker v-model="form.lastContactDate" type="date" value-format="YYYY-MM-DD" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="saveContact">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as contactsApi from '../api/contacts'
const contacts = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, name: '', relationship: '', lastContactDate: '' })
async function loadData() { try { contacts.value = await contactsApi.getContacts() } catch { ElMessage.error('加载联系人数据失败') } }
function editContact(row) { editing.value = true; form.value = { ...row }; dialogVisible.value = true }
async function saveContact() {
  try {
    if (editing.value) { await contactsApi.updateContact(form.value.id, form.value) } else { await contactsApi.createContact(form.value) }
    dialogVisible.value = false; editing.value = false; form.value = { id: null, name: '', relationship: '', lastContactDate: '' }; loadData()
    ElMessage.success(editing.value ? '更新成功' : '添加成功')
  } catch { ElMessage.error('保存失败') }
}
async function recordedContact(row) { try { await contactsApi.recordContact(row.id); loadData(); ElMessage.success('已记录') } catch { ElMessage.error('操作失败') } }
async function removeContact(id) { try { await contactsApi.deleteContact(id); loadData() } catch { ElMessage.error('删除失败') } }
onMounted(loadData)
</script>
