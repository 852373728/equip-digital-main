<template>
  <div id="homePage" class="dashboard-box">
    <div id="dashboard" class="dashboard-inner">
      <el-form :model="searchModel" label-width="70px" size="small">
        <div class="dashboard-top">
          <div class="form-left fl">
            <el-form-item label="工厂" class="mb0 fl" style="width: 230px" label-width="50px">
              <paging-select
                v-model="searchModel.factoryId"
                v-model:label="searchModel.factoryName"
                placeholder="请选择"
                :action="$api.base.baseApi.getFactorySelectList2"
                option-value-field="value"
                option-label-field="label"
                :show-pagination="false"
                @change="handleFactoryChange"
              ></paging-select>
            </el-form-item>
          </div>
          <label class="title">“木伦河集团”数据分析看板</label>
          <div class="form-right fr">
            <ul class="time-inner">
              <li
                v-for="(item, index) in timeList"
                :key="index"
                :class="index === timeActiveIndex ? 'active' : ''"
                @click="timeClick(item, index)"
              >
                {{ item.label }}
              </li>
            </ul>
            <div style="display: inline-block" class="vt">
              <el-form-item label="" class="mb0" style="width: 200px" label-width="0">
                <el-date-picker
                  v-model="searchModel.dateRange"
                  type="daterange"
                  range-separator="至"
                  start-placeholder="开始时间"
                  end-placeholder="结束时间"
                  :default-time="defaultDateRange"
                  style="width: 185px"
                  :clearable="false"
                  @change="handleDateChange"
                />
              </el-form-item>
            </div>
            <div class="screen">
              <svg-icon
                :icon-class="isFullscreen ? 'exit-fullscreen' : 'fullscreen'"
                class-name="icon-exit-fullscreen"
                title="全屏"
                @click="toggleFullscreen()"
              />
            </div>
          </div>
        </div>
      </el-form>
      <div
        v-loading="loading"
        class="dashboard-con dashboard-loading"
        element-loading-text="数据正在努力加载..."
        element-loading-background="rgba(4, 31, 108,0.95)"
      >
        <el-button class="swiper-button-prev" @click="onSlideChange('leftToRight')"></el-button>
        <el-button class="swiper-button-next" @click="onSlideChange('rightToLeft')"></el-button>
        <el-scrollbar always class="swiper-scrollbar">
          <div v-if="showPage" class="swiper-box">
            <div class="swiper-container swiper-con" :style="{ height: swiperHeight + 'px' }">
              <transition :name="transName">
                <div v-show="swiperActiveIndex === 0" class="dashboard-item-con">
                  <BoardItem1
                    v-if="showItemPage1"
                    ref="boardItem1"
                    :cur-time-index="curIndex"
                    :scale="scale"
                    @item-page-height="setItemPageHeight"
                    @get-page-loading="getPageLoading"
                  />
                </div>
              </transition>
              <transition v-show="swiperActiveIndex === 1" :name="transName">
                <div class="dashboard-item-con">
                  <BoardItem2
                    v-if="showItemPage2"
                    ref="boardItem2"
                    :cur-time-index="curIndex"
                    :scale="scale"
                    @item-page-height="setItemPageHeight"
                    @get-page-loading="getPageLoading"
                  />
                </div>
              </transition>
            </div>
          </div>
        </el-scrollbar>
      </div>

      <!--      <div v-if="showPage" id="swiperBox" :style="{ height: swiperHeight }">-->
      <!--        <div-->
      <!--          v-loading="itemPageLoading"-->
      <!--          class="swiper-container swiper-con"-->
      <!--          element-loading-text="数据正在努力加载..."-->
      <!--          element-loading-background="rgba(4, 31, 108,0.95)"-->
      <!--        >-->
      <!--          <div class="swiper-wrapper">-->
      <!--            <div class="swiper-slide">-->
      <!--              <div v-if="showItemPage1" class="dashboard-item-con">-->
      <!--                <BoardItem1 ref="boardItem1" :cur-time-index="curIndex" />-->
      <!--              </div>-->
      <!--            </div>-->
      <!--            <div class="swiper-slide">-->
      <!--              <div v-if="showItemPage2" class="dashboard-item-con">-->
      <!--                <BoardItem2 ref="boardItem2" :cur-time-index="curIndex" />-->
      <!--              </div>-->
      <!--            </div>-->
      <!--          </div>-->
      <!--        </div>-->
      <!--      </div>-->
    </div>
  </div>
</template>
<script lang="ts" setup>
import screenfull from 'screenfull'

import { setZoom } from '@/views/board/components/tools'

