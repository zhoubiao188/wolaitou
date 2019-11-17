export const getUserINFO = (state, user) => {
  if (user) {
    state.loginUsername = user
    state.isLogin = true
  } else if (user === null) {
    sessionStorage.setItem('login_username', null)
    sessionStorage.setItem('token', '')
    state.loginUsername = null
    state.isLogin = false
    state.token = ''
  }
}

export const getUserToken = (state, token) => {
  if (token) {
    state.token = token
  } else {
    state.token = null
  }
}

export const getProductInfo = (state, productName) => {
  state.productName = productName
}
