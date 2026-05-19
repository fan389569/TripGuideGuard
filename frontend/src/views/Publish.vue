<template>
  <div class="publish-page">
    <el-card style="max-width: 800px; margin: 0 auto;">
      <h2 style="margin-bottom: 20px;">发布攻略</h2>
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" placeholder="请输入攻略标题" />
        </el-form-item>
        <el-form-item label="摘要">
          <el-input v-model="form.summary" type="textarea" :rows="2" placeholder="请输入攻略摘要（选填）" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form.content" type="textarea" :rows="10" placeholder="请输入攻略详细内容" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="publish" :loading="loading">发布</el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const loading = ref(false)
const form = ref({ title: '', summary: '', content: '', coverImage: '' })

async function publish() {
  if (!form.value.title || !form.value.content) {
    ElMessage.warning('请填写标题和内容')
    return
  }
  loading.value = true
  try {
    await api.post('/article/publish', form.value)
    ElMessage.success('发布成功，等待审核')
    router.push('/my-articles')
  } catch { /* 错误已在拦截器中处理 */ } finally {
    loading.value = false
  }
}
</script>
