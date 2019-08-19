import Vue from 'vue'
import Router from 'vue-router'
import Home from '@/pages/home/Home'

Vue.use(Router)
export default new Router({
  routes: [
    {
      path: '/',
      name: 'Home',
      component: Home,
      meta: {
        title: '首页 - 理财 - 我来投官方理财平台'
      },
      children: [{
        name: 'HomeHeader',
        path: '/header',
        component: () => import('@/pages/home/MyHeader')
      }, {
        name: 'HomeSwiper',
        path: '/swiper',
        component: () => import('@/pages/home/components/HomeSwiper')
      }, {
        name: 'HomeProduce',
        path: '/produce',
        component: () => import('@/pages/home/components/HomeProduce')
      }, {
        name: 'HomeFooter',
        path: '/footer',
        component: () => import('@/pages/home/components/HomeFooter')
      }]
    },
    {
      path: '/order',
      name: 'Order',
      component: () => import('@/pages/order/Order')
    },
    {
      path: '/pay',
      name: 'Pay',
      component: () => import('@/pages/pay/Pay')
    },
    {
      path: '/help',
      name: 'Help',
      component: () => import('@/pages/help/Help')
    },
    {
      path: '/account',
      name: 'Account',
      component: () => import('@/pages/account/Account')
    },
    {
      path: '/about',
      name: 'About',
      component: () => import('@/pages/about/About')
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/pages/login/Login')
    },
    {
      path: '/login2',
      name: 'MyLogin',
      component: () => import('@/pages/test/MyLogin')
    },

    {
      path: '/agreement',
      name: 'Agreement',
      component: () => import('@/pages/agreement/Agreement')
    }
  ]
})
