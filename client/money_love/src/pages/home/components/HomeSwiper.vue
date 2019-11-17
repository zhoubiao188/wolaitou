<template>
  <div>
    <div class="container">
        <swiper class="swiper_size" to="div" :options="swiperOption" ref="mySwiper">
            <swiper-slide v-for="slide in swiperSlides" :key="slide.id">
             <img :src="slide.url">
            </swiper-slide>
            <div class="swiper-pagination"  slot="pagination"></div>
            <div class="swiper-button-prev" slot="button-prev"></div>
            <div class="swiper-button-next" slot="button-next"></div>
            <div class="swiper-scrollbar"   slot="scrollbar"></div>
          </swiper>
      </div>
  </div>
</template>

<script>
import 'swiper/dist/css/swiper.css'
import { swiper, swiperSlide } from 'vue-awesome-swiper'
export default {
  name: 'HomeSwiper',
  components: {
    swiper,
    swiperSlide
  },
  data () {
    return {
      swiperOption: {
        pagination: {
          el: '.swiper-pagination'
        },
        navigation: {
          nextEl: '.swiper-button-next',
          prevEl: '.swiper-button-prev'
        },
        autoplay: {
          delay: 4000
        },
        loop: true,
        mousewheel: true
      },
      swiperSlides: []
    }
  },
  mounted () {
    this.getSwiperAll()
  },
  methods: {
    getSwiperAll () {
      return this.postRequest('/swiper/api/admin/getAllSwiper').then(res => {
        if (res.data.message === '服务实例未启动') {
          this.Message({
            showClose: true,
            message: '服务实例未启动',
            type: 'error'
          })
        }
        if (res.data.data.code === 200) {
          res.data.data.data.forEach(e => {
            this.swiperSlides.push({
              id: e.id,
              url: 'http://ityoudream.com/' + e.cdnPrefix,
              createTime: e.createTime,
              height: e.height,
              width: e.width,
              lastUpdateTime: e.lastUpdateTime,
              path: e.path,
              title: e.title,
              userId: e.userId
            })
          })
        }
      })
    }
  }
}
</script>

<style lang="stylus" scoped>
  .container
    display: flex
    flex-direction: column
    justify-content: center
    align-items: center
  .swiper_size
    display: flex
    justify-content: space-evenly
    width: 1200px
    height: 430px
    border: 3px orange
    margin-top: 40px
  .swiper_size img {
    width: 1200px
    height: 430px
  }
</style>
