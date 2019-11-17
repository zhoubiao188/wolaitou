import { USER, PRODUCT } from '../mutation-types'
export const setUserInfo = ({commit}, user) => {
  commit(USER.GET_USER_INFO, user)
}

export const setUserToken = ({commit}, token) => {
  commit(USER.GET_USER_TOKEN, token)
}

export const setProductInfo = ({commit}, productName) => {
  commit(PRODUCT.GET_PRODUCT_INFO, productName)
}
