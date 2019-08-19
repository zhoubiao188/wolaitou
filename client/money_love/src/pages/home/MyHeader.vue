<template>
    <div class="container">
      <header class="header">
        <ul class="header_tilte">
          <li :class="child_title[index]"  v-for="(item,index) in head_top_title" :key="index" @click="setClickByName(index)"
          >
           <router-link tag="li" :to="{path: item.path}">
             {{item.name}}
           </router-link>
           <img :src="item.ImgUrl">
          </li>
        </ul>
      </header>
    </div>
</template>

<script>
export default {
  name: 'MyHeader',
  data () {
    return {
      head_top_title: [{
        ImgUrl: require('@/assets/img/logo.jpg'), 'path': ''
      }, {
        name: '首页', path: '/'
      }, {
        name: '买入余额', path: '/order'
      }, {
        name: '待支付订单', path: '/pay'
      }, {
        name: '帮助中心', path: 'help'
      }, {
        name: '我的账户', path: '/account'
      }, {
        name: '登录', path: ''
      }],
      child_title: [
        'top_t1',
        'top_t2',
        'top_t3',
        'top_t4',
        'top_t5',
        'top_t6',
        'top_t7'
      ]
    }
  },
  methods: {
    setClickByName (index) {
      if (this.head_top_title[index].name === '登录') {
        this.$router.push('/login')
      }
    }
  }
}
</script>

<style lang="stylus" scoped>
  .header
    height: 84px
    background-color: #fff
    box-shadow: 0 3px 8px 0 rgba(47, 24, 24, 0.1)
  .container
    display: flex
    flex-direction: column
  .header_tilte
    display: flex
    justify-content: space-evenly
    margin: 30px 0px 30px 0px
  .top_t1
    width: 150px
  .top_t7
    margin-right: 5%
    text-align: center
    background-image: linear-gradient(260deg, #5aa5ff, #0d7bff)
    border-radius: 4px
    color: #fff
    width: 80px
    height: 34px
    line-height: 34px
    font-size: 16px
    border-radius: 4px
</style>
