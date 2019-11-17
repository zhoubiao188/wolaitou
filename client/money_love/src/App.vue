<template>
  <div id="app">
    <router-view v-if="isRouterAlive"></router-view>
  </div>
</template>

<script>
export default {
  name: 'App',
  data () {
    return {
      isRouterAlive: true
    }
  },
  provide () {
    return {
      reload: this.reload
    }
  },
  methods: {
    reload () {
      this.isRouterAlive = false
      this.$nextTick(() => {
        this.isRouterAlive = true
      })
    }
  }
}
</script>

<style lang="stylus">
  body
    background-color: #eaecef
    color: #555
    font: 16px/1.5 'Microsoft YaHei', '宋体', Tahoma, Arial
    height: 100%
    margin: 0
    padding: 0
    font-weight: bold
  ul
    list-style: none
  a
    text-decoration: none
  img {
    display: inline-block
    overflow: hidden
    vertical-align: top
    border: none
  }
</style>
