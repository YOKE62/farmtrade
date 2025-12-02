<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup lang="ts">
// 可以留空或添加全局逻辑
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background-color: #f5f7fa;
}

#app {
  min-height: 100vh;
}
</style>