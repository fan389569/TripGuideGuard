<template>
  <div class="admin-page">
    <el-card style="max-width: 1000px; margin: 0 auto;">
      <h2 style="margin-bottom: 20px;">审核管理 - 待审核攻略</h2>
      <el-table :data="articles" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="title" label="标题" />
        <el-table-column label="发布时间" width="170">
          <template #default="{ row }">{{ formatTime(row.createTime) }}</template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="success" size="small" @click="approve(row.id)">通过</el-button>
            <el-button type="danger" size="small" @click="showReject(row)">拒绝</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination" v-if="total > pageSize" style="margin-top: 20px; text-align: center;">
        <el-pagination background layout="prev, pager, next" :total="total"
          :page-size="pageSize" v-model:current-page="pageNum" @current-change="loadData" />
      </div>
    </el-card>

    <el-dialog v-model="rejectDialog.visible" title="拒绝原因" width="400px">
      <el-input v-model="rejectDialog.reason" type="textarea" :rows="3" placeholder="请输入拒绝原因" />
      <template #footer>
        <el-button @click="rejectDialog.visible = false">取消</el-button>
        <el-button type="danger" @click="doReject">确认拒绝</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
import { formatTime } from '../utils'
import { ElMessage } from 'element-plus'

const articles = ref([])
const loading = ref(false)
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const rejectDialog = ref({ visible: false, reason: '', articleId: null })

async function loadData() {
  loading.value = true
  try {
    const res = await api.get('/admin/articles/pending', { params: { pageNum: pageNum.value, pageSize: pageSize.value } })
    articles.value = res.data.records
    total.value = res.data.total
  } catch {
  } finally {
    loading.value = false
  }
}

async function approve(id) {
  await api.post(`/admin/articles/approve/${id}`)
  ElMessage.success('已通过')
  loadData()
}

function showReject(row) {
  rejectDialog.value = { visible: true, reason: '', articleId: row.id }
}

async function doReject() {
  await api.post(`/admin/articles/reject/${rejectDialog.value.articleId}`, { reason: rejectDialog.value.reason })
  ElMessage.success('已拒绝')
  rejectDialog.value.visible = false
  loadData()
}

onMounted(loadData)
</script>
