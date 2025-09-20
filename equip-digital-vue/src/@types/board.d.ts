// eslint-disable-next-line no-unused-vars
declare namespace Board {
  export interface IDashboardVO {
    endDate: Date
    factoryId: string
    factoryName: string
    startDate: Date
    subFactoryCode: string
  }

  export interface IDashboardVOExt extends IDashboardVO {
    dateRange: Date[]
    subFactory: string
  }

  interface SaleAnalysis {
    returnNum: number
    num: number
    amt: number
    orderNum: number
  }
  interface FreightAnalysis {
    prdAllocAmt: number
    matAllocAmt: number
    orderAmt: number
    freightRatio: number
  }
  interface CountrySaleAnalysisItem {
    secondCustomerCount: number
    province: string
    provinceCode: string
    num: number
    amt: number
    customerCount: number
  }
  interface CountrySaleAnalysis {
    secondCustomerCount: number
    list: CountrySaleAnalysisItem[]
    customerCount: number
  }
  interface MarketSaleAnalysis {
    planAmt: number
    realAmt: number
    areaId: string
    areaName: string
  }
  interface EmphasisCustomer {
    customerId: string
    amt: number
    customerName: string
  }
  interface SalePolicyStructAnalysis {
    priceStruct1: number
    priceStruct3: number
    priceStruct2: number
  }
  interface SaleRepresentativeRewardTop {
    realName: string
    amt: number
    saleUserId: string
  }

  interface WhUsedItem {
    seqNo: number
    factoryId: string
    whUsed: number
    factoryName: string
  }
  interface WhUsed {
    totalWhUsed: number
    list: WhUsedItem[]
  }

  interface PrdStockMap {
    quantity: number
    comingQuantity: number
    prdCount: number
  }
  interface PrdStockAnalysisItem {
    quantity: number
    factoryId: string
    factoryName: string
  }
  interface PrdStockAnalysis {
    prdStockMap: PrdStockMap
    list: PrdStockAnalysisItem[]
  }

  interface SendDynamicMap {
    completeNum: number
    totalNum: number
    waitNum: number
  }
  interface SendDynamicItem {
    carNo: string
    createTs: string
    customerName: string
  }
  export interface SendDynamic {
    sendDynamicMap: SendDynamicMap
    list: SendDynamicItem[]
  }

  interface PrdExpire {
    name: string
    overdueDays?: number
    location: string
    status?: string
  }

  interface PriceStruct {
    moreThanTwo: number
    betweenOneAndTwo: number
    lessThanOne: number
  }
  interface ProductionRatio {
    productionPercent: number
    lineUsePercent: number
    factoryId: string
    factoryName: string
  }
  interface PrdRank {
    prdName: string
    productionValue: number
    trayAmount: number
  }
  interface AnalysisDTO {
    productionCost: number
    productionValue: number
    productionWeight: number
    profitRatio: number
  }
  interface ProductionDashboard {
    priceStruct: Partial<PriceStruct>
    productionRatio: Partial<ProductionRatio>[]
    prdRankList: Partial<PrdRank>[]
    analysisDTO: Partial<AnalysisDTO>
  }

  interface IBoardModel {
    saleAnalysis: Partial<SaleAnalysis>
    freightAnalysis: Partial<FreightAnalysis>
    countrySaleAnalysis: Partial<CountrySaleAnalysis>
    marketSaleAnalysis: Partial<MarketSaleAnalysis>[]
    emphasisCustomer: Partial<EmphasisCustomer>[]
    salePolicyStructAnalysis: Partial<SalePolicyStructAnalysis>
    saleRepresentativeRewardTop: Partial<SaleRepresentativeRewardTop>[]
    whUsed: Partial<WhUsed>
    prdStockAnalysis: Partial<PrdStockAnalysis>
    sendDynamic: Partial<SendDynamic>
    prdExpire: Partial<PrdExpire>[]
    factoryDashboard: Partial<ProductionDashboard>
    baseTotalOrderAmount: any
    orderAccuracy: any
    purchasePayGroupMonth: any
    matAmountTop10: any
  }

  export type TDashboard = Partial<IDashboardVOExt>
  export type TBoardModel = Partial<IBoardModel>
}
