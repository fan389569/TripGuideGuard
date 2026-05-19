<template>
  <div id="app">
    <el-container>
      <el-header class="header">
        <div class="header-left">
          <router-link to="/" class="logo">TripGuideGuard</router-link>
          <router-link to="/" class="nav-link" :class="{ active: isActive('/') }">首页</router-link>
          <router-link to="/my-articles" class="nav-link" v-if="isLoggedIn" :class="{ active: isActive('/my-articles') }">我的攻略</router-link>
          <router-link to="/publish" class="nav-link" v-if="isLoggedIn" :class="{ active: isActive('/publish') }">发布攻略</router-link>
          <router-link to="/admin" class="nav-link" v-if="isAdmin" :class="{ active: isActive('/admin') }">审核管理</router-link>
        </div>
        <div class="header-right">
          <template v-if="isLoggedIn">
            <span class="user-info">{{ nickname }}</span>
            <el-button type="danger" size="small" @click="logout">退出</el-button>
          </template>
          <template v-else>
            <el-button size="small" @click="$router.push('/login')">登录</el-button>
            <el-button type="primary" size="small" @click="$router.push('/register')">注册</el-button>
          </template>
        </div>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const isLoggedIn = ref(!!localStorage.getItem('token'))
const nickname = ref(localStorage.getItem('nickname') || '')
const isAdmin = ref(localStorage.getItem('role') === 'ADMIN')

function isActive(path) {
  return route.path === path || (path !== '/' && route.path.startsWith(path))
}

watch(() => route.path, () => {
  isLoggedIn.value = !!localStorage.getItem('token')
  nickname.value = localStorage.getItem('nickname') || ''
  isAdmin.value = localStorage.getItem('role') === 'ADMIN'
})

function logout() {
  localStorage.removeItem('token')
  localStorage.removeItem('nickname')
  localStorage.removeItem('role')
  isLoggedIn.value = false
  isAdmin.value = false
  router.push('/')
}
</script>

<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: 'Microsoft YaHei', sans-serif; background: #f5f7fa; }
.header { display: flex; align-items: center; justify-content: space-between; background: #fff; border-bottom: 1px solid #e4e7ed; padding: 0 20px; height: 60px; }
.header-left { display: flex; align-items: center; gap: 4px; }
.logo { font-size: 20px; font-weight: bold; color: #409eff; text-decoration: none; margin-right: 20px; }
.nav-link { text-decoration: none; color: #606266; padding: 0 14px; height: 60px; line-height: 60px; font-size: 14px; }
.nav-link:hover { color: #409eff; }
.nav-link.active { color: #409eff; border-bottom: 2px solid #409eff; }
.header-right { display: flex; align-items: center; gap: 10px; }
.user-info { color: #606266; }
.el-main { min-height: calc(100vh - 60px); padding: 20px; }
</style>
