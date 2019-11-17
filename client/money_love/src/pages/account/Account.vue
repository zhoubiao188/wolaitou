<template>
  <div class="account">
    <MyHeader/>
    <div class="main-div">
      <div class="account-content wrap">
        <!--左侧导航栏-->
        <div class="side-box">
          <div class="account-side">
            <div class="account-myinfo clearfix">
              <div class="avar f-l">
                <img src="../../../static/bg/avatar.jpg">
              </div>
              <div class="info f-l">
                <p class="name">{{login_username}}</p>
                <div class="vip-tag">vip5</div>
              </div>
            </div>
            <ul  class="account-nav">
              <li :class="[account_top_title_css[index],item.isClass ? 'active' : '']" v-for="(item,index) in account_top_title" :key="index" @click="setClickByName(item.click)">
                {{item.name}}
              </li>
            </ul>
          </div>
          <div class="btm-qrcode">
            <p>更多信息请在手机理财通查看</p>
            <img src="../../../static/bg/bottom_account.png">
          </div>
        </div>
        <!-- 右侧导航栏航栏 -->
        <router-view/>
      </div>
    </div>
    <MyFooter/>
  </div>
</template>

<script>
export default {
  name: 'Account',
  components: {
    MyHeader: () => import('../home/MyHeader'),
    MyFooter: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      /**
       *左侧标题
       */
      login_username: sessionStorage.getItem('login_username'),
      account_top_title: [{
        name: '我的资产', showMenue: true, click: 'myAaccount', isClass: true
      }, {
        name: '明细查询', showMenue: true, click: 'myDetail', isClass: false
      }, {
        name: '个人信息', showMenue: true, click: 'myInfo', isClass: false
      }, {
        name: '安全卡', showMenue: true, click: 'myCard', isClass: false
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

    myAaccount () {
      this.$router.push('/account/myAaccount')
    },

    myDetail () {
      this.$router.push('/account/myDetail')
    },

    myInfo () {
      this.$router.push('/account/myInfo')
    },

    myCard () {
      this.$router.push('/account/myCard')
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
    margin-left: auto
    margin-right: auto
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

 .side-box .account-side .account-myinfo {
   height: 60px
   padding: 40px 0 40px 40px
   font-size: 20px
 }

 .side-box .account-side .account-myinfo .avar {
   border: 1px solid orange
   width: 60px
   height: 60px
   overflow: hidden
   border-radius: 50%
   margin-right: 16px
   background: url('../../../static/bg/avatar.jpg') no-repeat center center
 }

 .side-box .account-side .account-myinfo .info .name {
   font-size: 20px
   color: #353535
   font-weight: bold
   margin-bottom: 5px
 }

 .side-box .account-side .account-myinfo .info .vip-tag {
   display: inline-block
   width: 86px
   height: 21px
 }

 .side-box .account-side .account-myinfo .avar img {
   width: 100%
 }

 .side-box .account-side .account-myinfo .f-l {
   float: left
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

 .side-box .btm-qrcode {
   text-align: center
   position: relative
   bottom: -292px
   width: 100%
 }

 .side-box .btm-qrcode p {
   margin-bottom: 20px
   color: #999
   font-size: 12px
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
