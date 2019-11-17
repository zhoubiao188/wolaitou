<template>
  <div class="detail">
    <MyHeader/>
    <div class="main-div of">
      <div class="page-detail">
        <div class="financialend-con">
          <h3>{{productName}}
              <span>{{publishBank}}</span>
              <div class="right">
                <img :src="productImage">
                <span class="count">{{attention}}人关注</span>
              </div>
          </h3>
          <div class="of">
            <table>
              <colgroup>
                <col width="12%">
                <col width="55%">
              </colgroup>
              <tbody>
                <tr>
                  <td>年化收益率</td>
                  <td class="yellow">
                    {{moneyRoa}}
                  </td>
                </tr>
              </tbody>
            </table>
            <div class="text">
                <div @click="handleOrder($route.params.id)" class="right botton">{{showBtn}}</div>
            </div>
          </div>
        </div>
       <div style="width:1190px">
          <table cellpadding="0" class="con2">
          <tbody>
            <tr>
              <td>
                <div class="item">认购币种</div>
              </td>
              <td>
                <div class="item grey2">{{moneyType}}</div>
              </td>
              <td>
                <div class="item">发行地区</div>
              </td>
              <td>
                <div class="item grey2">{{publishCity}}
                </div>
              </td>
            </tr>
            <tr>
              <td>
                <div class="item">银行是否可提前终止</div>
              </td>
              <td>
                <div class="item grey2">{{bankBreak}}</div>
              </td>
              <td>
                <div class="item">收益类型</div>
              </td>
              <td class="item grey2">{{moneyRoaType}}</td>
            </tr>
            <tr>
              <td>
                <div class="item">客户是否可赎回</div>
              </td>
              <td>
                <div class="item grey2">{{customRansom}}</div>
              </td>
               <td>
                <div class="item">赎回时间</div>
              </td>
              <td>
                <div class="item grey2">{{ransomTime}}</div>
              </td>
            </tr>
            <tr>
              <td>
                <div class="item">发行对象</div>
              </td>
              <td>
                <div class="item grey2">{{publishObj}}</div>
              </td>
              <td>
                <div class="item">发行渠道</div>
              </td>
              <td>
                <div class="item grey2">{{publishBank}}</div>
              </td>
            </tr>
            <tr>
              <td>
                <div class="item">风险评级</div>
              </td>
              <td>
                <div class="item grey2">{{riskEvaluation}}</div>
              </td>
              <td>
                <div class="item">申购起始日</div>
              </td>
              <td>
                <div class="item grey2">{{shenGouTime}}</div>
              </td>
            </tr>
            <tr>
              <td>
                <div class="item">收益起算日</div>
              </td>
              <td>
                <div class="item grey2">{{earnTime}}</div>
              </td>
              <td>
                <div class="item">产品到期日</div>
              </td>
              <td>
                <div class="item grey2">{{productExpireTime}}</div>
              </td>
            </tr>
          </tbody>
        </table>
       </div>
      </div>
    </div>
    <Footer/>
  </div>
</template>

<script>
export default {
  components: {
    MyHeader: () => import('../home/MyHeader'),
    Footer: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      productName: '',
      moneyRoa: '',
      publishBank: '',
      productImage: '',
      attention: '',
      showBtn: '',
      moneyType: '',
      publishCity: '',
      bankBreak: '',
      moneyRoaType: '',
      customRansom: '',
      ransomTime: '',
      publishObj: '',
      riskEvaluation: '',
      shenGouTime: '',
      earnTime: '',
      productExpireTime: '',
      status: ''
    }
  },
  methods: {
    handleShowDetail () {
      let id = this.$route.params && this.$route.params.id
      return this.getRequest(`/product/api/product/selectId/${id}`).then(res => {
        if (res.data.code === 200) {
          let data = res.data.data.data.data
          let reg = /[\u4e00-\u9fa5]/g
          this.$store.dispatch('setProductInfo', data.productName)
          let moneyRoa = data.moneyRoa
          let moneyRoaResult = moneyRoa.replace(reg, '')
          this.productName = data.productName
          this.moneyRoa = moneyRoaResult
          this.publishBank = data.publishBank
          this.productImage = data.productImage
          this.attention = data.attention
          this.showBtn = data.showBtn
          this.moneyType = data.moneyType
          this.publishCity = data.publishCity
          this.bankBreak = data.bankBreak
          this.moneyRoaType = data.moneyRoaType
          this.customRansom = data.customRansom
          this.ransomTime = data.ransomTime
          this.publishObj = data.publishObj
          this.riskEvaluation = data.riskEvaluation
          this.shenGouTime = data.shenGouTime
          this.earnTime = data.earnTime
          this.productExpireTime = data.productExpireTime
          this.status = data.status
        }
      })
    },
    /**
     * 点击购买时候跳转到购买详情页
     */
    handleOrder (index) {
      if (this.showBtn === '立即购买') {
        this.$router.push({ path: `/order/${index}` })
      }
      if (this.showBtn === '已结束') {
        this.Message({
          showClose: true,
          message: '已经停止购买',
          type: 'warning'
        })
      }
      if (this.showBtn === '预售') {
        this.Message({
          showClose: true,
          message: '预售',
          type: 'warning'
        })
      }
    }
  },
  mounted () {
    this.handleShowDetail()
  }
}
</script>

<style lang="stylus" scoped>
 .main-div {
   height: auto
   margin-top: 54px
 }
 .main-div .page-detail {
   width: 1190px
   margin: 20px auto
   height: 600px
   background: #fff
   position: relative
 }
 .main-div .page-detail .financialend-con {
   padding: 30px 30px 40px
   background: #fff
 }
 .main-div .page-detail .financialend-con h3 {
   font-size: 26px
   padding-bottom: 26px
   margin-bottom: 30px
   border-bottom: 1px solid #f5f4f1
   color: #333
   font-weight: normal
 }
 .main-div .page-detail .financialend-con h3 .right {
   float: right
 }
 .main-div .page-detail .financialend-con h3 .right .count {
   margin-left: 40px
   font-size: 22px
   color: #f1b50e
   box-shadow: 3px 0px 0px 3px
 }
 .main-div .page-detail .financialend-con h3 span {
   font-size: 14px
   margin-left: 10px
   color: #666
 }
 .of {
   overflow: hidden
 }
 .of table {
   float: left
   width: 52%
 }
 .of table td {
   height: 36px
   line-height: 32px
   vertical-align: top
   font-weight: normal
   text-align: left
 }
 .of table .yellow {
   font-size: 32px
   color: #f7931c
 }
 .of .text {
   float: left
   height: 58px
   width: 444px
   padding-left: 92px
   line-height: 30px
   border-left: 1px solid #f5f4f1
 }
 .of .text .right {
   width: 160px
   margin-top: 7px
 }
 .of .text .botton {
   display: block
   font-size: 20px
   text-align: center
   color: #fff
   background: #bca06f
   height: 44px
   line-height: 44px
   float: right
   cursor: pointer
 }
 .tab1 {
   border-top: solid 1px #eeeeee
   border-left: solid 1px #eeeeee
   margin-right: 0
   font-size: 12px
   margin: 0 auto 25px
   width: 698px
 }
 table {
   border-collapse: collapse
 }
 .con2
   margin: 0px 0px 0px 30px
 .con2 .item {
   height: 41px
   line-height: 41px
   padding-left: 20px
   border: 1px solid #eee
 }
 .con2 .grey2 {
   padding-left: 32px
 }
</style>
