import { defineStore } from 'pinia'

import defaultSettings from '@/settings'

const useAppStore = defineStore('app', {
  /** *
   *类似于组件的 data数据的 ,用来存储全局状态的
   * 1、必须是箭头函数
   */
  state: () => {
    return {
      sidebar: { opened: true },
      settings: defaultSettings,
    }
  },

  /** *
   *封装处理数据的函数（业务逻辑)：修改数据
   */
  actions: {
    updateSettings(data) {
      this.$patch((state) => {
        state.settings = { ...state.settings, ...data }
      })
    },
    openSidebar(data) {
      this.$patch((state) => {
        state.sidebar.opened = data
      })
    },
    toggleSidebar() {
      this.$patch((state) => {
        state.sidebar.opened = !state.sidebar.opened
      })
    },
  },
})

export default useAppStore