import BoardItem1 from './boardItem1/index.vue'
import BoardItem2 from './boardItem2/index.vue'

const defaultDateRange = [
  commonUtils.getDateWithTime(dayjs().startOf('year'), 0, 0, 0),
  commonUtils.getDateWithTime(new Date(), 23, 59, 59),
]

const scale = ref(1)
const timeList = [
  {
    label: '今日',
    startDate: commonUtils.getDateWithTime(dayjs().startOf('day'), 0, 0, 0),
    value: '1',
  },
  {
    label: '本月',
    startDate: commonUtils.getDateWithTime(dayjs().startOf('month'), 0, 0, 0),
    value: '2',
  },
  {
    label: '本年',
    startDate: commonUtils.getDateWithTime(dayjs().startOf('year'), 0, 0, 0),
    value: '3',
  },
]

const searchModel = reactive<Board.TDashboard>({
  dateRange: defaultDateRange,
  endDate: defaultDateRange[1],
  startDate: defaultDateRange[0],
})
const timeActiveIndex = ref(0)
const curIndex = ref('')
const curIndexName = ref('')
const showPage = ref(false)

const isFullscreen = ref(false)
const dashboard = ref(null)
const boardItem1 = ref(null)
const boardItem2 = ref(null)
const showItemPage1 = ref(false)
const showItemPage2 = ref(false)
const swiperHeight = ref('300rpx')
const loading = ref(false)
const swiperActiveIndex = ref(0)
const transName = ref('')
const psConfigList = reactive({})

const condition = computed(() => {
  const data = _.pick(searchModel, ['startDate', 'endDate'])
  if (searchModel.subFactory === FALSE) {
    Object.assign(data, { factoryId: searchModel.factoryId })
  } else {
    Object.assign(data, { subFactoryCode: searchModel.factoryId })
  }
  return data
})

onDeactivated(() => {
  clearTimer()
})
onBeforeUnmount(() => {
  clearTimer()
})
onUnmounted(() => {
  clearTimer()
})
onMounted(async () => {
  curIndex.value = _.find(timeList, { value: '3' }).value
  curIndexName.value = _.find(timeList, { value: '3' }).label
  timeActiveIndex.value = _.findIndex(timeList, { value: '3' })
  dashboard.value = document.getElementById('dashboard')
  if (dashboard.value) {
    const res = await $api.boardApi.getDashboardPsConfigList()
    Object.assign(psConfigList, res)
    divScale()
    await init()
  }
  window.addEventListener('resize', () => {
    divScale()
  })
  window.addEventListener('keydown', KeyDown, true)
  window.onresize = () => {
    // 调用判断全屏的方法，用来监听
    checkFull()
  }
})

function handleDateRangeChange(date, dateStartKey, dateEndKey) {
  if (_.isArray(date)) {
    Object.assign(searchModel, {
      [dateEndKey]: date[1].getTime(),
      [dateStartKey]: date[0].getTime(),
    })
  } else {
    delete searchModel[dateStartKey]
    delete searchModel[dateEndKey]
  }
}

watch(
  () => searchModel.dateRange,
  (date) => {
    handleDateRangeChange(date, 'startDate', 'endDate')
  },
  { immediate: true },
)

async function init() {
  clearTimer()
  showPage.value = true
  handleSwiperShowItemPage(swiperActiveIndex.value)
}
function divScale() {
  scale.value = dashboard.value.offsetWidth / 1600
  if (scale.value > 1) {
    scale.value = 1
  }
  dashboard.value.style.zoom = scale.value
  setZoom(scale.value)
  // mySwiper.value.update()
}

const timeClick = _.debounce(
  (item, index) => {
    clearTimer()
    showPage.value = false
    timeActiveIndex.value = index
    curIndex.value = item.value
    curIndexName.value = item.label
    searchModel.dateRange = [item.startDate, commonUtils.getDateWithTime(new Date(), 23, 59, 59)]

    nextTick(async () => {
      await init()
    })
  },
  1000,
  { leading: true },
)

function handleDateChange() {
  nextTick(async () => {
    await init()
  })
}

function clearTimer() {
  boardItem1.value?.clearTimer()
  boardItem2.value?.clearTimer()
}
function toggleFullscreen() {
  // @ts-ignore
  screenfull.toggle()
}

function KeyDown(event) {
  if (event.keyCode === 122) {
    event.returnValue = false
    toggleFullscreen()
  }
}
function checkFull() {
  // @ts-ignore
  isFullscreen.value = screenfull.isFullscreen
  if (!isFullscreen.value) {
    jq('#appWrapper').removeClass('fullscreen')
  } else {
    jq('#appWrapper').addClass('fullscreen')
  }
  return isFullscreen.value
}

