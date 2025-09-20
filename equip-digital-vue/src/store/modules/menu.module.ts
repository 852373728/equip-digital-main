// @ts-ignore
import { defineStore } from 'pinia'

import { constantRoutes, default as router } from '@/router'
// @ts-ignore
const modules = import.meta.glob('/src/views/**/*.vue')

const ROOT_PARENT_ID = '1'

const traverseRoutes = function (menus) {
  return menus.map((menu) => {
    if (!menus) {
      return []
    }
    if (menu.name) {
      if (menu.component === 'layout') {
        menu.component = () => import('@/layout/index.vue')
      } else {
        if (menu.parentId === ROOT_PARENT_ID) {
          menu.component = () => import('@/layout/index.vue')
          const childMenu = _.extend({}, menu, { parentId: '', parentHidden: true })
          menu.children = traverseRoutes([childMenu])
        } else {
          menu.component = modules[`/src/views${menu.path}/index.vue`]
          if (!menu.component) {
            menu.component = modules[`/src/views${menu.path}.vue`]
          }
        }
      }
    }

    if (menu.children && menu.children.length) {
      menu.children = traverseRoutes(menu.children)
    }
    return menu
  })
}

const useMenuStore = defineStore('menu', {
  state: () => ({
    router,
    routes: [],
    addRoutes: [],
  }),
  actions: {
    async findSideMenuList() {
      const userStore = useUserStore()
      let remoteRoutes = []
      console.log(userStore.userInfo)
      if (userStore.userInfo.roleIds.length > 0) {
        const menus = await $api.sys.menuApi.findSideMenuList()
        remoteRoutes = traverseRoutes(menus)
      }
      this.setRoutes(remoteRoutes)
      return remoteRoutes
    },
    setRoutes(routes) {
      this.$patch((state) => {
        state.addRoutes = routes
        state.routes = constantRoutes.concat(routes)
      })
    },
  },
})

export default useMenuStore
