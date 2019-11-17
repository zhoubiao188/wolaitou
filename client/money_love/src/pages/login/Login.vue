<template>
  <div class="login">
    <my-header></my-header>
    <div class="main-container">
      <div class="page_login_body">
        <div class="main_wrapper">
          <div class="login-slogan">做有
            <span class="slogin-highlight">温度</span>
            的金融服务
          </div>
        </div>
        <div class="login-panel">
          <div class="tang-pass-login">
            <div class="pass-form">
              <div class="pass-form-logo">
                <div class="pass-form-text"></div>
              </div>
              <!-- 当login==0的时候显示普通登录 -->
              <div v-show="login==0" class="_login1">
              <p class="pass-form-item pass-form-item-userName">
                <input v-model="p_username" type="text" class="pass-text-input focus_ pass-text-input-userName"  placeholder="用户名"/>
              </p>
              <p class="pass-form-item">
                <input v-model="p_password" type="password" class="pass-text-input focus_" placeholder="密码">
              </p>
              <!-- 验证码接口 -->
              <!-- <p class="pass-form-item pass-form-item-verifyCode">
                <input v-model="p_verifyCode" type="text" class="pass-text-input focus_ pass-text-input-verifyCode" placeholder="验证码"/>
                <span class="pass-verifyCode"></span>
                <span class="pass-change-verifyCode">换一张</span>
              </p> -->
              <div class="pass-form-item pass-form-item-memberPass">
                <input type="checkbox" class="pass-checkbox-input pass-checkbox-memberPass"/>
                <label>下次自动登录</label>
              </div>
              <button @click="hanldePLogin" class="login_btn">登录</button>
                <div @click="login=4" :class="{active:login==4}" class="pass-fgtpwd pass-link">忘记密码?</div>
                <!-- 当login==1的时候显示短信登录按钮 -->
                <div @click="handleClickSSo"  class="pass-sms-btn pass-link">第三方快捷登陆</div>
              <div class="tang-pass-footerBar">
                <div @click="login=2" :class="{active:login==2}" class="tang-pass-footerBarQrcode">注册账号</div>
              </div>
              </div>
              <!-- 当login ==2 的时候现实手机登陆 -->
                <!-- <div v-show="login==1" class="_login2">
                <p class="pass-form-item pass-form-item-userName">
                  <input v-model="phone_username" type="text" class="pass-text-input focus_ pass-text-input-userName"  placeholder="用户名"/>
                </p>
                <div class="pass-form-item pass-form-item-smsVerifyCode">
                  <input v-model="phone_verifyCode" type="text" class="pass-text-input focus_ pass-text-input-smsVerifyCode" placeholder="验证码"/>
                  <button class="pass-item-timer">发送验证码</button>
                  <div class="pass-form-item pass-form-item-memberPass">
               </div>
               <button @click="handlePhoneLogin" class="login_btn2 login_height">登录</button>
               <router-link to="/agreement" tag="span" class="tang-pass-sms-agreement">阅读并接受 《我来投用户协议》</router-link>
               <span @click="login=0" :class="{active:login==0}" class="pass-sms-link-back">用户密码登录</span>
              <div class="tang-pass-footerBar">
                <div @click="login=2" :class="{active:login==2}" class="tang-pass-footerBarQrcode">注册账号</div>
              </div>
                </div>
               </div> -->
               <!-- 当login ==2 当时候现实注册 -->
                <div v-show="login==2" class="_register">
                  <p class="pass-form-item pass-form-item-userName">
                    <input v-model="send_username"  type="text" class="pass-text-input focus_ pass-text-input-userName"  placeholder="请设置用户名"/>
                  </p>
                   <p class="pass-form-item">
                  <input v-model="send_number" type="text" class="pass-text-input focus_ pwd1" placeholder="手机号">
                  </p>

                  <p class="pass-form-item">
                  <input v-model="send_pwd" type="password" class="pass-text-input focus_ pwd1" placeholder="密码">
                  </p>
                   <!-- 注册发送 -->
                   <div class="pass-form-item pass-form-item-smsVerifyCode">
                   <input v-model="send_verifyCode" type="text" class="pass-text-input focus_ pass-text-input-smsVerifyCode" placeholder="验证码"/>
                   <button  @click="sendCode" class="pass-item-timer">{{getMobileCodeText()}}</button>
                   </div>
                    <button @click="handleRegister" class="login_btn2 login_height">注册</button>
                  <!-- 当login == 0 现实普通登陆 -->
                   <div @click="login=4" :class="{active:login==4}" class="pass-fgtpwd pass-link">忘记密码?</div>
                  <div @click="login=0"  class="pass-sms-btn pass-link">用户名密码登陆</div>
                </div>
                <!-- 当login ==4 的时候显示找回密码 -->
                <div v-show="login==4" class="process">
                  <p class="pass-form-item">
                  <input v-model="send_number" type="text" class="pass-text-input focus_ pwd1" placeholder="手机号">
                  </p>
                  <!-- 新密码 -->
                   <p class="pass-form-item">
                  <input v-model="retrieve_newPwd" type="password" class="pass-text-input focus_ pwd1 newPwd" placeholder="输入新密码">
                  </p>
                  <!-- 确认密码 -->
                   <p class="pass-form-item">
                  <input v-model="retrieve_cofPwd" type="password" class="pass-text-input focus_ pwd1 cofPwd" placeholder="确认密码">
                  </p>
                  <!-- 忘记密码发送验证码 -->
                  <div class="pass-form-item pass-form-item-smsVerifyCode">
                   <input v-model="retrieve_verifyCode" type="text" class="pass-text-input focus_ pass-text-input-smsVerifyCode" placeholder="验证码"/>
                   <button @click="sendCode" class="pass-item-timer">{{getMobileCodeText()}}</button>
                   </div>
                   <!-- 提交修改密码到后台 -->
                  <button @click="handleRetrievePwd" class="login_btn2 login_height">提交</button>
                  <div class="tang-pass-footerBar">
                    <div @click="login=0" :class="{active:login==0}" class="tang-pass-footerBarQrcode">登陆</div>
                </div>
                </div>
            </div>
          </div>
        </div>
      </div>
    </div>
      <home-footer/>
  </div>
