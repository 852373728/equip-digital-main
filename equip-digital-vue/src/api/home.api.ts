import request from '@/utils/request'

const homeApi = {
  getHomeData() {
    return request({
      url: '/home/homeData.json',
      method: 'get',
    })
  },
}

export default homeApi
