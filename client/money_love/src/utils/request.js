import axios from 'axios'
import { Message } from 'element-ui'
axios.interceptors.request.use(config => {
  return config
}, err => {
  Message({
    showClose: true,
    message: err,
    type: 'error'
  })
})

axios.interceptors.response.use(data => {
  if (data.data.code && data.data.code === 200 && data.data.code === 500) {
    return
  }
  if (data.data.data.message === '长时间没有活动token过期') {
    Message({
      showClose: true,
      message: '会话已经过期',
      type: 'error'
    })
  }
  return data.data
}, err => {
  if (err.response.status === 504 || err.response.status === 404) {
    Message({
      showClose: true,
      message: '服务器被吃了⊙﹏⊙∥',
      type: 'error'
    })
  } else if (err.response.status === 403) {
    Message({
      showClose: true,
      message: '权限不足,请联系管理员!',
      type: 'error'
    })
  } else if (err.response.status === 401) {
    Message({
      showClose: true,
      message: '权限不足,请联系管理员!',
      type: 'error'
    })
  } else {
    if (err.response.data.message) {
    } else {
      Message({
        showClose: true,
        message: '未知错误!',
        type: 'error'
      })
    }
  }
})
let base = ''
export const postKeyValueRequest = (url, params) => {
  return axios({
    method: 'post',
    url: `${base}${url}`,
    data: params,
    transformRequest: [function (data) {
      let ret = ''
      for (let it in data) {
        ret += encodeURIComponent(it) + '=' + encodeURIComponent(data[it]) + '&'
      }
      return ret
    }],
    headers: {
      'Content-Type': 'application/x-www-form-urlencoded'
    }
  })
}
export const postRequest = (url, params) => {
  return axios({
    method: 'post',
    url: `${base}${url}`,
    data: params,
    headers: {
      'Content-Type': 'application/json'
    }
  })
}
export const uploadFileRequest = (url, params) => {
  return axios({
    method: 'post',
    url: `${base}${url}`,
    data: params,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}
export const putRequest = (url, params) => {
  return axios({
    method: 'put',
    url: `${base}${url}`,
    data: params,
    headers: {
      'Content-Type': 'application/json'
    }
  })
}
export const deleteRequest = (url) => {
  return axios({
    method: 'delete',
    url: `${base}${url}`
  })
}
export const getRequest = (url) => {
  return axios({
    method: 'get',
    url: `${base}${url}`
  })
}

export {
  Message
}
