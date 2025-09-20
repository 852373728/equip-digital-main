import request from '@/utils/request'

const purchasingCompanyApi = {



  getJoinFileById(id) {
    return request({
      url: '/companyManage/getJoinFileById.json',
      method: 'get',
      params: {
        id
      }
    });
  },
  savePurchasingCompany(data) {
    return request({
      url: '/companyManage/savePurchasingCompany.json',
      method: 'post',
      data
    });
  },
  // findPurchasingCompanyIdByName(params) {
  //   return request({
  //     url: '/purchasingCompany/findByName.json',
  //     method: 'get',
  //     params
  //   });
  // },

}

export default purchasingCompanyApi
