<template>
  <div class="account">
    <div class="main-div">
      <div class="account-content wrap">
        <!--左侧导航栏-->
        <div class="side-box">
          <div class="account-side">
            <ul  class="account-nav">
              <li :class="[account_top_title_css[index],item.isClass ? 'active' : '']" v-for="(item,index) in account_top_title" :key="index" @click="setClickByName(item.click)">
                {{item.name}}
              </li>
            </ul>
          </div>
        </div>
        <!-- 右侧导航栏航栏 -->
        <router-view/>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Menu',
  data () {
    return {
      /**
       *左侧标题
       */
      account_top_title: [{
        name: '用户管理', showMenue: true, click: 'userManger', isClass: true
      }, {
        name: '理财管理', showMenue: true, click: 'licaiManger', isClass: false
      }, {
        name: '轮播图管理', showMenue: true, click: 'swiperManger', isClass: false
      }, {
        name: '首页', showMenue: true, click: 'home', isClass: false
      }],
      /**
       *左侧标题样式
      */
      account_top_title_css: [
        'my',
        'detail',
        'person',
        'card'
      ]
    }
  },
  methods: {
    setClickByName (index) {
      this[index]()
    },

    userManger () {
      this.$router.push('/admin/user')
    },

    licaiManger () {
      this.$router.push('/admin/licai')
    },

    swiperManger () {
      this.$router.push('/admin/swiper')
    },

    home () {
      this.$router.push('/admin/echarts')
    }
  }
}
</script>

<style lang="stylus" scoped>
  .main-div {
    margin-top: 40px
  }

  .main-div .account-content {
    padding: 20px 0 0 0
    overflow: hidden
    position: relative
  }

  .main-div .wrap {
    width: 1190px
    margin-left: 8px
    margin-right: 8px
  }

  .side-box {
    float: left
    position: relative
    width: 300px
    min-height: 913px
    background: #fff
    background-image: linear-gradient(160deg, #fbfcfd, #f0f4f8)
    box-shadow: 0 1.5px 2.5px 0 rgba(126, 126, 126, 0.05)
  }

  .side-box .account-side {
    position: relative
    z-index: 1
  }

 .account-nav {
   padding-left: 5px
   margin-top: -1px
 }

 .account-nav li {
   height: 80px
   line-height: 80px
   cursor: pointer
   position: relative
   width: 200px
   min-width: 150px
 }

 .account-nav li:active {
   border-left: 2px solid #268eff
   width: auto
   height: 80px
   display: block
   position: relative
   background: #fff
   color: #268eff
 }

 .my {
   width: 64px
   height: 21px
 }

 .detail {
   width: 64px
   height: 18px
 }

 .card {
   width: 64px
   height: 17px
 }

 .person {
   width: 64px
   height: 17px
 }

 .clearfix:after, .wrap:after {
   content: '.'
   clear: both
   display: block
   height: 0
   visibility: hidden
 }

.account {
  width: auto
  height: auto
}
</style>
