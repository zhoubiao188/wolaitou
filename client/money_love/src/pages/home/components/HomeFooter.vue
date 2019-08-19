<template>
  <div class="home_footer">
    <div class="wrap clearfix">
    <div class="about">
       <router-link tag="div" to="/about" class="i-logo-lct"></router-link>
       <div class="rt">
         <router-link tag="div" class="about-txt" to="/about">关于理财通</router-link>
       </div>
         <p class="footer_v">Copyright 1998-2019 WoLaiTou. All Rights Reserved.</p>
    </div>
    <div class="contactus">
      <p>
        <i class="index-i-phone"></i>
        <strong class="contact-txt">联系客服</strong>
      </p>
      <div class="tel-num">88888（微信用户）<br/>028-88888888（QQ用户）</div>
    </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'HomeFooter'
}
</script>

<style lang="stylus" scoped>
  .home_footer
    margin-top: 50px
    background-color: #fff
    bottom: 0
    width: 100%
    height: 186px
    clear: both
  .wrap
    width: 1190px
    padding: 54px 0 48px 0
    margin-left: auto
    margin-right: auto
  .clearfix
    content: '.'
    clear: both
    height: 0
  .about
    float: left
  .i-logo-lct
    display: inline-block
    width: 130px
    height: 26px
    vertical-align: middle
    background: url('/static/logo/logo.jpg') no-repeat
    background-size: 100% 100%
  .rt
    display: inline-block
    font-size: 28px
    vertical-align: -2px
    color: #d8d8d8
    font-weight: normal
    margin-left: 16px
    line-height: 1
  .about-txt
    font-size: 16px
    font-weight: bold
    color: #585757
    position: relative
    margin-left: 20px
  .footer_v
    font-size: 12px
    color: #B2B2B2
    margin-top: 20px
  .contactus
    float: right
    margin-right: 10px
  .index-i-phone
    display: inline-block
    width: 26px
    height: 26px
    vertical-align: -7px
    margin-right: 10px
    background: url('/static/bg/money_logo.png') no-repeat
    background-position: 0 0
  .contact-txt
    color: #666
  .tel-num
    font-size: 14px
    color: #B2B2B2
    margin-top: 1rem
</style>
