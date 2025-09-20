import request from '@/utils/request'

const fileManageApi = {
  /**
   * 制度类型列表
   * */
  findCateList(data) {
    return request({
      data,
      method: 'post',
      url: '/file/fileManageCate/findFileManageCateList.json',
    })
  },

  async getCateSelectTree() {
    const list = await this.findCateList({ condition: {} })
    return $utils.treeUtils.listToSelectTree(list, { parentId: 'parentId' })
  },

  getFileManageById(id) {
    return request({
      method: 'get',
      params: {
        id,
      },
      url: '/file/fileManage/getFileManageById.json',
    })
  },

  saveFileManage(data) {
    return request({
      data,
      method: 'post',
      url: '/file/fileManage/saveFileManage.json',
    })
  },
}

export default fileManageApi
