<template>
  <div ref="dashboardCon" class="dashboard-item-con">
    <el-row id="module1" :gutter="15" class="mt15">
      <el-col :span="6" class="module1_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">采购金额分析</div>
            <div class="inner">
              <div class="flex data-item">
                <div class="flex1 data-item-in item-red">
                  <label class="title">采购总金额</label>
                  <div class="info">
                    <span>
                      {{ numberUtils.round(purchaseModel.baseTotalOrderAmount['采购总金额'], 4) || 0 }}
                    </span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue">
                  <label class="title">已支付金额</label>
                  <div class="info">
                    <span>{{ numberUtils.round(purchaseModel.baseTotalOrderAmount['已支付金额'], 4) || 0 }}</span>
                    万元
                  </div>
                </div>
                <div class="flex1 data-item-in item-blue">
                  <label class="title">待支付金额</label>
                  <div class="info">
                    <span>{{ numberUtils.round(purchaseModel.baseTotalOrderAmount['待支付金额'], 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue2">
                  <label class="title">支付比例</label>
                  <div class="info">
                    <span>{{ purchaseModel.baseTotalOrderAmount['支付比例'] || 0 }}</span>
                    %
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="radius bgt mt10 radius-chart">
          <div class="radius-con">
            <div class="sub-tit">采购订单分析</div>
            <div class="inner tc">
              <div
                id="m1LeftChart"
                ref="m1LeftChartRef"
                class="chart"
                style="display: inline-block; margin: 0 auto; width: 80%"
              ></div>
              <div class="chart-right">
                <p>
                  准交率：
                  <span>{{ purchaseModel.orderAccuracy['准交率'] }}</span>
                  <label>%</label>
                </p>
                <p>
                  偏差率：
                  <span>{{ purchaseModel.orderAccuracy['偏差率'] }}</span>
                  <label>%</label>
                </p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="11" class="module1_center">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">月采购支付分析</div>
            <div class="inner">
              <div class="chart">
                <div
                  v-if="$utils.isNotEmpty(purchaseModel.purchasePayGroupMonth)"
                  id="m1CenterChart"
                  ref="m1CenterChartRef"
                  :style="getZoomScale(zoomScale)"
                ></div>
                <div v-else class="tc">
                  <svg-icon
                    icon-class="empty-blue"
                    class-name="icon-empty"
                    style="margin-top: 50px; font-size: 200px"
                  />
                  <p class="fs14" style="padding-left: 30px">暂无数据！</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="7" class="module1_right">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">
              货物采购金额TOP10
              <div class="fr fs12 fwn">单位：万元</div>
            </div>
            <div class="inner">
              <div class="chart" style="height: 370px">
                <div
                  v-if="$utils.isNotEmpty(itemModuleData.matAmountTop10)"
                  id="m1RightChart"
                  ref="m1RightChartRef"
                  :style="getZoomScale(zoomScale)"
                ></div>
                <div v-else class="tc">
                  <svg-icon
                    icon-class="empty-blue"
                    class-name="icon-empty"
                    style="margin-top: 50px; font-size: 200px"
                  />
                  <p class="fs14" style="padding-left: 30px">暂无数据！</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row id="module2" :gutter="15" class="mt15">
      <el-col :span="6" class="module2_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">产能产值分析</div>
            <div class="inner">
              <div class="flex data-item">
                <div class="flex1 data-item-in item-org">
                  <label class="title">总产值</label>
                  <div class="info">
                    <span>{{ numberUtils.round(productionModel.analysisDTO.productionValue, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue">
                  <label class="title">总产能</label>
                  <div class="info">
                    <span>{{ productionModel.analysisDTO.productionWeight || 0 }}</span>
                    吨
                  </div>
                </div>
                <div class="flex1 data-item-in item-blue">
                  <label class="title">生产成本</label>
                  <div class="info">
                    <span>{{ numberUtils.round(productionModel.analysisDTO.productionCost, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue2">
                  <label class="title">生产利润比</label>
                  <div class="info">
                    <span>{{ productionModel.analysisDTO.profitRatio || 0 }}</span>
                    %
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="radius bgt mt10 radius-chart">
          <div class="radius-con">
            <div class="sub-tit">产能价格结构分析</div>
            <div class="inner">
              <div class="chart">
                <div id="m2LeftChart" ref="m2LeftChartRef" :style="getZoomScale(zoomScale)"></div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="11" class="module2_center">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">达产率VS产线利用率</div>
            <div class="inner">
              <div
                v-if="$utils.isNotEmpty(productionModel.productionRatio)"
                id="m2CenterChart"
                ref="m2CenterChartRef"
                class="chart"
                style="width: 100%"
              ></div>

              <div v-else class="tc">
                <svg-icon icon-class="empty-blue" class-name="icon-empty" style="margin-top: 50px; font-size: 200px" />
                <p class="fs14" style="padding-left: 30px">暂无数据！</p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="7" class="module2_right">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">产量排名top10</div>
            <div class="inner">
              <div class="table-box">
                <el-table
                  ref="prdTableRef"
                  :data="productionModel.prdRankList"
                  style="width: 100%"
                  :max-height="360"
                  :height="360"
                  scrollbar-always-on
                >
                  <el-table-column
                    label="产品名称"
                    min-width="120"
                    prop="prdName"
                    align="center"
                    show-overflow-tooltip
                  />
                  <el-table-column
                    label="产量(件)"
                    min-width="80"
                    prop="trayAmount"
                    align="center"
                    show-overflow-tooltip
                  />
                  <el-table-column
                    label="货值(万元)"
                    prop="productionValue"
                    min-width="80"
                    align="center"
                    show-overflow-tooltip
                  />
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script setup lang="ts">
import { getZoomScale } from '@/views/board/components/tools'
import { useBoard } from '@/views/board/useBoard'

import chartDraw from './components/chartDraw'

const { purchaseKeys } = useBoard()

const emit = defineEmits(['item-page-height', 'get-page-loading'])

const props = defineProps({
  scale: {
    default: 1,
    type: Number,
  },
})
const zoomScale = computed(() => props.scale)

const getCondition: any = inject('getCondition')

const condition = computed<Board.TDashboard>(() => getCondition())

const model = reactive<Board.TBoardModel>({
  factoryDashboard: {
    analysisDTO: {},
    prdRankList: [],
    priceStruct: {},
    productionRatio: [],
  },
})

const itemModuleData = reactive({
  matAmountTop10: null,
})
const { loadModelDataByKey } = useBoard({
  condition,
  model,
})

// @ts-ignore
const productionModel = computed<Board.ProductionDashboard>(() => {
  return model.factoryDashboard
})

const purchaseModel = computed<any>(() => {
  return Object.assign.apply(
    null,
    _.map(purchaseKeys, (key) => {
      return { [key]: commonUtils.mapKeyValue(model[key], 'label', 'value') }
    }),
  )
})

const showPage = ref(true)
const dashboardCon = ref(null)

onUnmounted(() => {
  clearTimer()
})
async function open() {
  emit('get-page-loading', true)
  showPage.value = false
  await init()
}

async function init() {
  showPage.value = true
  nextTick(async () => {
    emit('item-page-height', dashboardCon.value.offsetHeight)
    loadModelDataByKey('baseTotalOrderAmount')
    // 营销区销售分析
    if (document.getElementById('m1LeftChart')) {
      loadModelDataByKey('orderAccuracy', () => {
        nextTick(() => {
          chartDraw.drawM1Left(purchaseModel.value.orderAccuracy, 'm1LeftChart')
        })
      })
    }
    // 月采购支付分析
    loadModelDataByKey('purchasePayGroupMonth', () => {
      if ($utils.isNotEmpty(purchaseModel.value.purchasePayGroupMonth)) {
        nextTick(() => {
          chartDraw.drawM1Center(purchaseModel.value.purchasePayGroupMonth, 'm1CenterChart')
        })
      }
    })

    // 货物采购金额TOP10
    loadModelDataByKey('matAmountTop10', (data) => {
      itemModuleData.matAmountTop10 = data
      if ($utils.isNotEmpty(itemModuleData.matAmountTop10)) {
        nextTick(() => {
          chartDraw.drawM1Right(data, 'm1RightChart')
        })
      }
    })
    loadModelDataByKey('factoryDashboard', () => {
      nextTick(() => {
        // 产能价格结构分析
        if (document.getElementById('m2LeftChart')) {
          chartDraw.drawM2Left(productionModel.value.priceStruct, 'm2LeftChart')
        }
        // 达产率VS产线利用率
        if (document.getElementById('m2CenterChart')) {
          chartDraw.drawM2Center(productionModel.value.productionRatio, 'm2CenterChart')
        }
      })
    })
    nextTick(() => {
      setTimeout(() => {
        emit('get-page-loading', false)
      }, 500)
    })
  })
}
function clearTimer() {
  chartDraw.clearDrawTimer()
}
defineExpose({ clearTimer, open })
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.dashboard-item-con {
  overflow: hidden;
  box-sizing: border-box;
  padding: 5px 80px 15px;
  .module1_right,
  .module1_center {
    .radius-con {
      height: 430px;
      .chart {
        height: 370px;
      }
    }
  }
  .module2_right,
  .module2_center {
    .radius-con {
      height: 430px;
      .chart {
        height: 370px;
      }
    }
  }
  .inner-top-info {
    overflow: hidden;
    height: 70px;
    ul {
      margin-top: 5px;
      padding-left: 10px;
      line-height: 25px;
      span {
        color: #e6a23c;
      }
    }
  }
  .module1_left,
  .module2_left {
    .radius-con {
      height: 210px;
      .inner {
        margin-top: -5px;
      }
    }
    .radius-chart {
      .radius-con {
        position: relative;
        height: 210px;
        .chart {
          height: 160px;
        }
      }
      .chart-right {
        position: absolute;
        right: 20px;
        bottom: 20px;
        z-index: 2;
        font-size: 12px;
        color: #fff;
        span {
          color: #f59a23;
        }
        label {
          color: #f59a23;
        }
      }
    }
  }
  .module1_center,
  .module2_center {
    .sub-tit {
      .tit-item {
        position: relative;
        margin: 5px 8px;
        padding: 0 12px;
        border-radius: 5px;
        height: 33px;
        background: linear-gradient(270deg, rgba(52, 141, 245, 0) 0%, rgba(52, 141, 245, 0.25) 100%);
        line-height: 33px;
        font-weight: normal;
        font-size: 12px;
        span {
          margin: 0 5px;
          vertical-align: -3px;
          font-size: 18px;
          color: #ff8f26;
        }
        label {
          font-size: 12px;
        }
      }
    }
  }
}
.icon-empty {
  display: inline-block;
  margin: 30px auto 10px;
  font-size: 140px;
}
.enter-tip {
  position: absolute;
  right: 5px;
  top: 9px;
  box-sizing: border-box;
  border: 1px solid rgba(113, 163, 246, 1);
  min-width: 20px;
  height: 20px;
  cursor: pointer;
  line-height: 20px;
  text-align: center;
  color: rgba(113, 163, 246, 1);
  :deep(.el-icon) {
    margin-top: 2px;
  }
}
</style>
