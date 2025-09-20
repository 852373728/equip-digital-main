declare namespace Statistics {

  export interface IGoodsStatisticsVO {
    calculateUnit: string;
    endDate: number;
    factoryList: TGoodsStatisticsFactory[];
    goodsCode: string;
    goodsId: string;
    goodsName: string;
    goodsType: string;
    isPackaging: string;
    isStandard: string;
    model: string;
    rowNo: number;
    rowState: number;
    specification: string;
    startDate: number;
    totalInCalculateQuantity: number;
    totalInQuantity: number;
    totalOutCalculateQuantity: number;
    totalOutQuantity: number;
    totalStockCalculateQuantity: number;
    totalStockQuantity: number;
    unit: string;
    year: string | Date;
    yearEndDate: string;
    yearInCalculateQuantity: number;
    yearInQuantity: number;
    yearOutCalculateQuantity: number;
    yearOutQuantity: number;
    yearStartDate: string;
    dateRange: Date[]
  }

  export interface IGoodsStatisticsFactoryVO {
    applyDate: string;
    billNo: string;
    factoryId: string;
    factoryName: string;
    jumpType: string;
    rowNo: number;
    rowState: number;
    totalInCalculateQuantity: number;
    totalInQuantity: number;
    totalOutCalculateQuantity: number;
    totalOutQuantity: number;
    totalStockCalculateQuantity: number;
    totalStockQuantity: number;
  }

  export interface IGoodsStatisticsDtlVO {
    endDate: string;
    factoryInList: TGoodsStatisticsFactory[];
    factoryOutList: TGoodsStatisticsFactory[];
    goodsCode: string;
    goodsId: string;
    goodsName: string;
    goodsType: string;
    model: string;
    rowNo: number;
    rowState: number;
    specification: string;
    startDate: string;
    totalIn: number;
    totalOut: number;
    totalStock: number;
    unit: string;
    year: string;
  }

  type TGoodsStatistics = Partial<IGoodsStatisticsVO>
  type TGoodsStatisticsFactory = Partial<IGoodsStatisticsFactoryVO>
  type TGoodsStatisticsDtl = Partial<IGoodsStatisticsDtlVO>
}
