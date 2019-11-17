<template>
  <!--右侧导航栏-->
  <div class="main-box">
    <div class="mb-20">
      <div class="assets-box-t">
        <p class="title">总资产（元）</p>
        <p class="num">¥ {{IMoneyTotal}}.00</p>
        <router-link class="charge-record-link" to="/account/myDetail">明细</router-link>
      </div>
      <div class="assets-sort">
        <div class="lt">
          <p class="title">
            <span>昨日收益(元)</span>
            <span class="price f-red">0.00</span>
          </p>
        </div>
        <div class="rt">
          <p class="title">
            <span>累计收益(元)</span>
            <span class="price f-red">0.00</span>
          </p>
        </div>
      </div>
    </div>
    <!--资产列表-->
    <div class="c-box">
      <div class="c-box-hd clearfix">
        <div class="f-l">
          <span>浦银安盛日日丰货币 <b>003536</b></span>
        </div>
        <div class="f-r clearfix">
          <router-link tag="li" to="/order/12126" class="btn-t">充值</router-link>
          <router-link tag="li" to="/2" class="btn-t">提现</router-link>
        </div>
      </div>
      <div class="c-box-bd clearfix">
        <div v-for="(item,index) in moeny_list" :key="index" class="col-div col-1">
          <p :class="moeny_list_css[0]">{{item.name}}</p>
          <p :class="moeny_list_css[1]">{{IMoneyTotal}}</p>
          <p :class="moeny_list_css[2]"></p>
        </div>
      </div>
    </div>
    <!--当记录为空时候显示-->
    <NullBox/>
  </div>
</template>

<script>
export default {
  name: 'MyMoney',
  components: {
    NullBox: () => import('../components/NullBox')
  },
  data () {
    return {
      /**
       *资产金额显示
      */
      moeny_list: [{
        id: '01', name: '持有资产(元)', num: 0
      }, {
        id: '02', name: '昨日收益(元)', num: 0
      }, {
        id: '03', name: '累计收益(元)', num: 0
      }],
      IMoneyTotal: '',
      /**
       *资产金额样式
       */
      moeny_list_css: [
        'bt',
        'money-num',
        'm-tips'
      ]
    }
  },
  methods: {
    getPersonTotalPrice () {
      this.getRequest(`/alipay/order/userToken/money`).then(res => {
        if (res.data.code === 200) {
          this.IMoneyTotal = res.data.data.data
        }
      })
    }
  },
  mounted () {
    this.getPersonTotalPrice()
  }
}
</script>

<style lang="stylus" scoped>
  .main-box {
    float: right
    width: 880px
 }
  .main-box .mb-20 {
    margin-bottom: 20px
 }

 .main-box .mb-20 .assets-box-t {
   height: 108px
   color: #fff
   position: relative
   padding: 28px 0 0 40px
   border-radius: 4px
   font-weight: bold
   background: #268eff
 }

 .main-box .mb-20 .assets-box-t .title {
   font-size: 14px
 }

 .main-box .mb-20 .assets-box-t .num {
   font-size: 20px
 }

 .main-box .mb-20 .assets-box-t .charge-record-link {
   width: 80px
   height: 2rem
   line-height: 2rem
   color: #fff
   position: absolute
   right: 34px
   top: 18px
   border: 1px solid #FFF
   border-radius: 4px
   font-size: 12px
   text-align: center
 }

 .main-box .mb-20 .assets-sort {
   border: 1px solid #e0e0e0
   background: #fff
   padding: 30px 0 30px 40px
 }

 .main-box .mb-20 .assets-sort .lt {
   display: inline-block
   margin-right: 56px
 }

 .assets-sort .rt {
   display: inline-block
 }

 .main-box .mb-20 .assets-sort .title {
   white-space: nowrap
 }

 .main-box .mb-20 .assets-sort .price {
   margin-left: 0.5rem
   font-weight: bold
 }

 .f-red {
   color: #eb5d5d !important
 }

 .c-box {
   margin-bottom: 10px
   background: #fff
   border-radius: 4px
   box-shadow: 0 1.5px 2.5px 0 rgba(126, 126, 126, 0.05)
 }

 .c-box .c-box-hd {
   border-bottom: 1px solid #eaecef
   font-size: 18px
   color: #353535
   padding: 23px 40px
   background: #fafbfc
 }

 .clearfix:after, .wrap:after {
   content: '.'
   clear: both
   display: block
   height: 0
   visibility: hidden
 }

 .c-box .c-box-hd .f-l {
   float: left
   width: auto
 }

 .c-box .c-box-hd .f-r {
   float: right
   width: auto
 }

 .c-box .c-box-hd .f-r .btn-t {
   display: inline-block
   font-size: 16px
   color: #268eff
   border: 1px solid #268eff
   border-radius: 3px
   text-align: center
   padding: 1px 19px
   cursor: pointer
 }

 .c-box .c-box-hd .f-r .btn-t:hover {
   background: #268eff
   color: #fff
 }

 .c-box-bd .col-div {
   float: left
   padding-left: 24px
 }

 .c-box-bd .col-1 {
   width: 230px
 }

 .bt {
   color: #666
   font-size: 14px
   margin-bottom: 5px
 }

 .money-num {
   font-size: 22px
   color: #333
   font-weight: bold
 }

.m-tips {
   font-size: 12px
   color: #b2b2b2
   position: relative
 }
</style>
