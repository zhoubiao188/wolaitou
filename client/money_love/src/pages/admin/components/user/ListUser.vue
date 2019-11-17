<template>
  <div class="users">
    <el-table
        :data="reusltTable"
        border
        style="width: 100%">
        <el-table-column
        fixed
        prop="id"
        label="id"
        width="auto">
        </el-table-column>
        <el-table-column
        prop="name"
        label="用户名"
        width="150px">
        </el-table-column>
        <el-table-column
        prop="email"
        label="邮箱"
        width="240px">
        </el-table-column>
        <el-table-column
        prop="avatar"
        label="头像"
        width="auto">
        </el-table-column>
        <el-table-column
        prop="createTime"
        label="创建时间"
        width="200px">
        </el-table-column>
        <el-table-column
        prop="lastLoginTime"
        label="最后登陆时间"
        width="200px">
        </el-table-column>
        <el-table-column
        prop="lastUpdateTime"
        label="最后更新时间"
        width="200px">
        </el-table-column>
        <el-table-column
        prop="phoneNumber"
        label="电话号码"
        width="200px">
        </el-table-column>
        <el-table-column
        fixed="right"
        label="操作"
        width="200px">
        <template slot-scope="scope">
            <el-button @click="handleClick(scope.row)" type="text" size="small">编辑</el-button>
            <el-button @click="handleFreeze(scope.row)" type="text" size="small">权限</el-button>
        </template>
        </el-table-column>
    </el-table>
<el-dialog title="编辑用户" :visible.sync="dialogFormVisible">
  <el-form :model="form">
    <el-form-item label="邮箱" :label-width="formLabelWidth">
      <el-input v-model="form.email" auto-complete="off"></el-input>
    </el-form-item>
     <el-form-item label="电话号码" :label-width="formLabelWidth">
      <el-input v-model="form.phoneNumber" auto-complete="off"></el-input>
    </el-form-item>
  </el-form>
  <div slot="footer" class="dialog-footer">
    <el-button @click="dialogFormVisible = false">取 消</el-button>
    <el-button type="primary" @click="editUser">确 定</el-button>
  </div>
</el-dialog>

