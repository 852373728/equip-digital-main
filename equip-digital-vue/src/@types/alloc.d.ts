declare namespace Alloc {
  interface IAllocVO {
    applyDate: string
    billNo: string
    createTs: string
    createUserId: string
    createUserName: string
    existsTo: string
    fromEndDate: string
    fromFactoryId: string
    fromFactoryName: string
    goodsType: string
    id: string
    isException: string
    list: TAllocDtlVO[]
    rowNo: number
    rowState: number
    status: string
    toFactoryId: string
    toFactoryName: string
    trayType: string
    updateTs: string
    updateUserId: string
  }

  interface IAllocDtlVO {
    allocId: string
    availableQuantity: number
    createTs: string
    createUserId: string
    fromQuantity: number
    fromWhNames: string
    goodsCode: string
    goodsId: string
    goodsName: string
    goodsType: string
    id: string
    model: string
    otherQuantity: number
    packagingQuantity: number
    prdBarCodeStr: string
    quantity: number
    remark: string
    rowNo: number
    rowState: number
    seqNo: number
    specification: string
    stockpileQuantity: number
    toQuantity: number
    unit: string
    unitType: string
    updateTs: string
    updateUserId: string
  }

  type TAllocVO = Partial<IAllocVO>
  type TAllocDtlVO = Partial<TAllocDtlVO>

}
