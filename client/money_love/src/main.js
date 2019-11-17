// The Vue build version to load with the `import` command
// (runtime-only or standalone) has been set in webpack.base.conf with an alias.
import Vue from 'vue'
import App from './App'
import router from './router'
import routerTo from './utils/routerTo'
import store from './store'
import VueAwesomeSwiper from 'vue-awesome-swiper'
import Router from 'vue-router'
import axios from 'axios'
import { Table, Pagination, TableColumn, Message, Button, Form, FormItem, Checkbox, Input, Menu, MenuItem, Submenu, Dialog, Select, Option, Switch, Row, Col } from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import {postRequest, putRequest, deleteRequest, getRequest} from './utils/request'
Vue.prototype.postRequest = postRequest
Vue.prototype.putRequest = putRequest
Vue.prototype.deleteRequest = deleteRequest
Vue.prototype.getRequest = getRequest
Vue.prototype.routerTo = routerTo
Vue.prototype.axios = axios
Vue.use(VueAwesomeSwiper)
Vue.use(Table)
Vue.use(TableColumn)
Vue.use(Pagination)
Vue.use(Button)
Vue.use(Form)
Vue.use(FormItem)
Vue.use(Checkbox)
Vue.use(Input)
Vue.use(Menu)
Vue.use(MenuItem)
Vue.use(Submenu)
Vue.use(Dialog)
Vue.use(Select)
Vue.use(Option)
Vue.use(Switch)
Vue.use(Row)
Vue.use(Col)
Vue.config.productionTip = false
Vue.prototype.Message = Message

router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = to.meta.title
  }
  next()
})

const originalPush = Router.prototype.push
Router.prototype.push = function push (location) {
  return originalPush.call(this, location).catch(err => err)
}

axios.interceptors.request.use(config => {
  let token = sessionStorage.getItem('token')
  if (token) {
    config.headers.Authorization = 'Bearer ' + token
    console.log('interceptors config=', config)
  }
  return config
}, error => {
  return Promise.reject(error)
})

/* eslint-disable no-new */
new Vue({
  store,
  el: '#app',
  router,
  components: { App },
  template: '<App/>'
})