function onSlideChange(flag) {
  loading.value = false
  transName.value = flag
  swiperActiveIndex.value = swiperActiveIndex.value === 1 ? 0 : 1
  handleSwiperShowItemPage(swiperActiveIndex.value)
}

function handleSwiperShowItemPage(val) {
  clearTimer()
  loading.value = true
  showItemPage1.value = false
  showItemPage2.value = false
  if (val === 0) {
    setTimeout(() => {
      showItemPage1.value = true
      nextTick(() => {
        clearTimer()
        boardItem1.value.open()
        setZoom(scale.value)
      })
    }, 100)
  } else if (val === 1) {
    setTimeout(() => {
      showItemPage2.value = true
      nextTick(() => {
        clearTimer()
        boardItem2.value.open()
        setZoom(scale.value)
      })
    }, 100)
  }
}

function setItemPageHeight(height) {
  swiperHeight.value = height
}
function getPageLoading(flag) {
  loading.value = flag
}

function handleFactoryChange(data) {
  Object.assign(searchModel, { subFactory: data.subFactory })
  init()
}

provide('getCondition', () => condition.value)
provide('getPsConfigList', () => psConfigList)
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.dashboard-box {
  overflow: hidden;
  position: absolute;
  left: 0;
  top: 0;
  width: 100%;
  height: 100%;
  min-height: 100%;
  background: url('@/assets/img/board/bodybg.png') center top repeat;
  background-size: cover;
  .dashboard-inner {
    position: relative;
    box-sizing: border-box;
    padding-top: 60px;
    width: 100%;
    min-width: 900px;
    height: 100%;
    color: #fff;
    .dashboard-top {
      position: absolute;
      left: 0;
      top: 0;
      z-index: 9;
      box-sizing: content-box;
      width: 100%;
      height: 80px;
      background: url('@/assets/img/board/topbg1.png') center bottom no-repeat;
      background-size: 100% 100%;
      text-align: center;
      font-weight: normal;
      font-size: 28px;
      .title {
        display: inline-block;
        background-clip: text;
        line-height: 60px;
        font-family: MicrosoftYaHei-Bold, MicrosoftYaHei, serif;
        font-weight: bold;
        color: #dbedff;
        -webkit-text-fill-color: #fff;
      }
      .time-inner {
        display: inline-block;
        margin-right: 10px;
        vertical-align: top;
        li {
          float: left;
          margin-left: 10px;
          padding: 0 5px;
          min-width: 40px;
          height: 28px;
          background: url('@/assets/img/board/time-bg-n.png') center no-repeat;
          background-size: 100% 100%;
          cursor: pointer;
          line-height: 28px;
          text-align: center;
          font-size: 14px;
          &.active,
          &:hover {
            background-image: url('@/assets/img/board/time-bg-h.png');
            color: #fff;
          }
        }
      }
      .screen {
        display: inline-block;
        margin-left: 20px;
        height: 20px;
        cursor: pointer;
        line-height: 1;
        vertical-align: top;
        color: #fff;
        .icon-fullscreen {
          font-size: 20px;
        }
        .icon-exit-fullscreen {
          font-size: 20px;
        }
      }
      .form-left {
        position: absolute;
        left: 10px;
        top: 5px;
      }
      .form-right {
        position: absolute;
        right: 10px;
        top: 5px;
      }
      :deep(.el-form-item__label) {
        color: #fff;
      }
    }
    .dashboard-con {
      overflow: hidden;
      box-sizing: border-box;
      height: 100%;
      .module1_left,
      .module1_right,
      .module1_center {
        .radius-con {
          height: 400px;
          .chart {
            height: 360px;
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
          .chart {
            height: 300px;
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
    }
  }
  :deep(.dashboard-item-con) {
    .sub-tit {
      position: relative;
      margin-top: -10px;
      padding: 0 10px;
      height: 50px;
      background: url('@/assets/img/board/item-tit-bg.png') center no-repeat;
      background-size: auto 100%;
      line-height: 50px;
      text-align: left;
      font-weight: bold;
      font-size: 16px;
    }
    .bgt {
      font-size: 14px;
      color: #fff;
    }
    .radius {
      background: url('@/assets/img/board/border-bg.png') top no-repeat;
      background-size: 100% 100%;
      &-con {
        position: relative;
        box-sizing: border-box;
        padding: 10px;
        border: 3px solid transparent;
        border-image: url('@/assets/img/board/border-line.png') 3 round;
        &.light {
          &::after {
            position: absolute;
            left: 50%;
            top: 0;
            margin-left: -119px;
            width: 238px;
            height: 5px;
            background: url('@/assets/img/board/light.png') top no-repeat;
            content: '';
          }
        }
      }
      &:hover {
        webkit-transition: all 0.6s ease;
        transition: all 0.6s ease;
      }
    }
    .sub-legend {
      margin-top: -5px;
      text-align: center;
      ul {
        display: inline-block;
        margin: 0 auto;
      }
      li {
        display: inline-block;
        position: relative;
        margin-left: 10px;
        padding: 0 10px 0 25px;
        border: 1px solid #50bb90;
        border-radius: 7px;
        min-width: 70px;
        height: 25px;
        box-shadow: inset 0 1px 26px 0 rgba(29, 143, 110, 0.26);
        line-height: 25px;
        font-size: 12px;
        color: rgba(80, 187, 144, 1);
        &::before {
          position: absolute;
          left: 10px;
          top: 8px;
          border-radius: 50%;
          width: 9px;
          height: 9px;
          background: rgba(80, 187, 144, 1);
          content: '';
        }
        em {
          display: inline-block;
          margin: 0 3px 0 6px;
          font-weight: bold;
          font-size: 14px;
        }
        &.type_success {
          border-color: rgba(80, 187, 144, 1);
          box-shadow: inset 0 1px 26px 0 rgba(80, 187, 144, 0.26);
          color: rgba(80, 187, 144, 1);
          &::before {
            background: rgba(80, 187, 144, 1);
          }
        }
        &.type_warning {
          border-color: rgba(250, 155, 65, 1);
          box-shadow: inset 0 1px 26px 0 rgba(250, 155, 65, 0.26);
          color: rgba(250, 155, 65, 1);
          &::before {
            background: rgba(250, 155, 65, 1);
          }
        }
        &.type_danger {
          border-color: rgba(255, 84, 84, 1);
          box-shadow: inset 0 1px 26px 0 rgba(255, 84, 84, 0.26);
          color: rgba(255, 84, 84, 1);
          &::before {
            background: rgba(255, 84, 84, 1);
          }
        }
      }
    }
  }
}
.dashboard-loading {
  :deep(.circular) {
    width: 30px;
    height: 30px;
  }
  :deep(.circle) {
    stroke-width: 8;
    stroke: #0affff;
  }
  :deep(.el-loading-spinner) {
    top: 20%;
  }
  :deep(.el-loading-text) {
    display: inline-block;
    margin: 0 0 0 10px;
    vertical-align: 6px;
    font-size: 14px;
    color: #fff;
  }
}
.icon-empty {
  display: inline-block;
  margin: 30px auto 10px;
  font-size: 140px;
}
:deep(.el-table) {
  --el-table-border-color: transparent !important;
  border-top: 0 solid transparent !important;
  background-color: transparent !important;
  .el-table__cell {
    padding: 8px 0 !important;
  }
  div.cell {
    padding: 0 5px !important;
    height: 20px;
    line-height: 20px !important;
  }
  th {
    padding-top: 2px !important;
    padding-bottom: 2px !important;
    background: #0a1e77 !important;
    font-size: 14px !important;
    color: #1db7e5 !important;
  }
  .el-table__body-wrapper {
    background-color: #112890 !important;
  }
  tbody {
    tr {
      color: #fff !important;
      &:nth-child(2n + 1) {
        td {
          border-color: #112890 !important;
          background: #112890 !important;
        }
      }
      &:nth-child(2n + 2) {
        td {
          border-color: #0a1e77 !important;
          background: #0a1e77 !important;
        }
      }
      &:hover td {
        background: #1db7e5 !important;
      }
      &.highlighted {
        td {
          background: #1db7e5 !important;
        }
      }
    }
  }
  .el-tag--dark {
    padding: 0;
    border-radius: 50%;
    width: 12px;
    height: 12px;
  }
  .el-table__empty-block {
    border-bottom: none;
    min-height: 200px;
  }
  .el-table__empty-text {
    line-height: 20px;
    font-size: 14px;
    color: #fff;
  }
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
.swiper-box {
  position: relative;
  margin: 0 auto;
  padding: 10px 0;
  width: 100%;
  height: 100%;
  .swiper-slide {
    width: 100% !important;
  }
  .swiper-container {
    min-height: 100%;
  }
  .swiper-con {
    overflow: hidden;
    position: relative;
    left: 0;
    width: 100%;
    height: 100%;
  }
  .dashboard-item-con {
    min-height: 100%;
  }
}
.swiper-button-prev,
.swiper-button-next {
  display: block !important;
  position: absolute;
  left: 0;
  right: auto;
  top: 70px;
  bottom: auto;
  z-index: 13;
  margin: 0;
  padding: 0;
  border: none;
  width: 60px;
  height: calc(100% - 100px);
  background-color: transparent !important;
  background-image: url('@/assets/img/board/swiper-button.png') !important;
  background-repeat: no-repeat;
  background-position: center;
  background-size: 100% 100%;
  cursor: pointer;
  text-align: center;
  transform-origin: left top;
  &::after {
    display: none;
  }
  &.swiper-button-disabled {
    cursor: no-drop !important;
    pointer-events: auto !important;
  }
}
.swiper-button-next {
  left: auto;
  right: 0;
  bottom: auto;
  background-image: url('@/assets/img/board/swiper-button2.png') !important;
  transform-origin: right top;
}
:deep(.el-scrollbar__bar) {
  border-radius: 6px;
  &.is-vertical {
    z-index: 12;
    width: 8px;
    opacity: 1;
    //background: rgb(255, 255, 255, 0.1);
  }
  .el-scrollbar__thumb {
    background: rgba(255, 255, 255, 1);
    &:hover {
      background: rgba(255, 255, 255, 1);
    }
  }
}
:deep(.swiper-scrollbar) {
  .el-scrollbar__bar {
    &.is-vertical {
      z-index: 15;
      width: 12px;
    }
  }
  .radius-con {
    .el-scrollbar__bar {
      &.is-vertical {
        width: 8px;
      }
    }
  }
}
:deep(.table-box) {
  border: 1px solid #112890 !important;
}
:deep(.data-item) {
  display: flex;
  margin-left: -4px;
  margin-right: -4px;
  margin-bottom: 5px;
  .data-item-in {
    display: flex;
    flex-direction: row;
    justify-content: center;
    align-items: center;
    margin-left: 4px;
    margin-right: 4px;
    width: 100%;
    height: 45px;
    background-repeat: no-repeat;
    background-position: center center;
    background-size: 100% 100%;
    &.item-red {
      background-image: url('@/assets/img/board/m1-left-1.png');
    }
    &.item-blue {
      height: 50px;
      background-image: url('@/assets/img/board/m1-left-3.png');
    }
    &.item-blue2 {
      background-image: url('@/assets/img/board/m1-left-4.png');
    }
    &.item-org {
      background-image: url('@/assets/img/board/m1-left-2.png');
    }
  }
  .title {
    margin: 0 10px;
    font-size: 14px;
  }
  .info {
    font-size: 12px;
    span {
      vertical-align: -2px;
      font-size: 20px;
    }
  }
  .item-blue {
    display: block;
    line-height: 20px;
    text-align: center;
    .title {
      display: block;
      padding-top: 6px;
    }
    .info {
      span {
        font-size: 18px;
      }
    }
  }
  .item-blue2 {
    .info {
      span {
        color: #ff8f26;
      }
    }
  }
}
</style>
<style scoped>
.slide-box {
  overflow: hidden;
  position: relative;
  left: 0;
  width: 100%;
  height: 100%;
}
.slide-item {
  position: relative;
  width: 100%;
  height: 100%;
}
/* 滑入——从左侧 */
@keyframes slide-in-left {
  0% {
    left: -100%;
  }
  100% {
    left: 0;
  }
}
/* 滑入——从右侧 */
@keyframes slide-in-right {
  0% {
    left: 100%;
  }
  100% {
    left: 0;
  }
}
/* 滑出——从左侧 */
@keyframes slide-out-left {
  0% {
    left: 0;
  }
  100% {
    left: -100%;
  }
}
/* 滑出——从右侧 */
@keyframes slide-out-right {
  0% {
    left: 0;
  }
  100% {
    left: 100%;
  }
}
/* 滑动(滑入)——从左侧滑入,从右侧滑出 */
.leftToRight-enter-active {
  animation: slide-in-left 1s;
}
/* 滑动(滑出)——从左侧滑入,从右侧滑出 */
.leftToRight-leave-active {
  animation: slide-out-right 1s;
}
/* 滑动(滑入)——从右侧滑入,从左侧滑出 */
.rightToLeft-enter-active {
  animation: slide-in-right 1s;
}
/* 滑动(滑出)——从右侧滑入,从左侧滑出 */
.rightToLeft-leave-active {
  animation: slide-out-left 1s;
}
</style>
