/**
 * 获取规格型号$utils.businessUtils.getSpecModel(data)
 * */
export const getSpecModel = (data) => {
  if (!!data.specification && !!data.model) {
    return data.specification + '/' + data.model
  }
  if (data.specification) {
    return data.specification
  }
  if (data.model) {
    return data.model
  }
}
/**
 * 获取物料容量$utils.businessUtils.getMatCapacity(data)
 * */
export const getMatCapacity = (data) => data.layers * data.piecesPerLayer
/**
 * 获库位$utils.businessUtils.getLocation(data)
 * */
export const getLocation = (data) => {
  if (!!data.areaName && !!data.xAxis && !!data.yAxis) {
    return data.areaName + '区' + data.xAxis + '排' + data.yAxis + '垛'
  }
}
/**
 * 获原库位$utils.businessUtils.getOrigLocation(data)
 * */
export const getOrigLocation = (data) => {
  if (!!data.origAreaName && !!data.origXAxis && !!data.origYAxis) {
    return data.origAreaName + '区' + data.origXAxis + '排' + data.origYAxis + '垛'
  }
}
/**
 * 获新库位$utils.businessUtils.getNewLocation(data)
 * */
export const getNewLocation = (data) => {
  if (!!data.newAreaName && !!data.newXAxis && !!data.newYAxis) {
    return data.newAreaName + '区' + data.newXAxis + '排' + data.newYAxis + '垛'
  }
}
/**
 * 物料相关列表扩展
 * */
export const getMaterialListExt = (list) =>
  _.map(list, (item) => ({
    ...item,
    matNameWithSpec: `${item.name || item.matName}（${item.specification}）`,
  }))
/**
 * 获取包装数量
 * */
export const getPackingQuantity = (item, quantityKey = 'quantity') =>
  _.round(item[quantityKey] / item.calculateCapacity, 1)

/**
 * 获取计量数量
 * */
export const getCalcQuantity = (item, quantityKey = 'quantity') =>
  _.round(item[quantityKey] * item.calculateCapacity, 0)

/**
 * 计量单位数量换算 - 当前需要显示计量单位
 * */
export const getQuantityByPackToCalc = (item, quantityKey = 'quantity') => {
  if (item.unitType === Code.UNIT_TYPE._1) {
    return getCalcQuantity(item, quantityKey)
  }
  return item[quantityKey]
}
/**
 * 包装单位数量换算 - 当前需要显示计量单位
 * */
export const getQuantityByCalcToPack = (item, quantityKey = 'quantity') => {
  if (item.unitType === Code.UNIT_TYPE._2) {
    return getPackingQuantity(item, quantityKey)
  }
  return item[quantityKey]
}

/**
 * 获取Y-(用calculateQuantity计算)
 * */
export const getY = (item, key1 = 'calculateQuantity', key2 = 'calculateCapacity') =>
  item[key1] === 0 || item[key2] === 0 ? 0 : item[key1] / item[key2]

/**
 * 获取垛数YAxis-(用calculateQuantity计算)
 * */
export const getYAxis = (item, key1 = 'calculateQuantity', key2 = 'calculateCapacity') =>
  getY(item, key1, key2) === 0 || getMatCapacity(item) === 0
    ? 0
    : Math.floor(getY(item, key1, key2) / getMatCapacity(item))
/**
 * 获取排数XAxis-(用calculateQuantity计算)
 * */
export const getXAxis = (item, key1 = 'calculateQuantity', key2 = 'calculateCapacity') =>
  getY(item, key1, key2) === 0 || getMatCapacity(item) === 0
    ? 0
    : _.round(getY(item, key1, key2) % getMatCapacity(item), 2)

/**
 * 获取箱数-(calculateCapacity)
 * */
export const getChest = (item, key1 = 'calculateQuantity', key2 = 'calculateCapacity') =>
  Math.floor(getXAxis(item, key1, key2))
/**
 * 获取计量数2-(calculateCapacity)
 *
 * */
export const getCalcQuantityItem = (item, key1 = 'calculateQuantity', key2 = 'calculateCapacity') =>
  getXAxis(item, key1, key2) - Math.floor(getXAxis(item, key1, key2))
/**
 * 获取包装数量和计量数量显示
 * */
export const getQuantityAndCalcQuantityText = (
  data,
  quantityKey = 'quantity',
  calcQuantityKey = 'calculateQuantity',
  options?,
) => {
  const { isPackagingOnlyShowCalcQuantity = false } = options || {}
  const quantity = data[quantityKey]
  if ($utils.isEmpty(quantity)) {
    return ''
  }
  if (data.goodsType === Code.GOODS_TYPE._2) {
    return `${quantity} ${data.unit}`
  }
  if (data.isStandard === TRUE) {
    const calcQuantity = $utils.isNotEmpty(data[calcQuantityKey])
      ? data[calcQuantityKey]
      : $utils.numberUtils.round(quantity * data.calculateCapacity) || ''
    return `${quantity} ${data.unit} = ${calcQuantity} ${data.calculateUnit}`
  }
  if (data.isPackaging === TRUE) {
    const calcQuantity = data[calcQuantityKey] || ''
    if (isPackagingOnlyShowCalcQuantity) {
      return `${calcQuantity} ${data.calculateUnit}`
    }
    return `${quantity} ${data.unit} = ${calcQuantity} ${data.calculateUnit}`
  }
  return `${quantity} ${data.calculateUnit}`
}
