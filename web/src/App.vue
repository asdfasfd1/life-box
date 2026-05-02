<template>
  <el-container style="min-height: 100vh;">
    <el-aside width="220px">
      <el-menu
        :router="true"
        :default-active="route.path"
        style="height: 100vh; overflow-y: auto;"
      >
        <div style="padding: 20px; text-align: center; font-size: 20px; font-weight: bold; border-bottom: 1px solid #dcdfe6;">
          🏠 生活盒
        </div>
        <el-menu-item index="/">
          <el-icon><DataBoard /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/accounting">
          <el-icon><Money /></el-icon>
          <span>记账</span>
        </el-menu-item>
        <el-menu-item index="/items">
          <el-icon><Box /></el-icon>
          <span>物品管理</span>
        </el-menu-item>
        <el-menu-item index="/health">
          <el-icon><Heartbeat /></el-icon>
          <span>健康</span>
        </el-menu-item>
        <el-menu-item index="/plans">
          <el-icon><Calendar /></el-icon>
          <span>计划</span>
        </el-menu-item>
        <el-menu-item index="/mood">
          <el-icon><Smile /></el-icon>
          <span>心情</span>
        </el-menu-item>
        <el-menu-item index="/time">
          <el-icon><Clock /></el-icon>
          <span>时间开销</span>
        </el-menu-item>
        <el-menu-item index="/learning">
          <el-icon><Reading /></el-icon>
          <span>技能/兴趣</span>
        </el-menu-item>
        <el-menu-item index="/contacts">
          <el-icon><User /></el-icon>
          <span>关系维护</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="height: 50px; line-height: 50px; border-bottom: 1px solid #dcdfe6; font-size: 18px; padding: 0 20px;">
        生活盒 · LifeBox
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute } from 'vue-router'
const route = useRoute()
</script>

<style>
body { margin: 0; font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Microsoft YaHei', sans-serif; }
</style>
