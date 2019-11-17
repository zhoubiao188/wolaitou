<template>
  <div class="login-container">
    <el-form
      :model="ruleForm2"
      :rules="rules2"
      status-icon
      ref="ruleForm2"
      label-position="left"
      label-width="0px"
      class="demo-ruleForm login-page"
    >
      <h3 class="title">我来投后台管理系统登录</h3>
      <el-form-item prop="username">
        <el-input type="text" v-model="ruleForm2.username" auto-complete="off" placeholder="用户名"></el-input>
      </el-form-item>
      <el-form-item prop="password">
        <el-input type="password" v-model="ruleForm2.password" auto-complete="off" placeholder="密码"></el-input>
      </el-form-item>
      <el-checkbox v-model="checked" class="rememberme">记住密码</el-checkbox>
      <el-form-item style="width:100%;">
        <el-button type="primary" style="width:100%;" @click="handleSubmit" :loading="logining">登录</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  data () {
    return {
      logining: false,
      ruleForm2: {
        username: 'admin',
        password: '123456'
      },
      rules2: {
        username: [
          {
            required: true,
            message: 'please enter your account',
            trigger: 'blur'
          }
        ],
        password: [
          { required: true, message: 'enter your password', trigger: 'blur' }
        ]
      },
      checked: false
    }
  },
  methods: {
    handleSubmit (event) {
      this.$refs.ruleForm2.validate(valid => {
        if (valid) {
          this.logining = true
          if (
            this.ruleForm2.username != null &&
            this.ruleForm2.password != null
          ) {
            this.logining = false
            const parms = {
              username: this.ruleForm2.username,
              password: this.ruleForm2.password
            }
            this.postRequest('/user/api/user/login', parms).then(res => {
              if (res) {
                let result = res.data.data.data
                if (result.code === 500 || result.code === 400) {
                  this.Message({
                    showClose: true,
                    message: result.message,
                    type: 'error'
                  })
                }
                if (result.code === 0) {
                  sessionStorage.setItem('login_username', result.data.name)
                  sessionStorage.setItem('token', result.token)
                  this.Message({
                    showClose: true,
                    message: '登陆成功,即将跳转到后台管理页面',
                    type: 'success'
                  })
                  setTimeout(res => {
                    this.$router.push({ path: '/admin' })
                  }, 3000)
                }
              }
            })
          } else {
            this.logining = false
          }
        } else {
          return false
        }
      })
    }
  }
}
</script>

<style lang="stylus" scoped>
.login-container {
  width: 100%;
  height: 100%;
}

.login-page {
  -webkit-border-radius: 5px;
  border-radius: 5px;
  margin: 180px auto;
  width: 350px;
  padding: 35px 35px 15px;
  background: #fff;
  border: 1px solid #eaeaea;
  box-shadow: 0 0 25px #cac6c6;
}

label.el-checkbox.rememberme {
  margin: 0px 0px 15px;
  text-align: left;
}
</style>
