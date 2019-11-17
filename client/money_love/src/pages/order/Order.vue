<template>
  <div>
  <MyHeader/>
  <div class="main-div v3">
  <div class="order-main wrap">
    <div class="order-box">
      <div class="o-box">
        <div class="o-box-hd">
          <div class="f-l">
            <span>买入</span>
            <span>{{productName}}</span>
          </div>
        </div>
        <div class="o-box-bd2">
          <div class="post">
            <span class="lt">买入金额：</span>
            <div class="rt">
              <div class="draw-num">
                {{productPrice}}
              </div>
            </div>
            <p class="input_money_show">
              <span>现在买入</span>
              <span>{{productPrice}}  预计{{currentDate}}产生收益，{{newDate}}收益到账</span>
            </p>
          </div>
        </div>
      </div>
    </div>
    <!-- 支付宝支付 -->
    <div class="o-box mt">
      <div class="o-box-hd">
        <div class="f-l">支付方式</div>
        <div class="pay-hd-tips f-r">
          <router-link tag="a" to="#">在线客服帮助</router-link>
        </div>
      </div>
      <div class="o-box-bd">
        <div class="pay-method">
          <img class="pay_type_icon" src="/static/bg/zfb.png">
          <span class="pay_type">支付宝</span>
          <div class="pay-method-tips">
            <span>使用支付宝支付，单笔单日最高10万元限额</span>
          </div>
        </div>
      </div>
    </div>
    <!-- 去支付 -->
    <div class="pay-btm">
      <div class="buy-confirm">
        <div class="buy-num">
          <span style="font-size:26px">买入金额</span>
          <span class="buyMoney">￥ {{productPrice}}.00</span>
        </div>
        <div class="btn-wrap">
        <span @click="handleCreateOrder" class="btn-main">去支付宝支付</span>
        </div>
      </div>
    </div>
  </div>
  </div>
  <!-- 扫码支付 -->
  <div v-if="alipay" class="box div1">
    <i @click="closeWindow" class="btn-close">关闭</i>
    <h3>
      <span>扫一扫二维码即可完成支付</span>
    </h3>
    <div class="box-main">
      <div class="ewm">
        <img :src="alipayImg">
      </div>
      <h3 ref="qiehuan">扫描支付 ¥ {{productPrice}}.00</h3>
      <table>
        <tbody>
          <tr>
            <td>申购单号</td>
            <td>
              <div style="float:right;">{{orderNo}}</div>
            </td>
          </tr>
          <tr>
            <td>支付类型</td>
            <td>
              <div style="float:right;">{{paymentTypeDesc}}</div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
  <MyFooter/>
  </div>
</template>

<script>
var nowDate = new Date()
let date = {
  month: nowDate.getMonth() + 1,
  date: nowDate.getDate()
}
let currentDate = date.month + '月' + date.date + '日'
let newDate = date.month + '月' + (date.date + 1) + '日'
export default {
  name: 'Order',
  components: {
    MyHeader: () => import('../home/MyHeader'),
    MyFooter: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      alipay: false,
      currentDate: currentDate,
      newDate: newDate,
      productName: '',
      productPrice: '',
      alipayImg: '',
      orderNo: '',
      paymentTypeDesc: ''
    }
  },
  methods: {
    getProductInfo () {
      let id = this.$route.params && this.$route.params.id
      return this.getRequest(`/product/api/product/selectId/${id}`).then(res => {
        if (res.data.code === 200) {
          let data = res.data.data.data.data
          this.productName = data.productName
          this.productPrice = data.price
        }
      })
    },
    handleCreateOrder () {
      let productId = this.$route.params && this.$route.params.id
      return this.getRequest(`/alipay/order/create?productId=${productId}`).then(res => {
        if (res.data.code === 200) {
          this.alipay = true
          this.orderNo = res.data.data.orderNo
          this.paymentTypeDesc = res.data.data.paymentTypeDesc
          this.handlePay()
        }
      })
    },
    handlePay () {
      this.getRequest(`/alipay/order/pay?orderNo=${this.orderNo}`).then(res => {
        if (res.data.code === 200) {
          this.alipayImg = 'http://' + res.data.data.alipayImg
          this.getCheckPayStatus()
        }
      })
    },
    getCheckPayStatus () {
      if (sessionStorage.getItem('token') != null) {
        this.timer = setInterval(() => {
          return this.getRequest(`/alipay/order/query_order_pay_status?orderNo=${this.orderNo}`).then(res => {
            if (res.data.data === true) {
              this.Message({
                showClose: true,
                message: '支付成功',
                type: 'success'
              })
              this.alipay = false
              window.clearInterval(this.timer)
              this.$router.push('/account/myDetail')
            }
          })
        })
      }
    },
    closeWindow () {
      this.alipay = false
    }
  },
  mounted () {
    this.getProductInfo()
  }
}
</script>

