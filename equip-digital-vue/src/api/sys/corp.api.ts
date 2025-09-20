import request from '@/utils/request'

const corpApi = {
  findList: (data) => $api.commonApi.findSelectList('/sys/corp/findCorpList.json', { data }),

  getSelectTree: () =>
    // @ts-ignore
    $api.commonApi.getTreeSelectList('/sys/corp/findCorpList.json', {
      parentId: 'parentCorpId',
      method: 'post',
      data: {},
    }),

  /**
   * 根据ID获取企业信息
   * */
  getCorpById(id) {
    return request({
      url: '/sys/corp/getCorpById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },

  save(data) {
    return request({
      url: '/sys/corp/saveCorp.json',
      method: 'post',
      data,
    })
  },
}

export default corpApi
