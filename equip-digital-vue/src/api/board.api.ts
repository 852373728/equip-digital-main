import request from '@/utils/request'

/**
 * 仓库使用率
 * */
export const getFactoryPercentList = (data) => {
  return request({
    method: 'get',
    params: {
      ...data,
    },
    url: '/board/getFactoryPercentList.json',
  })
}

/**
 * 全国经销商分布图
 * */
export const getMapList = (data) => {
  return $api.commonApi.get('/board/getMapList.json', data)
}

/**
 * 营销区销售分析
 * */
export const getMarketAreaSaleList = (data) => {
  return request({
    method: 'get',
    params: {
      ...data,
    },
    url: '/board/getMarketAreaSaleList.json',
  })
}
/**
 * 实时发货动态
 * */
export const getSendList = (data) => {
  return request({
    method: 'get',
    params: {
      ...data,
    },
    url: '/board/findSendList.json',
  })
}
/**
 * 生产系统分析看板
 *
 * @param data
 */
export const getProductionDashboard = (data) =>
  $api.commonApi.getInfo('/dashboard/factoryDashboard.json', data, { method: 'post' })
/**
 * 获取看板价格结构配置列表
 * */
export function getDashboardPsConfigList() {
  return $api.commonApi.getInfo(`/dashboard/getPsConfigList.json`, {}, { method: 'get' })
}
