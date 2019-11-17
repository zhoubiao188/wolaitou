<template>
<div class="act-box">
<div class="null-box">
    <div class="null">
    <img src="../../../../static/bg/null.png">
    <p class="null-tips f-medium dark-gray">
        当前未持有产品，前往
        <router-link class="null-money" tag="div" to="/3">充值余额+</router-link>
    </p>
    </div>
</div>
</div>
</template>

<script>
export default {
  name: 'NullBox'
}
</script>

<style lang="stylus" scoped>
 .act-box .null-box {
   width: 880px
   height: 600px
   box-shadow: 0 1.5px 2.5px 0 rgba(126, 126, 126, 0.05)
   background-color: #fff
   border-radius: 4px
   display: table
 }

 .act-box .null-box .null {
   display: table-cell
   vertical-align: middle
   text-align: center
   position: relative
   top: -80px
 }

 .act-box .null-box .null .null-tips {
   margin-top: 1.3rem
 }

.act-box .null-box .null .f-medium {
  font-size: 14px
}

.act-box .null-box .null .dark-gray {
  color: #666666
}

.act-box .null-box .null .null-tips .null-money {
  cursor: pointer
  color: #0d7bff
}
</style>
