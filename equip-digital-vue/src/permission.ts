import 'nprogress/nprogress.css'

import nProgress from 'nprogress'

import router from './router'
import useStore from './store'
// NProgress Configuration
nProgress.configure({ showSpinner: false })

// no redirect whitelist
const whiteList = ['/login', '/noSupportBrowser']

const tokenFromUrl = new URL(location.href).searchParams.get('token')
const fpId = new URL(location.href).searchParams.get('fpId')

if (tokenFromUrl && fpId) {
  window.open('/#/home', '_self')
}

// noinspection JSIgnoredPromiseFromCall
//$utils.auth.loadFingerPrint()

router.beforeEach(async (to) => {
  // start progress bar
  nProgress.start()
  const store = useStore()
  // set page title
  // @ts-ignore
  document.title = to.meta.title || store.app.settings.title

  if (commonUtils.isNotEmpty(to.query.onlyRoutePage)) {
    store.app.settings.showLeftMenu = false
    store.app.settings.showTopNavbar = false
    store.app.settings.showTagsView = false
  }
  const hasUserInfo = store.user.userInfo
  if (hasUserInfo) {
    return true
  }

  // determine whether the user has logged in
  const res = await $api.sys.userApi.checkLoggedIn()
  console.log(res)
  

  if (res.success) {
    if (to.path === '/login') {
      // if is logged in, redirect to the home page
      nProgress.done()
      return '/'
    }
    
    try {
      // get user info
      await store.user.loadUserInfo()
      await store.code.loadCodeMap()
      const accessRoutes = await store.menu.findSideMenuList()
      accessRoutes.forEach((route) => router.addRoute(route))
      return '/redirect' + to.fullPath
    } catch (error) {
      console.error('auth error', error)
      // remove token and go to login page to re-login
      /* Message.error(error || 'Has Error');*/
      nProgress.done()
      return `/login`
    }
  } else{
    /* has no token*/
    if (whiteList.indexOf(to.path) !== -1) {
      return true
    }
    nProgress.done()
    return `/login`
  }
})

router.afterEach((to, from) => {
  // finish progress bar
  nProgress.done()
})
