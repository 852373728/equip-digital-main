export function useBoard(options?) {
  const { condition, model } = options || {}

  const boardKeys = [
    'saleAnalysis',
    'freightAnalysis',
    'countrySaleAnalysis',
    'marketSaleAnalysis',
    'emphasisCustomer',
    'salePolicyStructAnalysis',
    'saleRepresentativeRewardTop',
    'whUsed',
    'prdStockAnalysis',
    'sendDynamic',
    'prdExpire',
    'factoryDashboard',
  ]

  const purchaseKeys = ['baseTotalOrderAmount', 'orderAccuracy', 'purchasePayGroupMonth', 'matAmountTop10']

  const getDashboardRemoteData = (key) => {
    return $api.commonApi.getInfo(`/dashboard/${key}.json`, condition.value, { method: 'post' })
  }

  const loadModelDataByKey = (key, handler?) => {
    if (_.includes(boardKeys, key)) {
      $api.commonApi.getInfo(`/dashboard/${key}.json`, condition.value, { method: 'post' }).then((data) => {
        Object.assign(model, { [key]: data })
        if (_.isFunction(handler)) {
          handler(data)
        }
      })
    } else {
      $api.commonApi.getInfo(`/dashboardPurchase/${key}.json`, condition.value, { method: 'post' }).then((dataStr) => {
        const data = JSON.parse(dataStr)
        Object.assign(model, { [key]: data })
        if (_.isFunction(handler)) {
          handler(data)
        }
      })
    }
  }

  return {
    boardKeys,
    getDashboardRemoteData,
    loadModelDataByKey,
    purchaseKeys,
  }
}
