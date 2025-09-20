declare namespace Rtn {
  export interface IWhRtnReqVO {
    applyTs: string;
    billNo: string;
    createTs: string;
    createUserId: string;
    createUserName: string;
    dtlList: IWhRtnReqDtlVO[];
    excInApplyTs: string;
    excInDtlList: IWhRtnExcDtlVO[];
    excInIsException: string;
    excOutApplyTs: string;
    excOutDtlList: IWhRtnExcDtlVO[];
    excOutIsException: string;
    factoryId: string;
    id: string;
    rowNo: number;
    rowState: number;
    rtnWhId: string;
    rtnWhName: string;
    status: string;
    updateTs: string;
    updateUserId: string;
  }
  export interface IWhRtnReqDtlVO {
    calculateCapacity: string;
    calculateQuantity: number;
    calculateUnit: string;
    createTs: string;
    createUserId: string;
    excInCalculateQuantity: number;
    excInQuantity: number;
    excOutCalculateQuantity: number;
    excOutQuantity: number;
    factoryId: string;
    id: string;
    isPackaging: string;
    isStandard: string;
    matId: string;
    matName: string;
    matSourceType: string;
    model: string;
    quantity: number;
    remark: string;
    rowNo: number;
    rowState: number;
    rtnReqId: string;
    rtnWhId: string;
    seqNo: number;
    specification: string;
    unit: string;
    updateTs: string;
    updateUserId: string;
    whName: string;
  }
  export interface IWhRtnExcDtlCombVO {
    areaId: string;
    areaName: string;
    calculateCapacity: string;
    calculateQuantity: number;
    calculateUnit: string;
    combTrayCode: string;
    combTrayDtlId: string;
    createTs: string;
    createUserId: string;
    factoryId: string;
    id: string;
    isPackaging: string;
    isStandard: string;
    locationId: string;
    matId: string;
    matName: string;
    matSourceType: string;
    model: string;
    packagingList: Mat.IPackagingDtlVO[];
    quantity: number;
    rowNo: number;
    rowState: number;
    rtnExcId: string;
    rtnReqId: string;
    seqNo: number;
    specification: string;
    supportTrayCode: string;
    supportTrayDtlId: string;
    type: string;
    unit: string;
    updateTs: string;
    updateUserId: string;
    whId: string;
    whName: string;
    xAxis: string;
    yAxis: string;
  }

  export interface IWhRtnExcDtlVO {
    areaId: string;
    areaName: string;
    calculateCapacity: string;
    calculateQuantity: number;
    calculateUnit: string;
    combList: IWhRtnExcDtlCombVO[];
    createTs: string;
    createUserId: string;
    factoryId: string;
    id: string;
    isComb: string;
    isPackaging: string;
    isStandard: string;
    locationId: string;
    matId: string;
    matName: string;
    matSourceType: string;
    model: string;
    packagingList: Mat.IPackagingDtlVO[];
    quantity: number;
    rowNo: number;
    rowState: number;
    rtnReqId: string;
    seqNo: number;
    specification: string;
    trayCode: string;
    trayDtlId: string;
    type: string;
    unit: string;
    updateTs: string;
    updateUserId: string;
    whId: string;
    whName: string;
    xAxis: string;
    yAxis: string;
  }

  type TWhRtnReq = Partial<IWhRtnReqVO>
  type TWhRtnReqDtl = Partial<IWhRtnReqDtlVO>
  type TWhRtnExcDtl = Partial<IWhRtnExcDtlVO>
  type TWhRtnExcDtlComb = Partial<IWhRtnExcDtlCombVO>

}
