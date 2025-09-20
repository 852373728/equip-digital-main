import { defineStore } from 'pinia'

import { getToken, removeToken, setToken } from '@/utils/auth'

const useUserStore = defineStore('user', {
  actions: {
    /*
     * 获取用户信息
     * */
    async loadUserInfo() {
      const res = await $api.sys.userApi.getUserInfo()
      this.updateUser(res.info)
    },
    /**
     * 登录
     * */
    async login(data) {
      const res = await $api.loginApi.login(data)
      if (!res.success) {
        return $utils.messageUtils.showResponseMessage(res)
      }
      return res
    },

    /*
     * 退出登录
     * */
    async logout() {
      const res = await $api.loginApi.logout()
      if (!res.success) {
        return
      }
      this.$reset()
      removeToken()
    },
    /**
     * 移除token
     * */
    resetToken() {
      this.token = ''
      removeToken()
    },

    /**
     * 更新token
     * */
    updateToken(token) {
      this.token = token
      setToken(token)
    },

    updateUser(data) {
      this.$patch((state) => {
        state.userInfo = data
        state.roles = data.roleTypes
        state.permissions = _.map(data.authorities, (authority) => authority.authority)
      })
    },
  },
  getters: {
    deptId: (state) => state.userInfo.departmentId,
    deptName: (state) => state.userInfo.deptName,
  },
  state: () => ({
    permissions: [],
    roles: [],
    token: getToken(),
    userInfo: null,
  }),
})

export default useUserStore
