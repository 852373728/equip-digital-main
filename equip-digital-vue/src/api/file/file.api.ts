import request from '@/utils/request'

const fileManageApi = {
  /**
   * 列表
   * */
  findFileList(data) {
    return request({
      data,
      method: 'post',
      url: '/file/findFileList.json',
    })
  },

  /**
   * 制度类型列表
   * */
  findListByBizId(bizId) {
    return request({
      method: 'get',
      params: {
        bizId,
      },
      url: '/file/findListByBizId.json',
    })
  },
}

export default fileManageApi
