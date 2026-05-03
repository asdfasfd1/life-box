<template>
  <div>
    <h2>📚 技能/兴趣</h2>
    <el-card>
      <template #header><el-button type="primary" @click="dialogVisible = true">创建学习项目</el-button></template>
      <el-table :data="projects" stripe>
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.type === 'book'" type="primary">书籍</el-tag>
            <el-tag v-else-if="row.type === 'course'" type="success">课程</el-tag>
            <el-tag v-else-if="row.type === 'skill'" type="warning">技能</el-tag>
            <span v-else>{{ row.type }}</span>
          </template>
        </el-table-column>
        <el-table-column label="进度" width="250">
          <template #default="{ row }"><el-progress :percentage="row.progress" :stroke-width="15" /></template>
        </el-table-column>
        <el-table-column prop="isActive" label="状态" width="80">
          <template #default="{ row }"><el-tag v-if="row.isActive" type="success">进行中</el-tag><el-tag v-else type="info">已完成</el-tag></template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }"><el-button size="small" @click="editProject(row)">编辑</el-button><el-button size="small" type="danger" @click="removeProject(row.id)">删除</el-button></template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editing ? '编辑项目' : '创建学习项目'" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="类型"><el-select v-model="form.type" style="width: 200px;"><el-option label="书籍" value="book" /><el-option label="课程" value="course" /><el-option label="技能" value="skill" /></el-select></el-form-item>
        <el-form-item label="进度"><el-slider v-model="form.progress" :min="0" :max="100" show-input /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="saveProject">保存</el-button></template>
    </el-dialog>
  </div>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as learningApi from '../api/learning'
const projects = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, name: '', type: 'book', progress: 0 })
async function loadData() { try { projects.value = await learningApi.getProjects() } catch { ElMessage.error('加载数据失败') } }
function editProject(row) { editing.value = true; form.value = { ...row }; dialogVisible.value = true }
async function saveProject() {
  try {
    if (editing.value) { await learningApi.updateProject(form.value.id, form.value) } else { await learningApi.createProject(form.value) }
    dialogVisible.value = false; editing.value = false; form.value = { id: null, name: '', type: 'book', progress: 0 }; loadData()
    ElMessage.success(editing.value ? '更新成功' : '创建成功')
  } catch { ElMessage.error('保存失败') }
}
async function removeProject(id) { try { await learningApi.deleteProject(id); loadData() } catch { ElMessage.error('删除失败') } }
onMounted(loadData)
</script>
