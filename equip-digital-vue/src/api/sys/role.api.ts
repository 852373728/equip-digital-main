import request from '@/utils/request'

const roleApi = {
  findPermissionIdsByRoleId(roleId) {
    return request({
      method: 'get',
      params: {
        roleId,
      },
      url: '/sys/role/findPermissionIdsByRoleId.json',
    })
  },
  /**
   * 角色下拉
   * */
  findRoleSelectList: () => $api.commonApi.getSelectList('/sys/role/findRoleSelectList.json'),
  /**
   * 根据ID获取角色
   * */
  getRoleById(roleId) {
    return request({
      method: 'get',
      params: {
        roleId,
      },
      url: '/sys/role/getRoleById.json',
    })
  },
  remove(roleId) {
    return request({
      method: 'post',
      params: {
        roleId,
      },
      url: '/sys/role/delete.json',
    })
  },

  saveRole(data) {
    return $api.commonApi.save('/sys/role/save.json', data)
  },
}

export default roleApi
