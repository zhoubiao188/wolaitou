<template>
  <div class="product">
    <MyHeader/>
    <div class="main-div">
      <div class="page-detail position-obj">
       <div class="search-title">都在用的靠谱投资平台</div>
         <input class="search" v-model="searchItem" placeholder="请输入理财名、银行、品牌名等" type="text"/>
         <button @click="handleSearch" class="input-group-btn">理财一下</button>
      </div>
      <div class="search-table">
        <div :class="father_title[index]" v-for="(item,index) in search_data" :key="index" class="search-title">
          {{item.title}}
          <div class="search-item" @click="changeIndex(item2)" :class="item2==ativeIndex?'active':''" v-for="item2 in item.body" :key="item2.id">
          {{item2.value}}
        </div>
        </div>
      </div>
      <div  class="search-sort">
          <span class="title">我来投已查询到</span>
          <span class="result">{{resultTotal}}</span>
          条金融产品
          <span v-if="resultTotal == 0" class="showMsg">暂无数据</span>
      </div>
      <div class="search-wrap" ref="updateHeight">
        <div v-for="(item,index) in reusltTable" :key="index" class="search-list">
          <h3 class="of">
            <div @click="handleProductDetail(item.productId)" class="left">{{item.productName}}
              <span>{{item.publishBank}}</span>
            </div>
            <div class="right">{{item.moneyRoaType}}
              <span class="yellow">{{item.riskEvaluation}}</span>
            </div>
          </h3>
             <table>
           <tr>
             <th class="result-title" v-for="(item,index) in result_title" :key="index">
               {{item}}
             </th>
           </tr>
           <tr class="result-item-all">
             <td>
               <p class="result-item-1">{{item.moneyRoa}}</p>
             </td>
             <td>
               <p class="result-item-2">{{item.deadLine}}</p>
             </td>
             <td>
               <p class="result-item-3">{{item.startMoney}}</p>
             </td>
             <td>
               <p>{{item.moneyType}}</p>
             </td>
           </tr>
         </table>
        <div @click="handleBuyClick(item)" class="btn-buy" ref="showText">{{item.showBtn}}</div>
         </div>
        <div class="page">
      <el-pagination
       @size-change="handleSizeChange"
       @current-change="handleCurrentChange"
        :current-page.sync="pageNum"
        :page-size="pageSize"
        layout="total, prev, pager, next, jumper"
        :total="this.resultTotal">
    </el-pagination>
        </div>
      </div>
    </div>
       <HomeFooter class="footer"/>
  </div>
</template>