<el-dialog title="冻结账户" :visible.sync="dialogStatusVisible">
    <el-form>
    <el-form-item label="用户角色" :label-width="formLabelWidth">
      <el-input
        placeholder="请输入内容"
         v-model="authoritie"
         :disabled="true">
      </el-input>
    </el-form-item>
     <el-form-item label="修改角色" :label-width="formLabelWidth">
        <el-select v-model="value" @change="onSelectedDrug($event)" placeholder="请选择">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value">
          </el-option>
         </el-select>
     </el-form-item>
      <el-form-item label="禁用激活" :label-width="formLabelWidth">
    <el-switch @change="isFree($event)"
      v-model="value3"
      active-text="激活"
      inactive-text="冻结">
    </el-switch>
      </el-form-item>

    </el-form>
  <div slot="footer" class="dialog-footer">
    <el-button @click="dialogStatusVisible = false">取 消</el-button>
    <el-button type="primary" @click="dialogStatusVisible = false">确 定</el-button>
  </div>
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
  name: 'ListUser',
  data () {
    return {
      dialogFormVisible: false,
      dialogStatusVisible: false,
      value3: true,
      value4: true,
      status: 0,
      upId: '',
      authoritie: 'ROLE_ADMIN',
      options: [{
        value: 'ROLE_ADMIN',
        label: '管理员'
      }, {
        value: 'ROLE_USER',
        label: '普通用户'
      }],
      value: '',
      form: {
        email: '',
        phoneNumber: '',
        id: ''
      },
      formLabelWidth: '120px',
      pageNum: 1,
      pageSize: 10,
      resultTotal: 10000,
      reusltTable: []
    }
  },
  inject: ['reload'],
  methods: {
    isFree ($event) {
      let isF = $event
      isF ? this.status = 0 : this.status = 1
      this.putRequest('/swiper/api/admin/updateStatus', { id: this.upId, status: this.status }).then(res => {
        if (this.status === 0 && res.data.data.message === '更新成功') {
          this.Message({
            showClose: true,
            message: '启用账户成功',
            type: 'success'
          })
        }
        if (this.status === 1 && res.data.data.message === '更新成功') {
          this.Message({
            showClose: true,
            message: '冻结账户成功',
            type: 'success'
          })
        }
        if (res.data.data.code === 500) {
          this.Message({
            showClose: true,
            message: res.data.data.message,
            type: 'error'
          })
        }
      })
    },
    handleClick (row) {
      this.dialogFormVisible = true
      this.form.email = row.email
      this.form.phoneNumber = row.phoneNumber
      this.form.id = row.id
    },
    onSelectedDrug (val) {
      this.putRequest('/swiper/api/admin/updateRoleName', { userId: this.upId, name: val }).then(res => {
        if (res.data.data.message === '修改用户角色成功') {
          this.Message({
            showClose: true,
            message: '修改用户角色成功',
            type: 'success'
          })
        }
        if (res.data.data.code === 500) {
          this.Message({
            showClose: true,
            message: res.data.data.message,
            type: 'error'
          })
        }
      })
    },
    handleFreeze (row) {
      this.upId = row.id
      this.dialogStatusVisible = true
      this.getRequest(`/swiper/api/admin/getUserRoleNameById?userId=${row.id}`).then(res => {
        if (res.data.data.code === 200) {
          this.authoritie = res.data.data.data.name
        }
      })
    },
    handleGetUserAll (pageNum, pageSize) {
      this.postRequest(`/swiper/api/admin/getUser/All`, {pageNum: this.pageNum, pageSize: this.pageSize}).then(res => {
        if (res.data.data.code === 200) {
          let arr = []
          this.resultTotal = res.data.data.data.data.recordsTotal
          res.data.data.data.data.data.forEach(e => {
            let nowCreateTime = this.time(e.createTime)
            let nowaLastLoginTime = this.time(e.lastLoginTime)
            let nowLastUpdateTime = this.time(e.lastUpdateTime)
            arr.push({
              avatar: e.avatar,
              createTime: nowCreateTime,
              email: e.email,
              id: e.id,
              lastLoginTime: nowaLastLoginTime,
              lastUpdateTime: nowLastUpdateTime,
              name: e.name,
              phoneNumber: e.phoneNumber
            })
          })
          this.reusltTable = arr
        }
      })
    },
    handleSizeChange (size) {
    },
    handleCurrentChange (val) {
      this.handleGetUserAll(val, this.pageSize)
    },
    time (cjsj) {
      var date = new Date(cjsj)
      var Y = date.getFullYear() + '-'
      var M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '-'
      var D = date.getDate() + ' '
      var h = date.getHours() + ':'
      var m = date.getMinutes() + ':'
      var s = date.getSeconds()
      return Y + M + D + h + m + s
    },
    editUser () {
      const params = {
        id: this.form.id,
        email: this.form.email,
        phoneNumber: this.form.phoneNumber
      }
      this.putRequest(`/swiper/api/admin/updateUser`, params).then(res => {
        if (res.data.data.message === '更新用户信息成功') {
          this.Message({
            showClose: true,
            message: '更新用户信息成功',
            type: 'success'
          })
        }
        if (res.data.data.code === 400 || res.data.data.code === 500) {
          this.Message({
            showClose: true,
            message: res.data.data.message,
            type: 'error'
          })
        }
      })
      this.dialogFormVisible = false
      this.reload()
    }
  },
  created () {
    this.handleGetUserAll(this.pageNum, this.pageSize)
  }
}
</script>

<style lang="stylus" scoped>
 .users {
  float: right
  width: 880px
 }
 .pagination {
   margin-top: 30px
   display: flex
   justify-content: center
 }
</style>
