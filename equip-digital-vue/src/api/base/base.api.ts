import request from '@/utils/request'

/**
 * 工厂下拉
 * */
export const getFactoryCombo = (inputValue?) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: 'base/factory/getFactoryCombo.json',
  })
}
/**
 * 工厂下拉
 * */
export const getFactorySelectList = (params) =>
  $api.commonApi.getSelectList('base/factory/getFactoryCombo.json', {
    label: 'factoryName',
    params,
  })
/**
 * 工厂下拉2
 * */
export const getFactorySelectList2 = (params) =>
  $api.commonApi.getSelectList('base/factory/getFactoryCombo2.json', {
    label: 'factoryName',
    params,
  })

export const lockedLocation = (lockedVO) => {
  return $api.commonApi.post('/base/location/lockedLocation.json', lockedVO)
}
export const getAvailableMatLocation = (whId) => {
  return $api.commonApi.get('/base/location/getAvailableMatLocation.json', { whId })
}
export const unlockedLocation = (lockedId) => {
  return $api.commonApi.get('/base/location/unlockedLocation.json', { lockedId })
}

export const getTrayLoadInfo = (trayCode) => $api.commonApi.get('/base/tray/getTrayLoadInfo.json', { trayCode })

/**
 * 根据ID获取仓库用户
 * */
export const findWhById = (id) => $api.commonApi.get('/base/wh/findById.json', { id })
/**
 * 根据仓库id获取库区列表
 * */
export const findAreaListByWhId = (id, floor) =>
  $api.commonApi.get('/base/area/getListByWhId.json', { floor, whId: id })
/**
 * 仓库一览
 * */
export const getWhOverview = (id, floor) => $api.commonApi.get('/base/wh/overview.json', { floor, id })

/**
 * 成品信息
 * */
export const getPrdLocationListById = (id) => $api.commonApi.get('/base/location/getPrdListById.json', { id })
/**
 * 物料信息
 * */
export const getMatLocationListById = (id) => $api.commonApi.get('/base/location/getMatListById.json', { id })

/**
 * 工厂保存
 * */
export const saveBaseFactory = (data) => $api.commonApi.save('/base/factory/save.json', data)
export const batchSaveBaseFactory = (data) => $api.commonApi.save('/base/factory/batchSave.json', data)
/**
 * 仓库保存
 * */
export const saveBaseWh = (data) => $api.commonApi.save('/base/wh/save.json', data)
/**
 * 产线保存
 * */
export const saveBaseLine = (data) => $api.commonApi.save('/base/line/save.json', data)
export const batchSaveBaseLine = (data) => $api.commonApi.save('/base/line/batchSave.json', data)
/**
 * 车间保存
 * */
export const saveBaseWs = (data) => $api.commonApi.save('/base/ws/save.json', data)
export const batchSaveBaseWs = (data) => $api.commonApi.save('/base/ws/batchSave.json', data)
/**
 * 根据ID获取车间数据
 * */
export const wsFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/ws/findById.json',
  })
}
/**
 * 车间下拉
 * */
export const getWsComboList = (vo) => {
  return request({
    method: 'get',
    params: {
      ...vo,
    },
    url: '/base/ws/getComboList.json',
  })
}
/**
 * 托盘保存
 * */
export const saveBaseTray = (data) => $api.commonApi.save('/base/tray/save.json', data)
/**
 * 托盘批量新增
 * */
export const batchSaveTray = (count) => {
  return request({
    method: 'post',
    params: {
      count,
    },
    url: '/base/tray/batchSave.json',
  })
}
/**
 * 规则下拉
 * */
export const getStrategyCombo = (inputValue) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: '/base/strategy/getStrategyCombo.json',
  })
}
/**
 * 供应商下拉
 * */
export const getSupplierCombo = (inputValue) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: '/base/supplier/getComboList.json',
  })
}
/**
 * 供应商保存
 * */