<script>
export default {
  name: 'Product',
  components: {
    MyHeader: () => import('../home/MyHeader'),
    HomeFooter: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      reusltTable: [],
      resultTotal: 10000,
      criteria: '',
      pageSize: 10,
      pageNum: 1,
      condition: '1',
      searchItem: '',
      ativeIndex: 0,
      search_data: [
        {
          title: '产品状态',
          id: '001',
          body: [
            {id: '1', column: 'status', value: '不限'},
            {id: '2', column: 'status', value: '已结束'},
            {id: '3', column: 'status', value: '预售'}
          ]
        },
        {
          title: '发行银行',
          id: '002',
          body: [
            {id: '1', column: 'publish_bank', value: '不限'},
            {id: '2', column: 'publish_bank', value: '工商银行'},
            {id: '3', column: 'publish_bank', value: '交通银行'},
            {id: '4', column: 'publish_bank', value: '建设银行'},
            {id: '5', column: 'publish_bank', value: '汇丰银行'},
            {id: '6', column: 'publish_bank', value: '华夏银行'},
            {id: '7', column: 'publish_bank', value: '花旗银行'},
            {id: '8', column: 'publish_bank', value: '广州银行'},
            {id: '9', column: 'publish_bank', value: '广发银行'},
            {id: '10', column: 'publish_bank', value: '中信银行'},
            {id: '11', column: 'publish_bank', value: '北京银行'},
            {id: '12', column: 'publish_bank', value: '包商银行'}
          ]
        },
        {
          title: '起购金额',
          id: '003',
          body: [
            {id: '1', column: 'start_money', value: '不限'},
            {id: '2', column: 'start_money', value: '5万以下'},
            {id: '3', column: 'start_money', value: '5万~10万'},
            {id: '4', column: 'start_money', value: '10万~20万'},
            {id: '5', column: 'start_money', value: '20万~50万'},
            {id: '6', column: 'start_money', value: '50万以上'}
          ]
        },
        {
          title: '投资周期',
          id: '004',
          body: [
            {id: '1', column: 'dead_line', value: '不限'},
            {id: '2', column: 'dead_line', value: '活期'},
            {id: '3', column: 'dead_line', value: '1个月内'},
            {id: '4', column: 'dead_line', value: '1~3个月'},
            {id: '5', column: 'dead_line', value: '3~6个月'},
            {id: '6', column: 'dead_line', value: '6~12个月'},
            {id: '7', column: 'dead_line', value: '1年以上'}
          ]
        },
        {
          title: '预期收益',
          id: '005',
          body: [
            {id: '1', column: 'money_roa', value: '不限'},
            {id: '2', column: 'money_roa', value: '5%以下'},
            {id: '3', column: 'money_roa', value: '5%~8%'},
            {id: '4', column: 'money_roa', value: '8%~10%'},
            {id: '5', column: 'money_roa', value: '10%~12%'},
            {id: '6', column: 'money_roa', value: '12%~15%'},
            {id: '7', column: 'money_roa', value: '15%以上'}
          ]
        },
        {
          title: '收益类型',
          id: '006',
          body: [
            {id: '1', column: 'money_roa_type', value: '不限'},
            {id: '2', column: 'money_roa_type', value: '非保本浮动收益类型'},
            {id: '3', column: 'money_roa_type', value: '保本浮动收益类型'},
            {id: '4', column: 'money_roa_type', value: '保本固定收益类型'}
          ]
        }
      ],
      father_title: [
        'father_1',
        'father_2',
        'father_3',
        'father_4',
        'father_5',
        'father_6'
      ],
      child_title: [
        'item_1',
        'item_2',
        'item_3',
        'item_4',
        'item_5',
        'item_6'
      ],
      result_title: ['收益率', '起投金额', '期限', '币种']
    }
  },
  methods: {
    handlePageData (pageNum, pageSize, columns) {
      return this.postRequest('/product/api/product/selectList', {pageNum: pageNum, pageSize: pageSize, columns: 'byListAll'}).then(res => {
        if (res.data.code === 200) {
          let arr = []
          let reg = /[\u4e00-\u9fa5]/g
          this.resultTotal = res.data.data.data.data.recordsTotal
          res.data.data.data.data.data.forEach(e => {
            let moneyRoa = e.moneyRoa
            let result = moneyRoa.replace(reg, '')
            arr.push({
              productId: e.productId,
              productName: e.productName,
              moneyRoa: result,
              status: e.status,
              startMoney: e.startMoney,
              deadLine: e.deadLine,
              moneyRoaType: e.moneyRoaType,
              moneyType: e.moneyType,
              showBtn: e.showBtn,
              publishBank: e.publishBank,
              riskEvaluation: e.riskEvaluation
            })
          })
          this.reusltTable = arr
        }
      })
    },
    handleSizeChange (val) {
    },
    /**
     *element 标准分页触发
    */
    handleCurrentChange (val) {
      if (this.condition === '1') {
        this.handlePageData(val, this.pageSize)
      }
      if (this.condition === '2') {
        this.changeIndex(this.ativeIndex)
      }
      if (this.condition === '3') {
        this.handleSearch()
      }
    },
    /**
     *为每一个标题添加一个点击时间
     */
    changeIndex (index) {
      this.ativeIndex = index
      const parms = {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        keywords: index.column,
        value1: index.value,
        value2: null,
        columns: 'byLike'
      }
      /**
       *多条件组合查询
      */
      if (parms.value1 === '不限') {
        parms.value1 = ''
      }
      if (parms.value1 === '已结束') {
        parms.value1 = '2'
      }
      if (parms.value1 === '预售') {
        parms.value1 = '3'
      }
      if (parms.value1 === '1个月内') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '20'
        parms.value2 = '40'
      }
      if (parms.value1 === '1~3个月') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '30'
        parms.value2 = '93'
      }
      if (parms.value1 === '3~6个月') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '93'
        parms.value2 = '183'
      }
      if (parms.value1 === '6~12个月') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '182'
        parms.value2 = '365'
      }
      if (parms.value1 === '1年以上') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '366'
        parms.value2 = '90000000'
      }
      if (parms.value1 === '5万以下') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '0'
        parms.value2 = '4'
      }
      if (parms.value1 === '5万~10万') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '5'
        parms.value2 = '10'
      }
      if (parms.value1 === '10万~20万') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '10'
        parms.value2 = '20'
      }
      if (parms.value1 === '20万~50万') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '20'
        parms.value2 = '50'
      }
      if (parms.value1 === '50万以上') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '51'
        parms.value2 = '9000000'
      }
      if (parms.value1 === '5%以下') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '0'
        parms.value2 = '4.99'
      }
      if (parms.value1 === '5%~8%') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '5'
        parms.value2 = '8'
      }
      if (parms.value1 === '8%~10%') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '8'
        parms.value2 = '10'
      }
      if (parms.value1 === '15%以上') {
        parms.columns = 'byBetween'
        parms.keywords = index.column
        parms.value1 = '16'
        parms.value2 = '900000'
      }
      return this.postRequest('/product/api/product/selectList', parms).then((res) => {
        if (res.data.code === 200) {
          this.condition = '2'
          let arr = []
          let reg = /[\u4e00-\u9fa5]/g
          this.resultTotal = res.data.data.data.data.recordsTotal
          res.data.data.data.data.data.forEach(e => {
            let moneyRoa = e.moneyRoa
            let result = moneyRoa.replace(reg, '')
            arr.push({
              productId: e.productId,
              productName: e.productName,
              moneyRoa: result,
              startMoney: e.startMoney,
              deadLine: e.deadLine,
              moneyRoaType: e.moneyRoaType,
              moneyType: e.moneyType,
              showBtn: e.showBtn,
              status: e.status,
              publishBank: e.publishBank,
              riskEvaluation: e.riskEvaluation
            })
          })
          this.reusltTable = arr
        }
      })
    },
    handleSearch () {
      const params = {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        keywords: 'product_name',
        value1: null,
        columns: 'byLike'
      }
      if (params.keywords === 'product_name') {
        params.value1 = this.searchItem
      }
      return this.postRequest('/product/api/product/selectList', params).then(res => {
        if (res.data.code === 200) {
          this.condition = '3'
          let arr = []
          let reg = /[\u4e00-\u9fa5]/g
          this.resultTotal = res.data.data.data.data.recordsTotal
          res.data.data.data.data.data.forEach(e => {
            let moneyRoa = e.moneyRoa
            let result = moneyRoa.replace(reg, '')
            arr.push({
              productId: e.productId,
              productName: e.productName,
              moneyRoa: result,
              startMoney: e.startMoney,
              deadLine: e.deadLine,
              moneyRoaType: e.moneyRoaType,
              moneyType: e.moneyType,
              showBtn: e.showBtn,
              status: e.status,
              publishBank: e.publishBank,
              riskEvaluation: e.riskEvaluation
            })
          })
          this.reusltTable = arr
        }
      })
    },
    /**
     *购买详情页
     */
    handleBuyClick (index) {
      if (index.status === 1) {
        this.$router.push({ path: `/order/${index.productId}` })
      }
      if (index.status === 2) {
        this.Message({
          showClose: true,
          message: '已经停止购买',
          type: 'warning'
        })
      }
      if (index.status === 3) {
        this.Message({
          showClose: true,
          message: '预售',
          type: 'warning'
        })
      }
    },
    /**
     *理财详细信息页面
    */
    handleProductDetail (id) {
      this.$router.push({ path: `/detail/${id}` })
    }
  },
  created () {
    this.handlePageData(this.pageNum, this.pageSize)
  }
}
</script>

