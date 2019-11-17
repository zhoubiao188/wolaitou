<template>
  <div class="nav">
    <el-menu
      :default-active="activeIndex"
      class="el-menu-demo"
      mode="horizontal"
      @select="handleSelect"
    >
      <el-menu-item index="1">处理中心</el-menu-item>
      <el-submenu index="2">
        <template slot="title">当前管理员: {{admin}}</template>
        <el-menu-item index="3">退出</el-menu-item>
      </el-submenu>
    </el-menu>
    <el-dialog title="提示" :visible.sync="dialogVisible" width="30%" :before-close="handleClose">
      <span>您是否要退出</span>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleLogout">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Nav',
  data () {
    return {
      dialogVisible: false,
      admin: sessionStorage.getItem('login_username'),
      activeIndex: '1',
      activeIndex2: '1'
    }
  },
  methods: {
    handleSelect (key, keyPath) {
      if (key === '3') {
        this.dialogVisible = true
      }
    },
    handleClose (done) {
      this.$confirm('确认退出？').then(_ => {
        done()
      })
        .catch(_ => {})
    },
    handleLogout () {
      sessionStorage.removeItem('login_admin', this.admin)
      sessionStorage.removeItem('admin_token', this.token)
      this.Message({
        showClose: true,
        message: '退出成功',
        type: 'success'
      })
      setTimeout(res => {
        this.dialogVisible = false
        this.$router.push('/admin/login')
      }, 2000)
    }
  }
}
</script>

<style lang="stylus" scoped></style>
