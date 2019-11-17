<template>
  <div class="container">
    <div class="recom_one">
      <div class="index-mod-title">
        <div class="recom_one_svg" :style="bg">
        </div>
         <span class="recom_one_title">推荐产品</span>
      </div>
      <ul class="day_recom">
        <li v-for="item in resultData" :key="item.id" class="list_produce_money">
          <em class="hot_tag">{{item.hot_tag}}</em>
          <p class="f_name">
            <span>{{item.productName}}</span>
          </p>
          <p class="r_num f_red">{{item.moeny_roa}}<i class="mark">%</i>
          </p>
          <p class="desc">{{item.min_title}}</p>
          <div class="character">
           <span class="min_tag">{{item.riskEvaluation}}</span>
           <span class="min_tag">{{item.publishBank}}</span>
           <span class="min_tag">{{item.startMoney}}</span>
          </div>
          <div class="btn_wrap">
            <div class="btn_a">
             <span @click="showProduct(item.productId)">{{item.btn_name}}</span>
            </div>
          </div>
        </li>
      </ul>
    </div>
    <div class="agency_bank">
      <div class="index-mod-title">
        <div class="recom_one_svg" :style="[bg2]">
        </div>
        <span class="recom_one_title">合作金融机构</span>
      </div>

      <ul class="day_org">
          <li v-for="item_ten in list_ten" :key="item_ten.id" class="list_produce_org" :style="[ item_ten]"></li>
      </ul>
    </div>
    <!-- 底部导航栏 -->
    <home-footer></home-footer>
  </div>
</template>

<script>
export default {
  name: 'HomeProduct',
  components: {
    HomeFooter: () => import('./HomeFooter')
  },
  data () {
    return {
      resultData: [],
      bg: {
        backgroundImage: 'url(' + require('@/assets/img/money_logo.png') + ')',
        backgroundRepeat: 'no-repeat',
        backgroundPosition: '0 -66px'
      },
      bg2: {
        backgroundImage: 'url(' + require('@/assets/img/money_logo.png') + ')',
        backgroundRepeat: 'no-repeat',
        backgroundPosition: '0 -36px'
      },
      list_ten: [{
        id: '001',
        name: '富国基金',
        backgroundPosition: '0 -60px'
      }, {
        id: '002',
        name: '工银瑞信',
        backgroundPosition: '0 -240px'
      }, {
        id: '003',
        name: '广发基金',
        backgroundPosition: '0 -300px'
      }, {
        id: '004',
        name: '华夏基金',
        backgroundPosition: '0 -360px'
      }, {
        id: '005',
        name: '嘉实基金',
        backgroundPosition: '0 -480px'
      }, {
        id: '006',
        name: '南方基金',
        backgroundPosition: '0 -180px'
      }, {
        id: '007',
        name: '中国人寿',
        backgroundPosition: '0 -540px'
      }, {
        id: '008',
        name: '易方达基金',
        backgroundPosition: '0 0'
      }, {
        id: '009',
        name: '银华基金',
        backgroundPosition: '0 -120px'
      }, {
        id: '010',
        name: '招商基金',
        backgroundPosition: '0 -420px'
      }]
    }
  },
  methods: {
    getTopThree () {
      this.getRequest('/product/api/product/select/TopThree').then(res => {
        let result = res.data.data.data
        let arr = []
        if (result.code === 200) {
          result.data.forEach(r => {
            let moneyRoa = r.moneyRoa
            let result1 = moneyRoa.replace(/[^\d.]/g, '')
            arr.push({
              id: r.id,
              productId: r.productId,
              moeny_roa: result1,
              productName: r.productName,
              publishBank: r.publishBank,
              riskEvaluation: r.riskEvaluation,
              startMoney: r.startMoney,
              hot_tag: '今日热门',
              min_title: '近日七年化',
              btn_name: '查看产品详情'
            })
          })
          this.resultData = arr
        }
      })
    },
    showProduct (id) {
      this.$router.push({ path: `/detail/${id}` })
    }
  },
  mounted () {
    this.getTopThree()
  }
}
</script>

<style lang="stylus" scoped>
  .container
    display: flex
    flex-direction: column
    justify-content: center
    align-items: center
  .recom_one
    background-color: #fff
    border-radius: 4px
    width: 1200px
    height: 483px
    margin: 20px auto 0 auto
  .index-mod-title
    display: flex
    height: 52px
    overflow: hidden
    margin: 28px 0 0 24px
  .recom_one_svg
    display: flex
    width: 20px
    height: 20px
    margin: 3px 16px 0 0
  .day_recom
    display: flex
    height 431px
    border-radius: 4px
  .list_produce_money
    margin-right: 60px
    width: 320px
    height: 328px
    box-shadow: 0 3px 8px 0 rgba(47, 24, 24, 0.1)
    text-align: center
  .hot_tag
    display: flex
    width: 94px
    height: 28px
    line-height: 26px
    font-style: normal
    background: #ffa3a3
    color: white
  .f_name
    font-size: 16px
    font-weight: 700
    color: #353535
  .name_line
    width: 20px
    height: 1px
    background: #eaecef
  .r_num
    font-size: 52px
    font-weight: 700
    margin: 34px 0 15px 0
    text-shadow: 0 1.5px 2.5px rgba(235, 93, 93, 0.35)
  .f_red
    color: #eb5d5d !important
  .mark
    font-size: 24px
    font-style: normal
  .desc
    font-size: 14px
    color: #767676
  .min_tag
    border: 1px solid #eb5d5d
    color: #eb5d5d
    font-size: 12px
    border-radius: 2px
    margin: 0 4px
    padding: 6px 0
    width: 80px
    display: inline-block
  .btn_wrap
    padding: 0 30px
    text-align: center
    font-size: 0
  .btn_a
    margin-top: 10px
    background: #0d7bff
    background-image: linear-gradient(260deg, #5aa5ff, #0d7bff)
    color: #fff
    font-size: 16px
    height: 40px
    line-height: 40px
    border-radius: 4px
    cursor: pointer
  .agency_bank
    width: 1200px
    height: 300px
    background-color: #fff
    border-radius: 4px
    margin: 20px auto 0 auto
  .day_org
    height: 200px
  .list_produce_org
    float: left
    width: 150px
    height: 60px
    background-color: #fff
    background: url('/static/bg/list_bank.png') no-repeat
    margin: 0 0 20px 20px
</style>