export const saveBaseSupplier = (data) => $api.commonApi.save('/base/supplier/save.json', data)
/**
 * 客户保存
 * */
export const saveBaseCustomer = (data) => $api.commonApi.save('/base/customer/save.json', data)
/**
 * 根据ID获取供应商数据
 * */
export const supplierFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/supplier/findById.json',
  })
}
/**
 * 根据ID获取客户数据
 * */
export const customerFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/customer/findById.json',
  })
}

/**
 * 品类保存
 * */
export const saveBaseCategory = (data) => $api.commonApi.save('/base/category/save.json', data)
export const batchSaveBaseCategory = (data) => $api.commonApi.save('/base/category/batchSave.json', data)
/**
 * 品类下拉
 * */
export const getCategoryList = (vo) => {
  return request({
    method: 'get',
    params: {
      ...vo,
    },
    url: '/base/category/getComboList.json',
  })
}
/**
 * 品类下拉
 * */
export const getCategorySelectList = (params) => {
  return $api.commonApi.getSelectList('/base/category/getComboList.json', { params })
}
/**
 * 根据ID获取物料数据
 * */
export const matFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/mat/findById.json',
  })
}
/**
 * 物料保存
 * */
export const saveBaseMat = (data) => $api.commonApi.save('/base/mat/save.json', data)
/**
 * 根据ID获取成品数据
 * */
export const prdFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/prd/findById.json',
  })
}
/**
 * 成品保存
 * */
export const saveBasePrd = (data) => $api.commonApi.save('/base/prd/save.json', data)
/**
 * 根据ID获取BOM数据
 * */
export const prdFrmFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/prdFrm/findById.json',
  })
}
/**
 * 成品保存
 * */
export const saveBaseprdFrm = (data) => $api.commonApi.save('/base/prdFrm/save.json', data)
/**
 * 用料明细列表
 * */
export const getPrdFrmDtlList = (vo) => {
  return request({
    method: 'get',
    params: {
      ...vo,
    },
    url: '/base/prdFrm/getPrdFrmDtlList.json',
  })
}
/**
 * 物料下拉
 * */

export const getMatCombo = (inputValue) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: '/base/mat/getComboList.json',
  })
}
/**
 * 工厂仓库下拉
 * */

export const getWhComboList = (params) => {
  return $api.commonApi.getSelectList('/base/wh/getComboList.json', { params })
}
/**
 * 成品下拉
 * */
export const getPrdComboList = (inputValue) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: '/base/prd/getComboList.json',
  })
}
/**
 * 客户下拉
 * */
export const getCustomerCombo = (inputValue) => {
  return request({
    method: 'get',
    params: {
      inputValue,
    },
    url: '/base/customer/getComboList.json',
  })
}

/**
 * 打印模板----根据id查找数据
 * */
export const printFindById = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/print/findById.json',
  })
}
/**
 * 打印模板----根据id查找SQL列表
 * */
export const getPrintDtlList = (id) => {
  return request({
    method: 'get',
    params: {
      id,
    },
    url: '/base/print/getPrintDtlList.json',
  })
}
/**
 * 打印模板----保存
 * */
export const saveBasePrint = (data) => $api.commonApi.save('/base/print/save.json', data)

/**
 * 打印模板----根据id查找明细数据
 * */
export const printFindDtlById = (printDtlId) => {
  return request({
    method: 'get',
    params: {
      printDtlId,
    },
    url: '/base/print/findDtlById.json',
  })
}

/**
 * 打印模板----保存明细
 * */
export const saveDtlBasePrint = (data) => $api.commonApi.save('/base/print/saveDtl.json', data)

/**
 * 工厂管理——根据id查找数据
 * */
export const findFactoryById = (id) => $api.commonApi.get('/base/factory/findById.json', { id })

/**
 * 成品物料关系管理（半成品）-批量保存
 * */
export const batchSavePrdMat = (data) => $api.commonApi.save('/base/prdMat/saveList.json', data)
