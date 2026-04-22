<!-- 【负责人】Member A（布局与导航） -->
<!-- 【核心职责】根布局、主导航与页面出口 -->
<script setup>
</script>

<template>
  <div class="app">
    <header class="nav">
      <strong class="brand">MSc Admission</strong>
      <nav class="links">
        <router-link to="/programs">Programs</router-link>
        <router-link to="/apply">Apply</router-link>
        <router-link to="/admin">Admin</router-link>
        <router-link to="/statistics">Statistics</router-link>
      </nav>
    </header>
    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<style scoped>
.app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.nav {
  display: flex;
  align-items: center;
  gap: 1.5rem;
  padding: 0.75rem 1.25rem;
  border-bottom: 1px solid var(--border, #e5e7eb);
  background: var(--surface, #fff);
}
.brand {
  font-size: 1rem;
}
.links {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
}
.links a {
  color: inherit;
  text-decoration: none;
  font-size: 0.9rem;
}
.links a.router-link-active {
  font-weight: 600;
  text-decoration: underline;
}
.main {
  flex: 1;
  padding: 0.5rem 0;
}
</style>
