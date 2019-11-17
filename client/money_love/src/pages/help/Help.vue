<template>
   <div class="help">
     <MyHeader/>
     <div class="main-div">
       <div class="page-detail">
         <div class="page-detail-lt two">
           <div class="side-border"></div>
           <div class="side-box">
             <div class="equal-height side-box-bg"></div>
             <!--左侧导航栏-->
             <div class="side-left">
               <ul class="aside-nav">
                 <li v-for="(item,index) in help_bank_list" :key="index" class="cur" @click="setClickByName(item.click)">
                   {{item.name}}
                 </li>
               </ul>
             </div>
           </div>
           <router-view/>
         </div>
       </div>
     </div>
     <MyFooter/>
   </div>
</template>

<script>
export default {
  name: 'Help',
  components: {
    MyHeader: () => import('../home/MyHeader'),
    MyFooter: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      help_bank_list: [{
        name: '常见问题', click: 'question', check: false
      }, {
        name: '招商银行', click: 'cmb', check: false
      }, {
        name: '工商银行', click: 'icbc', check: false
      }, {
        name: '建设银行', click: 'ccb', check: false
      }, {
        name: '农业银行', click: 'abc', check: false
      }, {
        name: '中国银行', click: 'boc', check: false
      }, {
        name: '邮储银行', path: '', click: 'post', check: false
      }]
    }
  },
  methods: {
    setClickByName (index) {
      this[index]()
    },
    question () {
      this.$router.push('/help/question')
    },
    cmb () {
      this.$router.push('/help/cmb')
    },
    icbc () {
      this.$router.push('/help/icbc')
    },
    ccb () {
      this.$router.push('/help/cbc')
    },
    abc () {
      this.$router.push('/help/abc')
    },
    boc () {
      this.$router.push('/help/boc')
    },
    post () {
      this.$router.push('/help/post')
    }
  }
}
</script>

<style lang="stylus">
  .main-div {
    margin-top: 40px
    padding-bottom: 210px
  }

  .main-div .page-detail {
    width: 1190px
    margin: 20px auto
    min-height: 600px
  }

  .main-div .page-detail .page-detail-lt {
    float: left
    background: #fff
  }

  .main-div .page-detail .two {
    width: 950px
    padding: 0
    position: relative
    overflow: hidden
  }

  .side-border {
    width: 230px
    height: 1px
    background: #e0e0e0
    position: absolute
    left: 0
    bottom: 0
    z-index: 999
  }

  .side-box {
    float: left
    position: relative
    width: 228px
    min-height: 762px
  }

  .side-box .side-box-bg {
    background: #fff
    border: 1px solid #e0e0e0
  }

  .side-box .equal-height {
    width: 100%
    height: 999em
    position: absolute
    left: 0
    bottom: 0
  }

  .side-box .side-left {
    position: relative
  }

  .side-box .side-left .aside-nav {
    margin-left: -38px
    margin-top: -1px
  }

  .side-box .side-left .aside-nav li {
    height: 80px
    line-height: 80px
    position: relative
    padding-left: 26px
    cursor: pointer
  }

  .side-box .side-left .aside-nav li:hover {
    display: block
    font-size: 16px
    background: #ededed
  }

  .side-box .side-left .aside-nav li:active {
    display: block
    width: 200px
    font-size: 18px
    color: #017bff
    border-bottom: none
  }

  .help {
    width: auto
    height: auto
  }

</style>
