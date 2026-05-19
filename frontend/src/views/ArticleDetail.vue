<template>
  <div class="detail-page" v-loading="loading">
    <el-card v-if="article" style="max-width: 800px; margin: 0 auto;">
      <h1 class="article-title">{{ article.title }}</h1>
      <div class="article-meta">
        <span>发布于 {{ formatTime(article.createTime) }}</span>
        <span>{{ article.viewCount }} 次浏览</span>
        <el-tag v-if="article.status === 'PENDING'" type="warning">待审核</el-tag>
        <el-tag v-else-if="article.status === 'REJECTED'" type="danger">已拒绝</el-tag>
      </div>
      <div v-if="article.status === 'REJECTED' && article.rejectReason" class="reject-reason">
        <strong>拒绝原因：</strong>{{ article.rejectReason }}
      </div>
      <el-divider />
      <div class="article-content">{{ article.content }}</div>
    </el-card>
    <div v-else class="empty">文章不存在</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import api from '../api'
import { formatTime } from '../utils'

const route = useRoute()
const article = ref(null)
const loading = ref(false)

onMounted(async () => {
  loading.value = true
  try {
    const res = await api.get(`/article/detail/${route.params.id}`)
    article.value = res.data
  } catch {
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.detail-page { padding: 10px; }
.article-title { font-size: 24px; margin-bottom: 10px; }
.article-meta { display: flex; gap: 20px; color: #909399; font-size: 13px; }
.article-content { font-size: 15px; line-height: 1.8; white-space: pre-wrap; }
.reject-reason { margin-top: 10px; padding: 10px; background: #fef0f0; border-radius: 4px; color: #f56c6c; }
.empty { text-align: center; padding: 80px 0; color: #909399; }
</style>