<style lang="stylus" scoped>
 .main-div v3 {
   background: #ededed
 }
 .main-div {
   margin-top: 40px
   padding-bottom: 210px
 }
 .order-main {
   padding: 0 0 20px 0
   width: 1200px
   height: auto
   position: relative
 }
 .wrap {
   width: 1190px
   height: 450px
   margin-left: auto
   margin-right: auto
 }
 .order-box {
   background: #fff
 }
 .o-box {
   background-color: #fff
   border-radius: 4px
 }
 .o-box-hd {
   font-size: 18px
   color: #666
   position: relative
   height: 70px
   line-height: 70px
   padding: 0 40px
   clear: both
   background: #fafbfc
 }
 .f-l {
   float: left
   width: auto
 }
 .f-r {
   float: right
   width: auto
 }
 .o-box-bd2 {
   padding: 25px 0 40px 40px
 }
 .post {
   padding: 0 0 8px 0
 }
 .post .lt {
   float: left
   font-size: 22px
   color: #333
   height: 38px
   font-weight: bold
   line-height: 38px
 }
 .post .rt {
   float: left
   font-size: 26px
   position: relative
   top: -2px
 }
 .post .rt .draw-num {
   margin-left: 20px
 }
 .post .rt .draw-num .input_money {
   width: 150px
   margin-left: -10px
   font-weight: bold
   height: 24px
   line-height: 24px
   font-size: 16px
   border: none
   outline: none
   border-bottom: 1px solid #000
   padding: 0px 5px
   background: transparent
  }
 .input_money_show {
   position: relative
   font-size: 16px
   top: 2px
   color: #666
   clear: both
 }
 .mt {
   margin-top: 20px
 }
 .pay-hd-tips {
   font-style: normal
   font-size: 16px
 }
 a {
   color: #0d7bff
   text-decoration: none
 }
 .o-box-bd {
   padding: 27px 0 40px 40px
 }
 .pay-method {
   padding-bottom: 32px
   position: relative
   border-bottom: 1px solid rgba(0, 0, 0, 0.1)
 }
 .pay_type_icon {
   width: 18px
   height: 18px
   vertical-align: -3px
   margin-right: 12px
 }
 .pay_type {
   font-size: 22px
   color: #333
   font-weight: bold
 }
 .pay-method-tips {
   font-size: 16px
   color: #666
   margin-top: 5px
   margin-right: 30px
 }
 .pay-btm {
   position: relative
   height: 130px
   padding: 0 40px
   background: #fff
   border-radius: 4px
   margin-top: 20px
 }
 .buy-confirm {
   position: relative
   right: 40px
   top: 0
   bottom: 0
 }
 .buy-num {
   color: #333
   font-weight: bold
   position: absolute
   right: 300px
   width: 400px
   top: 42px
   text-align: right
 }
 .buyMoney {
   font-size: 30px
 }
 .btn-wrap {
   position: absolute
   top: 42px
   right: 0
   padding: 0
 }
 .btn-main {
   display: inline-block
   vertical-align: middle
   width: 242px
   height: 50px
   line-height: 50px
   font-size: 16px
   border-radius: 4px
   overflow: hidden
   text-align: center
   cursor: pointer
   background-image: linear-gradient(254deg, #5aa5ff, #0d7bff)
   font-weight: bold
   background: #0d7bff
   color: #fff
 }
 .div1 {
   width: 480px
   display: block
   height: auto
   top: 50%
   left: 50%
   position: fixed
   margin-left: -240px
   margin-top: -275.5px
   z-index: 99999
 }
 .box {
   animation: box-fade-up .2s ease-out
   font-size: 16px
   line-height: 1.5
   margin: -360px 0 0 -230px
   background: orange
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
   background: url('/static/bg/x.png') 0 0 no-repeat
   overflow: hidden
   text-decoration: none
   text-indent: -99em
   cursor: pointer
 }
 .box h3 {
   text-align: center
   font-size: 24px
   font-weight: normal
   color: #404040
   line-height: 60px
 }
 .box .box-main {
   position: relative
   background-color: orange
   padding: 40px 38px 30px
   zoom:1
 }
 .box .box-main .ewm {
   width: 198px
   height: 198px
   position: relative
   margin: 0 auto 20px
   padding: 10px
   border: 1px solid #e5e5e5
 }
 .box .box-main .ewm img {
   width: 100%
   display: inline-block
   overflow: hidden
   vertical-align: top
   border: none
 }
 .box .box-main table {
   color: #999
   font-size: 14px
   width: 100%
 }
 .box .box-main table tr {
   height: 2em
 }
</style>
