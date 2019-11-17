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
      path: '/order/:id',
      name: 'Order',
      component: () => import('@/pages/order/Order')
    },
    {
      path: '/detail/:id',
      name: 'Detail',
      component: () => import('@/pages/product/Detail')
    },
    {
      path: '/product/list',
      name: 'ProductList',
      component: () => import('@/pages/product/Product')
    },
    {
      path: '/pay',
      name: 'Pay',
      component: () => import('@/pages/pay/Pay')
    },
    {
      path: '/help',
      name: 'Help',
      component: () => import('@/pages/help/Help'),
      redirect: '/help/question',
      children: [
        {
          path: '/help/question',
          name: 'HelpQuestion',
          component: () => import('@/pages/help/components/HelpQuestion')
        },
        {
          path: '/help/cmb',
          name: 'HelpCmb',
          component: () => import('@/pages/help/components/HelpCmb')
        },
        {
          path: '/help/icbc',
          name: 'HelpIcBc',
          component: () => import('@/pages/help/components/HelpIcBc')
        },
        {
          path: '/help/cbc',
          name: 'HelpCbc',
          component: () => import('@/pages/help/components/HelpCbc')
        },
        {
          path: '/help/abc',
          name: 'HelpAbc',
          component: () => import('@/pages/help/components/HelpAbc')
        },
        {
          path: '/help/boc',
          name: 'HelpBoc',
          component: () => import('@/pages/help/components/HelpBoc')
        },
        {
          path: '/help/post',
          name: 'HelpPost',
          component: () => import('@/pages/help/components/HelpPost')
        }
      ]
    },
    {
      path: '/account',
      name: 'Account',
      component: () => import('@/pages/account/Account'),
      redirect: '/account/myAaccount',
      children: [
        {
          path: '/account/myAaccount',
          name: 'MyMoney',
          component: () => import('@/pages/account/components/MyMoney')
        },
        {
          path: '/account/myDetail',
          name: 'MyDetail',
          component: () => import('@/pages/account/components/MyDetail')
        },
        {
          path: '/account/myInfo',
          name: 'MyInfo',
          component: () => import('@/pages/account/components/MyInfo')
        },
        {
          path: '/account/myCard',
          name: 'MyCard',
          component: () => import('@/pages/account/components/MyCard')
        }
      ]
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
      path: '/admin/login',
      name: 'AdminLogin',
      component: () => import('@/pages/admin/AdminLogin'),
      children: [
        {
          path: '/admin/nav',
          name: 'Nav',
          component: () => import('@/pages/admin/components/Nav')
        }
      ]
    },
    {
      path: '/admin',
      name: 'List',
      component: () => import('@/pages/admin/components/List'),
      redirect: '/admin/echarts',
      children: [
        {
          path: '/admin/user',
          name: 'ListUser',
          component: () => import('@/pages/admin/components/user/ListUser')
        },
        {
          path: '/admin/licai',
          name: 'Licai',
          component: () => import('@/pages/admin/components/user/Licai')
        },
        {
          path: '/admin/swiper',
          name: 'Swiper',
          component: () => import('@/pages/admin/components/user/Swiper')
        },
        {
          path: '/admin/echarts',
          name: 'Echarts',
          component: () => import('@/pages/admin/components/user/Echarts')
        }
      ]
    },
    {
      path: '/agreement',
      name: 'Agreement',
      component: () => import('@/pages/agreement/Agreement')
    }
  ]
})
