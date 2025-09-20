import request from '@/utils/request'

export default {
  /**
   * 根据ID获取公告
   * */
  getAnnounceById(id) {
    return request({
      url: 'announce/getById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },

  /**
   * 保存公告
   * */
  saveAnnounce(data) {
    return $api.commonApi.save('announce/save.json', data)
  },

  /**
   * 公告列表
   * */
  async getPublicAnnounceList() {
    return request({
      url: '/announce/getPublicList.json',
      method: 'get',
    })
  },
}
