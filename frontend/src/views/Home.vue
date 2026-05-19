<template>
  <div>
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索攻略..." clearable style="width: 400px"
        @keyup.enter="search" />
      <el-button type="primary" @click="search">搜索</el-button>
    </div>
    <div v-loading="loading">
      <div v-if="articles.length === 0" class="empty">暂无攻略</div>
      <el-row :gutter="20">
        <el-col :span="6" v-for="item in articles" :key="item.id">
          <el-card :body-style="{ padding: '0px' }" class="article-card" @click="$router.push(`/article/${item.id}`)">
            <div class="card-cover" :style="{ background: randomColor() }"></div>
            <div class="card-body">
              <h3 class="card-title">{{ item.title }}</h3>
              <p class="card-summary">{{ item.summary || item.content?.substring(0, 50) + '...' }}</p>
              <div class="card-footer">
                <span>{{ formatTime(item.createTime) }}</span>
                <span>{{ item.viewCount }} 次浏览</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      <div class="pagination" v-if="total > pageSize">
        <el-pagination background layout="prev, pager, next" :total="total"
          :page-size="pageSize" v-model:current-page="pageNum" @current-change="loadData" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
import { formatTime } from '../utils'

const articles = ref([])
const loading = ref(false)
const keyword = ref('')
const pageNum = ref(1)
const pageSize = ref(8)
const total = ref(0)

function randomColor() {
  const colors = ['#409eff', '#67c23a', '#e6a23c', '#f56c6c', '#909399', '#8e44ad', '#16a085', '#d35400']
  return colors[Math.floor(Math.random() * colors.length)]
}

async function loadData() {
  loading.value = true
  try {
    const res = await api.get('/article/list', { params: { pageNum: pageNum.value, pageSize: pageSize.value, keyword: keyword.value } })
    articles.value = res.data.records
    total.value = res.data.total
  } catch {
  } finally {
    loading.value = false
  }
}

function search() {
  pageNum.value = 1
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.search-bar { display: flex; gap: 10px; margin-bottom: 20px; justify-content: center; }
.article-card { cursor: pointer; margin-bottom: 20px; transition: transform 0.2s; }
.article-card:hover { transform: translateY(-4px); }
.card-cover { height: 120px; }
.card-body { padding: 14px; }
.card-title { font-size: 16px; margin-bottom: 8px; }
.card-summary { color: #909399; font-size: 13px; margin-bottom: 10px; min-height: 36px; }
.card-footer { display: flex; justify-content: space-between; font-size: 12px; color: #c0c4cc; }
.pagination { display: flex; justify-content: center; margin-top: 20px; }
.empty { text-align: center; padding: 80px 0; color: #909399; font-size: 16px; }
</style>
