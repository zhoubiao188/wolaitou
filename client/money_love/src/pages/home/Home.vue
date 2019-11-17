<template>
  <div>
    <my-header></my-header>
    <home-swiper></home-swiper>
    <home-produce></home-produce>
     <router-view></router-view>
  </div>
</template>

<script>
export default {
  name: 'Home',
  components: {
    MyHeader: () => import('./MyHeader'),
    HomeSwiper: () => import('./components/HomeSwiper'),
    HomeProduce: () => import('./components/HomeProduce')
  }
}
</script>
<style>
</style>
