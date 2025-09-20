<template>
  <div ref="dashboardCon" class="dashboard-item-con">
    <el-row id="module1" :gutter="15" class="mt15">
      <el-col :span="6" class="module1_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">销售分析</div>
            <div class="inner">
              <div class="flex data-item">
                <div class="flex1 data-item-in item-red">
                  <label class="title">销售金额</label>
                  <div class="info">
                    <span>{{ numberUtils.div(model.saleAnalysis.amt, 10000, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue">
                  <label class="title">订单件数</label>
                  <div class="info">
                    <span>{{ model.saleAnalysis.num || 0 }}</span>
                    件
                  </div>
                </div>
                <div class="flex1 data-item-in item-blue">
                  <label class="title">订单数量</label>
                  <div class="info">
                    <span>{{ model.saleAnalysis.orderNum || 0 }}</span>
                    单
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue2">
                  <label class="title">退货单数</label>
                  <div class="info">
                    <span>{{ model.saleAnalysis.returnNum || 0 }}</span>
                    单
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="radius bgt mt10">
          <div class="radius-con">
            <div class="sub-tit">运费分析</div>
            <div class="inner">
              <div class="flex data-item">
                <div class="flex1 data-item-in item-org">
                  <label class="title">销售运费</label>
                  <div class="info">
                    <span>{{ numberUtils.div(model.freightAnalysis.orderAmt, 10000, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue">
                  <label class="title">成品调拨运费</label>
                  <div class="info">
                    <span>{{ numberUtils.div(model.freightAnalysis.prdAllocAmt, 10000, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
                <div class="flex1 data-item-in item-blue">
                  <label class="title">原辅料调拨运费</label>
                  <div class="info">
                    <span>{{ numberUtils.div(model.freightAnalysis.matAllocAmt, 10000, 4) || 0 }}</span>
                    万元
                  </div>
                </div>
              </div>
              <div class="flex data-item">
                <div class="flex1 data-item-in item-blue2">
                  <label class="title">运费占比</label>
                  <div class="info">
                    <span>{{ freightRatio || 0 }}</span>
                    %
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="12" class="module1_center">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">
              全国客户分布地图
              <div class="fr flex" style="margin-right: -20px">
                <div class="tit-item">
                  经销商
                  <span>{{ model.countrySaleAnalysis.customerCount }}</span>
                  <label>个</label>
                </div>
                <div class="tit-item">
                  二批
                  <span>{{ model.countrySaleAnalysis.secondCustomerCount }}</span>
                  <label>个</label>
                </div>
              </div>
            </div>
            <div class="inner" style="height: 410px">
              <div style="width: 100%; height: 480px">
                <MapPage
                  ref="mapRef"
                  :data="model.countrySaleAnalysis"
                  :style="getZoomScale(zoomScale)"
                  :model="model"
                />
                <!--transform: `scale(1,${zoomScale})`,-->
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="6" class="module1_right">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">
              营销区销售分析
              <div class="fr fs12 fwn">单位：万元</div>
            </div>
            <div class="inner">
              <div v-if="$utils.isNotEmpty(itemModuleData.marketSaleAnalysis)" style="width: 100%; height: 420px">
                <div
                  id="m1RightChart"
                  ref="m1RightChartRef"
                  class="chart"
                  style="width: 100%"
                  :style="getZoomScale(zoomScale)"
                ></div>
                <!--transform: `scale(1,${zoomScale})`,-->
              </div>
              <div v-else class="tc">
                <svg-icon icon-class="empty-blue" class-name="icon-empty" style="margin-top: 80px; font-size: 200px" />
                <p class="fs14" style="padding-left: 30px">暂无数据！</p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row id="module2" :gutter="15" class="mt15">
      <el-col :span="8" class="module2_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">
              重点经销商TOP10
              <div class="fr fs12 fwn">单位：万元</div>
            </div>
            <div class="inner" style="height: 360px">
              <div
                v-if="$utils.isNotEmpty(itemModuleData.emphasisCustomer)"
                id="m2LeftChart"
                ref="m2LeftChartRef"
                class="chart"
                style="width: 100%"
                :style="getZoomScale(zoomScale)"
              ></div>
              <div v-else class="tc">
                <svg-icon icon-class="empty-blue" class-name="icon-empty" style="margin-top: 50px; font-size: 200px" />
                <p class="fs14" style="padding-left: 30px">暂无数据！</p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="7" class="module2_center">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">销售价格结构分析</div>
            <div class="inner">
              <div
                v-if="$utils.isNotEmpty(itemModuleData.salePolicyStructAnalysis)"
                id="m2CenterChart"
                ref="m2CenterChartRef"
                class="chart"
                style="width: 100%"
                :style="{
                  ...getZoomScale(zoomScale),
                  transformOrigin: `50% ${(1 - zoomScale) * 100}%`,
                }"
              ></div>
              <div v-else class="tc">
                <svg-icon icon-class="empty-blue" class-name="icon-empty" style="margin-top: 50px; font-size: 200px" />
                <p class="fs14" style="padding-left: 30px">暂无数据！</p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="9" class="module2_right">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">
              销售代表奖励TOP10
              <div class="fr fs12 fwn">单位：万元</div>
            </div>
            <div class="inner">
              <div
                v-if="$utils.isNotEmpty(m2RightData)"
                id="m2RightChart"
                ref="m2RightChartRef"
                class="chart"
                style="width: 100%"
                :style="{
                  ...getZoomScale(zoomScale),
                }"
              ></div>
              <div v-else class="tc">
                <svg-icon icon-class="empty-blue" class-name="icon-empty" style="margin-top: 50px; font-size: 200px" />
                <p class="fs14" style="padding-left: 30px">暂无数据！</p>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
    <el-row id="module3" :gutter="15" class="mt15">
      <el-col :span="4" class="module3_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">仓库使用率</div>
            <div class="inner">
              <div class="inner-top-info">
                <div id="m3LeftChart" ref="m3LeftChartRef" class="chart" style="width: 100%; height: 140px"></div>
              </div>
              <div class="table-box">
                <el-table
                  ref="m3Table1Ref"
                  :data="model.whUsed.list"
                  style="width: 100%"
                  :max-height="222"
                  :height="222"
                  scrollbar-always-on
                  highlight-current-row
                  :show-header="false"
                  @cell-mouse-enter="m3Table1MouseEnter()"
                  @cell-mouse-leave="m3Table1MouseLeave()"
                >
                  <el-table-column label="" min-width="80" prop="factoryName" align="center" show-overflow-tooltip />
                  <el-table-column label="" min-width="80" prop="whUsed" align="center">
                    <template #default="scope">
                      {{
                        scope.row[scope.column.property]
                          ? delLastZero(scope.row[scope.column.property].toFixed(2))
                          : scope.row[scope.column.property]
                      }}%
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="4" class="module3_left">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">成品库存分析</div>
            <div class="inner">
              <div class="inner-top-info">
                <ul>
                  <li>
                    总品种：
                    <span>{{ model.prdStockAnalysis.prdStockMap.prdCount || 0 }}种</span>
                  </li>
                  <li>
                    总库存：
                    <span>{{ model.prdStockAnalysis.prdStockMap.quantity || 0 }}件</span>
                  </li>
                </ul>
              </div>
              <div class="table-box">
                <el-table
                  ref="m3Table2Ref"
                  :data="model.prdStockAnalysis.list"
                  style="width: 100%"
                  :max-height="222"
                  :height="222"
                  scrollbar-always-on
                  :show-header="false"
                >
                  <el-table-column label="" min-width="80" prop="factoryName" align="center" show-overflow-tooltip />
                  <el-table-column label="" min-width="80" prop="quantity" align="center" />
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="9" class="module3_center">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">实时发货动态</div>
            <div class="inner">
              <div class="sub-chart">
                <div class="inner clearfix">
                  <div style="width: 280px; height: 300px" class="fl">
                    <div
                      id="m3CenterChart"
                      ref="m3CenterChartRef"
                      class="chart"
                      :style="{
                        ...getZoomScale(zoomScale),
                      }"
                    ></div>
                  </div>

                  <div class="fund-payment-table fr" style="width: calc(100% - 280px); height: 270px">
                    <div class="mb10">待装车订单</div>
                    <div class="table-box">
                      <el-table
                        :ref="m3TableRef[2]"
                        :data="model.sendDynamic.list"
                        style="width: 100%"
                        :max-height="255"
                        :height="255"
                        scrollbar-always-on
                      >
                        <el-table-column
                          label="经销商"
                          min-width="70"
                          prop="customerName"
                          align="center"
                          show-overflow-tooltip
                        />
                        <el-table-column label="下单日期" prop="createTs" width="120px" align="center">
                          <template #default="scope">
                            {{ $filters.dateFormat(scope.row.createTs, 'YYYY-MM-DD') }}
                          </template>
                        </el-table-column>
                      </el-table>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="7" class="module3_right">
        <div class="radius bgt">
          <div class="radius-con">
            <div class="sub-tit">成品过期预警</div>
            <div class="inner">
              <div class="table-box">
                <el-table
                  :ref="m3TableRef[3]"
                  :data="model.prdExpire"
                  style="width: 100%"
                  :max-height="298"
                  :height="298"
                  scrollbar-always-on
                >
                  <el-table-column label="成品名称" min-width="80" prop="name" align="center" show-overflow-tooltip />
                  <el-table-column label="库位" min-width="150" prop="location" align="center" show-overflow-tooltip />
                  <el-table-column
                    label="过期天数"
                    prop="overdueDays"
                    min-width="80"
                    align="center"
                    show-overflow-tooltip
                  />
                  <el-table-column label="状态" min-width="80" prop="status" align="center">
                    <template #default="scope">
                      <el-tag
                        v-if="$utils.isNotEmpty(scope.row.status)"
                        effect="dark"
                        :type="statusMap[scope.row.status].type"
                      ></el-tag>
                      {{ statusMap[scope.row.status].name }}
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script lang="ts">
export default {
  name: 'Board',
}
</script>
<script setup lang="ts">
import { getZoomScale } from '@/views/board/components/tools'
import { useBoard } from '@/views/board/useBoard'

import chartDraw from './components/chartDraw'
import MapPage from './components/mapPage.vue'

const getCondition: any = inject('getCondition')
const condition = computed<Board.TDashboard>(() => getCondition())
const getPsConfigList: any = inject('getPsConfigList')
const psConfigList = computed(() => getPsConfigList())
const model = reactive<Board.TBoardModel>({
  countrySaleAnalysis: {},
  emphasisCustomer: [],
  factoryDashboard: {},
  freightAnalysis: {},
  marketSaleAnalysis: [],
  prdExpire: [],
  prdStockAnalysis: {
    list: [],
    prdStockMap: {},
  },
  saleAnalysis: {},
  salePolicyStructAnalysis: {},
  saleRepresentativeRewardTop: [],
  sendDynamic: {},
  whUsed: {},
})

const { loadModelDataByKey } = useBoard({
  condition,
  model,
})

const emit = defineEmits(['item-page-height', 'get-page-loading'])

const props = defineProps({
  model: {
    default: () => ({ saleAnalysis: {} }),
    type: Object,
  },
  scale: {
    default: 1,
    type: Number,
  },
})
const zoomScale = computed(() => props.scale)
const dashboardCon = ref(null)
/* const scale = ref(1)*/

const statusMap = {
  '1': {
    name: '临期',
    type: 'warning',
  },
  '2': {
    name: '过期',
    type: 'danger',
  },
}

/* const loading = ref(true)*/
const showPage = ref(true)

/* const dashboard = ref(null)*/

const mapRef = ref()
// 模块3
const m3TableRef = ref([])
const m3Table1Ref = ref()
const m3Table1CurIndex = ref(null)
const m2RightData = ref([])
const timeTicketTable = reactive({
  m3Table1: null,
  m3Table2: null,
  m3Table3: null,
  m3Table4: null,
})
const itemModuleData = reactive({
  emphasisCustomer: null,
  marketSaleAnalysis: null,
  salePolicyStructAnalysis: null,
})

const freightRatio = computed(() => {
  if (model.saleAnalysis.amt === 0) {
    return 0
  }
  const totalFreightAmt = numberUtils.sum([
    model.freightAnalysis.orderAmt,
    model.freightAnalysis.prdAllocAmt,
    model.freightAnalysis.matAllocAmt,
  ])
  const result = numberUtils.div(totalFreightAmt, model.saleAnalysis.amt, 6)
  return numberUtils.multiply(result, 100, 2)
})

onUnmounted(() => {
  clearTimer()
})
async function open() {
  emit('get-page-loading', true)
  /* console.log('zoom', document.getElementById('dashboard').style.zoom)*/
  showPage.value = false
  await init()
}

async function init() {
  showPage.value = true
  nextTick(async () => {
    emit('item-page-height', dashboardCon.value.offsetHeight)
    loadModelDataByKey('countrySaleAnalysis', () => {
      mapRef.value?.open()
    })
    /* setTimeout(() => {
      loading.value = false
    }, 1000)*/
    _.each(['saleAnalysis', 'freightAnalysis', 'prdStockAnalysis', 'prdExpire'], (key) => {
      loadModelDataByKey(key)
    })
    // 营销区销售分析
    loadModelDataByKey('marketSaleAnalysis', (data) => {
      itemModuleData.marketSaleAnalysis = data
      nextTick(() => {
        if ($utils.isNotEmpty(itemModuleData.marketSaleAnalysis)) {
          chartDraw.drawM1Right(data, 'm1RightChart')
        }
      })
    })

    // 重点经销商TOP10

    loadModelDataByKey('emphasisCustomer', (data) => {
      itemModuleData.emphasisCustomer = data
      nextTick(() => {
        if ($utils.isNotEmpty(itemModuleData.emphasisCustomer)) {
          chartDraw.drawM2Left(data, 'm2LeftChart')
        }
      })
    })
    // 销售价格结构分析
    const priceStructConfigList = _.map(psConfigList.value, (item) => {
      let title = item.title
      if (title.includes('_')) {
        title = item.title.replace(/_/g, '.')
      }
      return {
        prop: `ps${title}`,
        title: `${title}`,
      }
    })
    loadModelDataByKey('salePolicyStructAnalysis', (data) => {
      if (Object.values(data).every((value) => value === 0)) {
        itemModuleData.salePolicyStructAnalysis = null
      } else {
        const newObj = {}
        Object.keys(data).forEach((key) => {
          let newKey = key
          if (key.includes('_')) {
            newKey = key.replace(/_/g, '.')
          }
          newObj[newKey] = data[key]
        })
        itemModuleData.salePolicyStructAnalysis = newObj
        nextTick(() => {
          chartDraw.drawM2Center(newObj, 'm2CenterChart', priceStructConfigList)
        })
      }
    })

    // 销售代表奖励TOP10
    loadModelDataByKey('saleRepresentativeRewardTop', (data) => {
      m2RightData.value = _.map(data, (item) => {
        return { name: item.realName, value: item.amt }
      })
      if ($utils.isNotEmpty(m2RightData.value)) {
        nextTick(() => {
          chartDraw.drawM2Right(m2RightData.value, 'm2RightChart')
        })
      }
    })
    // 仓库使用率
    if (document.getElementById('m3LeftChart')) {
      loadModelDataByKey('whUsed', () => {
        m3Table1MouseLeave()
      })
    }
    // 实时发货动态
    if (document.getElementById('m3CenterChart')) {
      loadModelDataByKey('sendDynamic', (data) => {
        nextTick(() => {
          chartDraw.drawM3Center(data.sendDynamicMap, 'm3CenterChart')
        })
      })
    }

    nextTick(() => {
      setTimeout(() => {
        emit('get-page-loading', false)
      }, 500)
    })
  })
}

/**
 * 仓库使用率-表格高亮
 */
function m3Table1MouseEnter() {
  clearInterval(timeTicketTable.m3Table1)
  timeTicketTable.m3Table1 = null
  // m3Table1CurIndex.value = null
}

function m3Table1MouseLeave() {
  if (m3Table1Ref.value) {
    highlightNextRow(m3Table1Ref, 2500)
  }
}

function highlightNextRow(tRef, time) {
  timeTicketTable.m3Table1 = null
  const tableScrollDom = tRef.value.$refs.bodyWrapper.getElementsByClassName('el-scrollbar__wrap')
  if (tableScrollDom) {
    const tableDom = tableScrollDom[0]
    timeTicketTable.m3Table1 = setInterval(() => {
      const rows = tableDom.getElementsByTagName('tr')
      if (m3Table1CurIndex.value === null || m3Table1CurIndex.value === rows.length - 1) {
        m3Table1CurIndex.value = 0
      } else {
        m3Table1CurIndex.value++
      }
      if (model.whUsed.list.length > 0) {
        const percent = model.whUsed.list[m3Table1CurIndex.value].whUsed
        chartDraw.drawM3Left(percent, 'm3LeftChart')
        // scrollToHighlightedRow
        nextTick(() => {
          const rows = tableDom.getElementsByTagName('tr')
          const tableBody = tableDom.querySelector('tbody')
          const rowHeight = tRef.value.$el
            .querySelectorAll('.el-table__body')[0]
            .querySelectorAll('.el-table__row')[0].offsetHeight
          if (!tableBody) {
            return
          }
          for (let i = 0; i < rows.length; i++) {
            rows[i].classList.remove('highlighted')
          }
          rows[m3Table1CurIndex.value].classList.add('highlighted')
          const highlightedRow = tableBody.querySelector('.highlighted')
          if (!highlightedRow) {
            return
          }
          if (highlightedRow.offsetTop < tableDom.clientHeight - 3) {
            tableDom.scrollTop = 0
          } else {
            tableDom.scrollTop += rowHeight
          }
        })
      }
    }, time)
  }
}

function delLastZero(num) {
  let str = String(num)
  if (str.includes('.')) {
    for (let i = 1; i < str.length; i++) {
      if (str[str.length - i] === '0') {
        str = str.substr(0, str.length - 1)
      }
    }
  }
  return Number(str)
}
function clearTimer() {
  m3Table1MouseEnter()
  chartDraw.clearDrawTimer()
}
defineExpose({ clearTimer, open })
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.dashboard-item-con {
  overflow: hidden;
  box-sizing: border-box;
  padding: 5px 80px 15px;
  .module1_left,
  .module1_right,
  .module1_center {
    .radius-con {
      height: 455px;
      .chart {
        height: 420px;
      }
    }
  }
  .module2_left,
  .module2_right,
  .module2_center {
    .radius-con {
      height: 400px;
      .inner {
        height: 340px;
      }
      .chart {
        height: 100%;
      }
    }
  }
  .module3_left,
  .module3_right,
  .module3_center {
    .radius-con {
      height: 360px;
    }
  }
  .module3_center {
    .radius-con {
      .inner {
        height: 340px;
      }
      .chart {
        height: 100%;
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
  .module1_left {
    .radius-con {
      height: 222px;
      .inner {
        margin-top: -5px;
      }
      .data-item {
        margin-bottom: 8px;
      }
    }
  }
  .module1_center {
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
