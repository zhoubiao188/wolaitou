<template>
  <div class="licai">
    <el-table
        :data="reusltTable"
        border
        style="width: 100%">
        <el-table-column
        fixed
        prop="productId"
        label="商品id"
        width="100px">
        </el-table-column>
        <el-table-column
        prop="orderNo"
        label="订单号"
        width="200px">
        </el-table-column>
        <el-table-column
        prop="productName"
        label="商品名称"
        width="230px">
        </el-table-column>
        <el-table-column
        prop="productImage"
        label="商品图片"
        width="300px">
         <template slot-scope="{ row }">
             <img :src="row.productImage">
         </template>
        </el-table-column>
        <el-table-column
        prop="totalPrice"
        label="总价"
        width="auto">
        </el-table-column>
        <el-table-column
        prop="paymentTypeDesc"
        label="支付方式"
        width="auto">
        </el-table-column>
        <el-table-column
        prop="statusDesc"
        label="支付状态"
        width="auto">
        </el-table-column>
        <el-table-column
        prop="createTime"
        label="订单创建时间"
        width="220px">
        </el-table-column>
        <el-table-column
        fixed="right"
        label="操作"
        width="200px">
        <template slot-scope="scope">
        <el-button type="text" @click="getData(scope.row)">删除</el-button>
        </template>
        </el-table-column>
    </el-table>
    <el-dialog
      title="提示"
      :visible.sync="dialogVisible"
      width="30%">
      <span>您是否要删除该定单</span>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleDropOrder">确 定</el-button>
      </span>
    </el-dialog>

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
  name: 'Licai',
  data () {
    return {
      dialogVisible: false,
      pageNum: 1,
      pageSize: 5,
      resultTotal: 10000,
      reusltTable: [],
      id: ''
    }
  },
  inject: ['reload'],
  methods: {
    getData (row) {
      this.dialogVisible = true
      this.id = row.id
    },
    handleDropOrder () {
      this.deleteRequest(`/swiper/manger/order/deleteOrderId/${this.id}`).then(res => {
        if (res.data.data.code === 200) {
          this.Message({
            showClose: true,
            message: res.data.data.message,
            type: 'success'
          })
          this.dialogVisible = false
          this.reload()
        }
      })
    },
    getOrderList () {
      this.postRequest('/swiper/manger/order/list', { pageNum: this.pageNum, pageSize: this.pageSize }).then(res => {
        if (res.data.data.code === 200) {
          let arr = []
          this.resultTotal = res.data.data.data.recordsTotal
          res.data.data.data.data.forEach(d => {
            d.orderItemVoList.forEach(item => {
              arr.push({
                productId: item.productId,
                orderNo: item.orderNo,
                productName: item.productName,
                productImage: item.productImage,
                totalPrice: item.totalPrice,
                paymentTypeDesc: d.paymentTypeDesc,
                statusDesc: d.statusDesc,
                createTime: item.createTime,
                id: d.id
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
 .licai {
  float: right
  width: 880px
  min-width: 880px
 }
 .pagination {
   margin-top: 30px
   display: flex
   justify-content: center
 }
</style>
