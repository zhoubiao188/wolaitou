<template>
  <div class="continer">
    <header>
      <AdminNav/>
    </header>
    <div class="menu">
      <Menu/>
    </div>
    <footer>
      <Footer/>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'List',
  components: {
    AdminNav: () => import('../components/Nav'),
    Menu: () => import('../components/Menu'),
    Footer: () => import('../../home/components/HomeFooter')
  }
}
</script>

<style scoped>
</style>