<style lang="stylus" scoped>
  .main-div {
    margin-top: 40px
    padding-bottom: 210px
    height: auto
  }
  .main-div .page-detail {
    width: 1190px
    margin: 20px auto
    height: 200px
    min-width: 1190px
    min-height: 200px
    background-color: #268eff
    background-image: url('/static/bg/search_title.jpg')
    background-position: center
    position: relative
  }

  .main-div .search-table {
    width: 1190px
    margin: 20px auto
    height: auto
    background-color: #fff
  }
  .main-div .search-table .search-title {
    display: flex
    letter-spacing: 2px
    margin-left: 10px
    width: auto
    color: #666
  }
  .main-div .search-table .search-title .search-item {
    letter-spacing: 2px
    font-size: 14px
    font-family: '微软雅黑'
    color: #004b6e
    cursor: pointer
    margin: 5px 0px 5px 5px
  }
  .main-div .search-sort {
    width: 1190px
    line-height: 48px
    height: 48px
    margin: 20px auto
    border-width: 0
    border-bottom: 1px solid #f3f3f3
    background: #fcfcfc
    font-size: 14px
    color: #666
  }

 .main-div .search-sort .title {
   margin-left: 10px
 }

 .main-div .search-sort .result {
   color: red
 }
  .main-div. position-obj {
    position: relative
  }
  .main-div .page-detail .search-title {
    text-align: center
    font-size: 48px
    letter-spacing: 8px
    text-indent: 7px
    color: #fff
  }
  .main-div .page-detail .search {
    width: 600px
    border-color: transparent
    display: block
    outline: none
    margin: 20px auto
    line-height: 30px
    font-size: 16px
    padding: 5px 25px 5px 15px
    vertical-align: middle
    border-bottom-left-radius: 4px
    border-top-left-radius: 4px
    box-sizing: border-box
  }
  .main-div .page-detail .input-group-btn {
    position: absolute
    color: #0084ff
    right: calc(100% - 75.2%)
    width: 112px
    line-height: 30px
    padding: 5px 25px 5px 15px
    top: calc(100% - 53.5%)
    border: 1px solid #fff
    outline: none
    border-left-color: #f3f3f3
    cursor: pointer
  }
  .main-div .page-detail .input-group-btn:hover {
    background-color: #0084ff
    border-color: #0084ff
    color: #fff
  }
  .main-div .search-wrap {
    width: 1190px
    margin: 30px auto
    height: auto
    margin-bottom: -200px
    position: relative
  }
  .main-div .list-result {
    float: left
    vertical-align: text-top
  }
  .main-div .search-wrap .search-list {
    padding: 20px 30px 15px
    background: #fff
    margin-top: 10px
  }
  .main-div .search-wrap .search-list .of {
    overflow: hidden
  }
  .main-div .search-wrap .search-list h3 {
    padding-bottom: 12px
    margin-bottom: 12px
    border-bottom: 1px solid #f5f4f1
    font-weight: normal
  }
  .main-div .search-wrap .search-list h3 .left {
    font-size: 20px
    cursor: pointer
    color: #0e335e
  }
  .main-div .search-wrap .search-list h3 .left span {
    margin-left: 18px
    font-size: 16px
    color: #666
  }
  .main-div .search-wrap .search-list h3 .right {
    float: right
    font-size: 14px
  }
  .main-div .search-wrap .search-list h3 .right .yellow {
    margin-left: 40px
    color: #f1b50e
  }
  .main-div .search-wrap .search-list .result-title {
    vertical-align: top
    text-align: center
    font-size: 14px
    font-family: 'Microsoft YaHei','simsun','宋体'
  }
  .result-item-all td p {
    text-align: center
    font-family: 'Microsoft YaHei','simsun','宋体'
    font-size: 14px
    margin: 0px 10px 0px 0px
  }
  .result-item-1 {
    display: inline-block
    color: #f7931c
    font-family: 'Microsoft YaHei','simsun','宋体'
  }
  .result-item-2 {
    display: inline-block
    margin: 0
    font-size: 34px
    color: #666
  }
 .result-item-3 {
    display: inline-block
    margin: 0
    font-size: 34px
    color: #666
  }
  .btn-buy {
    float: right
    display: block
    margin: -40px 20px 0px 0px
    background: #bca06f
    width: 160px
    height: 44px
    line-height: 44px
    font-size: 20px
    color: #fff
    text-align: center
    cursor: pointer
  }
  .page {
    margin-top: 30px
    display: flex
    justify-content: center
  }
  .product {
    width: auto
    height: auto
  }
  .active {
    background: #008cd6
    color: #fff
    cursor: pointer
    border-radius: 3px
  }
  .showMsg {
    color: red
    float: right
    margin-right: 100px
  }
  </style>
