<template>
    <div class="container">
      <header class="header">
        <ul class="header_tilte">
             <li>
               <img :src="navLogo">
             </li>
             <li v-for="(item,index) in navTop" :key="index" :class="item.active">
              <div @click="change(index)" >
                {{item.title}}
                <img :src="item.navLogo">
              </div>
             </li>
             <li v-if="isLogin" @click="handleLogin" class="login_btn">登陆</li>
             <li v-else class="logout" @click="handleLogout">注销</li>
        </ul>
      </header>
      <!-- <div hidden class="box-mask"></div>
      <div class="box">
        <i class="btn-close"></i>
        <h3 class="box-title">您确认退出理财通吗？</h3>
        <div class="btn-wrap">
          <div class="btn-sub">确 定</div>
          <div class="btn-main">取 消</div>
        </div>
      </div> -->
    </div>
</template>

<script>
export default {
  name: 'MyHeader',
  data () {
    return {
      isLogin: true,
      navLogo: require('../../../static/logo/logo.jpg'),
      navTop: [{
        title: '首页',
        active: 'active',
        path: '/'
      }, {
        title: '理财产品',
        active: '',
        path: '/product/list'
      }, {
        title: '买入余额',
        active: '',
        path: `/order/${12126}`
      }, {
        title: '帮助中心',
        active: '',
        path: '/help'
      }, {
        title: '我的账户',
        active: '',
        path: '/account'
      }]
    }
  },
  methods: {
    change (index) {
      this.navTop.forEach((item, newIndex) => {
        item.active = ''
        if (index === newIndex) {
          item.active = 'active'
          this.$router.push(item.path)
        }
      })
    },
    handleLogin () {
      if (this.isLogin) {
        this.navTop.forEach((item, newIndex) => {
          item.active = ''
        })
        this.$router.push('/login')
      }
    },
    handleLogout () {
      if (!this.isLogin) {
        sessionStorage.removeItem('token')
        sessionStorage.removeItem('login_username')
        this.isLogin = true
        this.$router.push('/')
      }
    }
  },
  mounted () {
    if (sessionStorage.getItem('token') != null) {
      this.isLogin = false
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
    width: 100%
    height: 100%
  .header_tilte
    padding-left: 0px
    display: flex
    justify-content: space-evenly
    align-items: center
    cursor: pointer
    margin: 30px 0px 30px 0px
  .box-mask {
    position: fixed
    top: 0
    left: 0
    right: 0
    bottom: 0
    z-index: 98
    background: #333
    opacity: 0.4
  }
  .box {
    position: fixed
    z-index: 999
    height: auto
    font-size: 16px
    line-height: 1.5
    width: 460px
    left: 50%
    top: 50%
    margin: -255px 0 0 -230px
    background: #fff
    border-radius: 6px
    padding: 0 0 25px 0
  }
  .box .btn-close {
    position: absolute
    z-index: 2
    right: 20px
    top: 20px
    width: 16px
    height: 16px
    background: url('//qian-img.tenpay.com/web/v3/img/box/btn_close.1ea49198.png?{md5}') 0 0 no-repeat
    overflow: hidden
    text-decoration: none
    text-indent: -99em
    cursor: pointer
  }
  .box .box-title {
    position: relative
    text-align: center
    color: #333
    font-size: 20px
  }
  .box .btn-wrap {
    text-align: center
    font-size: 0
    padding: 15px 0
  }
  .box .btn-wrap .btn-sub {
    border: 1px solid rgba(0, 0, 0, 0.3)
    color: #666
    width: 160px
    display: inline-block
    vertical-align: middle
    height: 46px
    line-height: 46px
    font-size: 16px
    border-radius: 4px
    overflow: hidden
    text-align: center
    font-weight: normal
    cursor: pointer
  }
  .box .btn-wrap .btn-main {
    margin-left: 20px
    background: #0d7bff
    background-image: linear-gradient(254deg, #5aa5ff, #0d7bff)
    color: #fff
    width: 160px
    display: inline-block
    vertical-align: middle
    height: 46px
    line-height: 46px
    font-size: 16px
    border-radius: 4px
    overflow: hidden
    text-align: center
    font-weight: normal
    cursor: pointer
  }
 .login_btn {
   margin-right: 5%
   text-align: center
   background-image: linear-gradient(260deg, #5aa5ff, #0d7bff)
   border-radius: 4px
   color: #fff
   width: 80px
   height: 34px
   line-height: 34px
   font-size: 16px
   margin-top: -5px
   border-radius: 4px
 }
 .logout {
   display: inline-block
   width: 78px
   height: 34px
   line-height: 34px
   border: 1px solid #0d7bff
   font-size: 16px
   margin-right: 5%
   margin-top: -5px
   border-radius: 4px
   text-align: center
 }
 .active {
   color: #228bff
   border-bottom: 4px solid #228bff
 }
</style>
