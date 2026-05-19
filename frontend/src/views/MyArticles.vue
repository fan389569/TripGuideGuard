<template>
  <div class="my-page">
    <el-card style="max-width: 900px; margin: 0 auto;">
      <h2 style="margin-bottom: 20px;">我的攻略</h2>
      <el-table :data="articles" v-loading="loading" stripe>
        <el-table-column prop="title" label="标题" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === 'PENDING'" type="warning">待审核</el-tag>
            <el-tag v-else-if="row.status === 'APPROVED'" type="success">已通过</el-tag>
            <el-tag v-else type="danger">已拒绝</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="viewCount" label="浏览" width="80" />
        <el-table-column label="发布时间" width="170">
          <template #default="{ row }">{{ formatTime(row.createTime) }}</template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button size="small" @click="$router.push(`/article/${row.id}`)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination" v-if="total > pageSize" style="margin-top: 20px; text-align: center;">
        <el-pagination background layout="prev, pager, next" :total="total"
          :page-size="pageSize" v-model:current-page="pageNum" @current-change="loadData" />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
import { formatTime } from '../utils'

const articles = ref([])
const loading = ref(false)
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)

async function loadData() {
  loading.value = true
  try {
    const res = await api.get('/article/my', { params: { pageNum: pageNum.value, pageSize: pageSize.value } })
    articles.value = res.data.records
    total.value = res.data.total
  } catch {
  } finally {
    loading.value = false
  }
}

onMounted(loadData)
</script>
