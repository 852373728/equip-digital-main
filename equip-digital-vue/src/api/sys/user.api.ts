import request from '@/utils/request'

const userApi = {

  async checkLoggedIn() {
    return $api.commonApi.get('/sys/user/checkLoggedIn.json')
  },
  /**
   * 获取用户信息
   * */
  async getUserInfo() {
    return $api.commonApi.get('/sys/user/getUserInfo.json')
  },

  /**
   * 根据ID获取用户
   * */
  getUserById(userId) {
    return request({
      url: '/sys/user/getUserById.json',
      method: 'get',
      params: {
        userId,
      },
    })
  },

  /**
   * 获取用户页面
   * */
  async getUserPage(data) {
    return request({
      url: '/sys/user/getPage.json',
      method: 'post',
      data,
    })
  },

  /**
   * 保存用户
   * */
  async saveUser(data) {
    return $api.commonApi.save('/sys/user/saveUser.json', data)
  },

  /**
   * 根据用户ID获取用户角色
   * */
  async findUserRoleListByUserId(userId) {
    return request({
      url: '/sys/user/findUserRoleListByUserId.json',
      method: 'get',
      params: {
        userId,
      },
    })
  },

  /**
   * 根据用户ID获取角色ID列表
   * */
  async findUserRoleIdsByUserId(userId) {
    return _.map(await this.findUserRoleListByUserId(userId), 'roleId')
  },

  /**
   * 获取默认密码
   * */
  async getDefaultPassword(userId) {
    return request({
      url: '/sys/user/getDefaultPassword.json',
      method: 'get',
      params: {
        userId,
      },
    })
  },

  /**
   * 重置密码
   * */
  async resetPassword(userId) {
    return request({
      url: '/sys/user/resetPassword.json',
      method: 'get',
      params: {
        userId,
      },
    })
  },

  /**
   * 修改密码
   * */
  async updatePassword(params) {
    return request({
      url: '/sys/user/updatePassword.json',
      method: 'get',
      params: {
        ...params,
      },
    })
  },

  /**
   * 修改默认密码
   * */
  async updateDefaultPassword(params) {
    return request({
      url: '/sys/user/updateDefaultPassword.json',
      method: 'get',
      params: {
        ...params,
      },
    })
  },
}

export default userApi
