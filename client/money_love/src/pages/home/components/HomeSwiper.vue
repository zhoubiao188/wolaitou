<template>
  <div>
    <div class="container">
        <swiper class="swiper_size" to="div" :options="swiperOption" ref="mySwiper">
            <swiper-slide v-for="slide in swiperSlides" :key="slide.id">
              <img  :src="slide.url"/>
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
      swiperSlides: [{
        id: '001',
        url: require('@/assets/img/wlt.jpg')
      }, {
        id: '002',
        url: require('@/assets/img/wlt.jpg')
      }, {
        id: '003',
        url: require('@/assets/img/wlt.jpg')
      }, {
        id: '004',
        url: require('@/assets/img/wlt.jpg')
      }, {
        id: '005',
        url: require('@/assets/img/wlt.jpg')
      }, {
        id: '006',
        url: require('@/assets/img/wlt.jpg')
      }]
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
</style>
