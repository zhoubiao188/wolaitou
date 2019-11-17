<template>
  <div class="pages">
     <el-table
      :data="reusltTable"
      style="width: 100%">
      <el-table-column
        prop="createTime"
        label="时间"
        width= "auto">
      </el-table-column>
      <el-table-column
        prop="paymentTypeDesc"
        label="交易方式"
        width="auto">
      </el-table-column>
      <el-table-column
        prop="productName"
        label="产品"
        width="height">
      </el-table-column>
        <el-table-column
        prop="totalPrice"
        label="金额"
        width="height">
      </el-table-column>
    </el-table>
     <div class="pagination">
    <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page.sync="pageNum"
      :page-size="pageSize"
      layout="prev, pager, next, jumper"
      :total="resultTotal">
    </el-pagination>
  </div>
  </div>
</template>
<script>
export default {
  name: 'MyDetail',
  data () {
    return {
      pageNum: 1,
      pageSize: 10,
      resultTotal: 10000,
      reusltTable: [],
      tableData: [{
        date: '2016-05-02',
        name: '王小虎',
        address: '上海市普陀区金沙江路 1518 弄',
        totalPrice: '100000'
      }]
    }
  },
  methods: {
    getOrderList (pageNum, pageSize) {
      return this.postRequest(`/alipay/order/list`, {pageNum: this.pageNum, pageSize: this.pageSize}).then(res => {
        const rLoading = this.openLoading()
        if (res.data.code === 200) {
          console.log(123, res)
          rLoading.close()
          let arr = []
          this.resultTotal = res.data.data.recordsTotal
          res.data.data.data.forEach(e => {
            e.orderItemVoList.forEach(f => {
              arr.push({
                createTime: f.createTime,
                productName: f.productName,
                totalPrice: f.totalPrice,
                paymentTypeDesc: '在线支付'
              })
            })
          })
          this.reusltTable = arr
        }
      })
    },
    handleSizeChange (size) {
    },
    handleCurrentChange (val) {
      this.getOrderList(val, this.pageSize)
    }
  },
  created () {
    this.getOrderList(this.pageNum, this.pageSize)
  }
}
</script>

<style lang="stylus" scoped>
  .pages {
    float: right
    width: 880px
  }
  .pagination {
    margin-top: 30px
    display: flex
    justify-content: center
  }
</style>
