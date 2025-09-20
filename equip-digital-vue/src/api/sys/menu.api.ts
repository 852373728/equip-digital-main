import request from '@/utils/request'

const menuApi = {
  deletePermission(id) {
    return request({
      method: 'post',
      params: {
        id,
      },
      url: '/sys/menu/deletePermission.json',
    })
  },

  findSideMenuList(params?) {
    return request({
      method: 'get',
      params,
      url: '/sys/menu/findSideMenuList.json',
    })
  },

  getMenuById(id) {
    return request({
      method: 'get',
      params: {
        id,
      },
      url: '/sys/menu/getMenuById.json',
    })
  },

  getMenuTree() {
    return request({
      method: 'get',
      url: '/sys/menu/getMenuTree.json',
    })
  },

  async getMenuTreeWithPermission() {
    const data = await request({
      method: 'get',
      url: '/sys/menu/findMenuListWithPermission.json',
    })
    const tree = $utils.treeUtils.listToSelectTree(data)
    console.log('permissionTree', tree)
    return tree
  },

  getRootMenuTreeSelectList: () => $api.commonApi.getSelectList('/sys/menu/getRootMenuList.json'),

  menuTreeListByRoleId(roleId) {
    return request({
      method: 'get',
      params: {
        roleId: roleId,
      },
      url: '/menu/menuTreeListByRoleId',
    })
  },

  remove(id) {
    return request({
      method: 'post',
      params: {
        id: id,
      },
      url: '/sys/menu/delete.json',
    })
  },

  save(data) {
    return $api.commonApi.save('/sys/menu/saveMenu.json', data)
  },
}

export default menuApi
