export default function routerPush (to) {
  if (this.$route.path === to) {
  } else {
    this.$router.push(to)
  }
}