</template>

<script>
export default {
  name: 'Login',
  components: {
    MyHeader: () => import('../home/MyHeader'),
    HomeFooter: () => import('../home/components/HomeFooter')
  },
  data () {
    return {
      /**
       * 验证码参数
       */
      phoneNumber: '',
      wait_timer: false,
      /**
       *获取普通登陆获取表单参数
       */
      p_username: '',
      p_password: '',
      p_verifyCode: '',
      /**
       *获取通过手机号注册表单参数
       */
      send_username: '',
      send_number: '',
      send_pwd: '',
      send_verifyCode: '',

      /**
       *获取通过手机号找回密码表单参数
       */
      retrieve_newPwd: '',
      retrieve_cofPwd: '',
      retrieve_verifyCode: '',
      login: 0
    }
  },
  methods: {
    /**
     *普通登陆
     */
    hanldePLogin () {
      const params = {
        username: this.p_username,
        password: this.p_password
      }
      this.postRequest('/user/api/user/login', params).then(res => {
        if (res.data.message === '服务实例未启动') {
          this.Message({
            showClose: true,
            message: '服务实例未启动',
            type: 'error'
          })
        }
        if (res.data.data.data.token != null) {
          let name = res.data.data.data.data.name
          let token = res.data.data.data.token
          /**
           * 登陆成功将login_username和token存入sessionStorage
           */
          sessionStorage.setItem('login_username', name)
          sessionStorage.setItem('token', token)
          this.$router.push('/')
          /**
           * 将用户信息存入到vuex
           */
          // this.$store.dispatch('setUserInfo', res.data.data.data.data.name)
          // this.$store.dispatch('setUserToken', res.data.data.data.token)
        }
        if (res.data.data.data.code === 500 || res.data.data.data.code === 400) {
          this.Message({
            showClose: true,
            message: res.data.data.data.message,
            type: 'warning'
          })
        }
      })
    },
    /**
     * 发送验证码倒计时
     */
    sendCode () {
      const params = {
        telephone: this.send_number
      }
      if (this.wait_timer > 0) {
        return false
      } else {
        this.wait_timer = 59
        let that = this
        let timerInterval = setInterval(() => {
          if (that.wait_timer > 0) {
            that.wait_timer--
          } else {
            clearInterval(timerInterval)
          }
        }, 1000)
        this.postRequest('/user/api/user/sms/code', params).then(res => {
          if (res.data.message === '服务实例未启动') {
            this.wait_timer = false
            this.Message({
              showClose: true,
              message: '服务实例未启动',
              type: 'error'
            })
          }
          if (res.data.data.data.code === 200) {
            this.Message({
              showClose: true,
              message: '短信发送成功',
              type: 'success'
            })
          }
          if (res.data.data.data.code === 400) {
            this.Message({
              showClose: true,
              message: res.data.data.data.message,
              type: 'warning'
            })
            this.wait_timer = false
          }
        })
      }
    },
    /**
     * 发送验证码后替换发送按钮文本
     */
    getMobileCodeText () {
      if (this.wait_timer > 0) {
        return this.wait_timer + 's秒后获取'
      }
      if (this.wait_timer === 0) {
        return '重新获取'
      }
      if (this.wait_timer === false) {
        return '获取验证码'
      }
    },
    /**
     *手机号登陆
     */
    handlePhoneLogin () {
      console.log(1, this.phone_username)
      console.log(2, this.phone_verifyCode)
    },
    /**
     *通过手机号码注册
     */
    handleRegister () {
      const params = {
        password: this.send_pwd,
        phoneNumber: this.send_number,
        name: this.send_username,
        code: this.send_verifyCode
      }
      this.postRequest('/user/api/user/register', params).then(res => {
        if (res.data.message === '服务实例未启动') {
          this.Message({
            showClose: true,
            message: '服务实例未启动',
            type: 'error'
          })
        }
        if (res.data.data.data.code === 200) {
          this.Message({
            showClose: true,
            message: res.data.data.data.message,
            type: 'success'
          })
          this.login = 0
        }
        if (res.data.data.data.code === 400) {
          this.Message({
            showClose: true,
            message: res.data.data.data.message,
            type: 'warning'
          })
        }
      })
    },
    /**
     *通过手机号找回密码
     */
    handleRetrievePwd () {
      const params = {
        phoneNumber: this.send_number,
        password: this.retrieve_cofPwd,
        code: this.retrieve_verifyCode
      }
      if (this.retrieve_newPwd === this.retrieve_cofPwd) {
        const rLoading = this.openLoading()
        this.putRequest('/user/api/user/updatePasswordByPhone', params).then(res => {
          if (res.data.message === '服务实例未启动') {
            this.Message({
              showClose: true,
              message: '服务实例未启动',
              type: 'error'
            })
          }
          if (res.data.data.data.code === 500) {
            rLoading.close()
            this.Message({
              showClose: true,
              message: res.data.data.data.message,
              type: 'warning'
            })
          }
          if (res.data.data.data.code === 200) {
            rLoading.close()
            this.Message({
              showClose: true,
              message: res.data.data.data.message,
              type: 'success'
            })
            this.login = 0
          }
          if (res.data.data.data.code === 400) {
            rLoading.close()
          }
        })
      } else {
        this.Message({
          showClose: true,
          message: '两次输入的密码不一致',
          type: 'warning'
        })
      }
    },
    /**
     * 第三方登陆实现
     */
    handleClickSSo () {
      this.Message({
        showClose: true,
        message: '第三方登陆暂时未开通',
        type: 'warning'
      })
    }
  }
}
</script>
<style lang="stylus" scoped>
  .login
    height: 1000px
  .main-container
    display: flex
    flex-direction: column
    justify-content: center
    align-items: center
  .main-container .page_login_body {
    position: relative
  }
  .main-container .page_login_body .main_wrapper {
    margin-top: 20px
    display: flex
    width: 1200px
    height: 480px
    background: url('/static/bg/login_bg.jpg') center no-repeat
    border-radius: 4px
  }
  .page_login_body .main_wrapper .login-slogan {
    position: absolute
    font-size: 38px
    color: #616d8a
    left: 235px
    top: 160px
    font-weight: 100
    letter-spacing: 3px
    -webkit-font-smoothing: antialiased
  }

  .main_wrapper .login-slogan .slogin-highlight {
     font-size: 46px
     color: #f65853
     letter-spacing: 5px
     margin: 0 2px
  }

  .page_login_body .login-panel {
    position: absolute
    box-shadow: 0 3px 8px 0 rgba(47, 24, 24, 0.1)
    background: #fff
    min-height: 330px
    width: 350px
    height: 412px
    top: 80px
    right: 60px
  }

  .login-panel .tang-pass-login {
    position: relative
  }

  .login-panel .tang-pass-login .pass-form {
    padding: 0 28px
  }

  .login-panel .tang-pass-login .pass-form .pass-form-logo {
    background: url('/static/logo/logo.jpg') no-repeat left
    font-size: 16px
    height: 32px
    line-height: 46px
    padding-left: 118px
    color: #000
    margin-top: 25px
    margin-bottom: 15px
    outline: none
  }

  .login-panel .tang-pass-login .pass-form .pass-form-text {
    text-align: center
    margin-top: -6px
  }

  .login-panel .tang-pass-login .pass-form .pass-form-item {
    position: relative
    clear: both
    margin-bottom: 16px
  }

  .login-panel .tang-pass-login .pass-form .pass-form-item-userName {
    z-index: 21px
  }

  .pass-form-item .focus_ {
    outline: none
  }

  .pass-form-item .pass-text-input {
    border: 1px solid rgb(222, 222, 222)
    position: relative
    z-index: 17
    display: block
    line-height: 20px
    width: 300px
    font-size: 12px
    padding: 10px 8px
    margin: 0
  }

  .pass-form-item .pass-text-input:focus {
    border: 1px solid darkblue
    transition: all 0.3s ease 0s
  }

  .login-panel .tang-pass-login .pass-form .login_btn {
    background: #f65853!important
    color: #fff!important
    width: 302px
    height: 40px
    line-height: 40px
    font-size: 14px
    font-weight: 800
    border: 0
    border-radius: 2px
    outline: none
    cursor: pointer
  }
    .login-panel .tang-pass-login .pass-form .login_btn2 {
    background: #f65853!important
    color: #fff!important
    width: 302px
    height: 40px
    line-height: 40px
    font-size: 14px
    font-weight: 800
    border: 0
    border-radius: 2px
    margin-top: 15px
    outline: none
    cursor: pointer
  }

  .login-panel {
      width: 350px
      height: 393px
  }

  .pass-form-item-verifyCode
    position: relative
    margin-bottom: 10px
    width: 302px
    zoom: 1

  .pass-form-item-verifyCode:after
    line-height: 20px
    content: '\20'
    display: block
    height: 0
    clear: both
  .pass-form .pass-text-input-verifyCode {
    width: 132px
    float: left
  }

  .pass-form .pass-verifyCode {
    width: 90px
    height: 40px
    border: 1px solid #DDD
    float: left
    margin-left: 5px
  }

  .pass-form .pass-change-verifyCode {
    padding-left: 12px
    font-size: 12px
    text-direction: none
    line-height: 40px
    float: left
    cursor: pointer
    color: #2e82ff
  }
  .login-panel .tang-pass-login .pass-form label {
    font-size: 12px
  }
  .login-panel .tang-pass-login .pass-form .pass-fgtpwd {
    display: inline-block
    margin-top: 12px
    font-size: 12px
    color: #2e82ff
  }
  .login-panel .tang-pass-login .pass-form .pass-sms-btn {
    cursor: pointer
    color: #2e82ff
    font-size: 12px
    margin-top: 12px
    float: right
  }

  .login-panel .tang-pass-login .pass-form .tang-pass-footerBar {
    color: #2e82ff
    margin-top: 15px
    height: 35px
    line-height: 35px
    background: #f0f6ff
    padding: 0 28px
    position: relative
  }

  .login-panel .tang-pass-login .pass-form .tang-pass-footerBar .tang-pass-footerBarQrcode {
    text-align: center
  }
  .pass-form .pass-form-item-smsVerifyCode {
    position: relative
    margin-bottom: 10px
    width: 302px
    zoom: 1
  }

  .pass-form-item .pass-text-input-smsVerifyCode {
    width: 168px
    float: left
  }

  .pass-form .pass-item-timer {
    display: block
    padding: 0
    float: left
    margin-left: 10px
    height: 40px
    width: 105px
    font-size: 12px
    transition: .3s
    color: #2e82ff
    border: 1px solid #dedede
    background-color: #fff
    outline: none
  }

  .login-panel .tang-pass-login .pass-form .tang-pass-sms-agreement {
    display: inline-block
    margin-top: 10px
    font-size: 12px
    color: #969696
  }

  .login-panel .tang-pass-login .pass-form .pass-sms-link-back {
    cursor: pointer
    display: block
    text-align: right
    float: right
    margin-right: -3px
    padding-top: 10px
    color: #2e82ff
    font-size: 12px
  }
  .login
    height: auto
    width: auto
</style>
