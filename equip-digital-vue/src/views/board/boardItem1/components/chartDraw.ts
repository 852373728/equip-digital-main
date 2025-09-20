import * as echarts from 'echarts'
import elementResizeDetectorMaker from 'element-resize-detector'

const colorList = [
  'rgba(90, 216, 166, 1)',
  'rgba(237, 85, 65, 1)',
  'rgba(246, 189, 22, 1)',
  'rgba(109, 200, 236, 1)',
  'rgba(148, 95, 185, 1)',
  'rgba(137, 205, 34, 1)',
  'rgba(91, 143, 249, 1)',
  'rgba(254, 137, 83, 1)',
  'rgba(218, 55, 168, 1)',
  'rgba(46, 100, 255,1)',
]

const colorHoverList = [
  'rgba(90, 216, 166, 0.5)',
  'rgba(237, 85, 65, 0.5)',
  'rgba(246, 189, 22, 0.5)',
  'rgba(109, 200, 236,0.5)',
  'rgba(148, 95, 185, 0.5)',
  'rgba(137, 205, 34, 0.5)',
  'rgba(91, 143, 249,0.5)',
  'rgba(254, 137, 83, 0.5)',
  'rgba(218, 55, 168, 0.5)',
  'rgba(46, 100, 255,0.5)',
]
function getDataZoom(vo) {
  let options: any = {
    bottom: 0,
    height: 10,
    xAxisIndex: vo.dataIndex || 0,
  }
  if (vo.flag === 'y') {
    options = {
      right: 0,
      width: 10,
      yAxisIndex: vo.dataIndex || 0,
    }
  }
  return [
    {
      show: false,
      ...options,
      ...vo.parames,

      backgroundColor: 'rgba(0,0,0,.5)',

      // 是否显示detail，即拖拽时候显示详细数值信息。
      borderColor: 'transparent',

      // 从头开始。
      endValue: vo.num - 1,

      fillerColor: '#a0cfff',

      filterMode: 'empty',

      handleSize: 0,

      // 当前数据窗口外的数据，被 设置为空。即 不会 影响其他轴的数据范围。
      showDetail: false,

      startValue: 0,

      type: 'slider',

      z: 11,
      // 这个 dataZoom 组件是 slider 型 dataZoom 组件
      // 一次性展示num个。
      zoomLock: true,
    },
  ]
}

function resize(chartIdDom, myChart) {
  const erd = elementResizeDetectorMaker()
  if (chartIdDom) {
    erd.listenTo(chartIdDom, () => {
      nextTick(() => {
        myChart.resize()
      })
    })
  }
}

// 去重
// function unique(arr) {
//   const res = new Map();
//   return arr.filter((a) => !res.has(a) && res.set(a, 1));
// }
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
/**
 * 营销区销售分析
 *
 * @param itemData
 * @param id
 * @param timeTicket
 */
const timeTicketM1Right = ref(null)
const yAxisIndex2 = ref(0)
const optionM1Right = ref(null)
export function drawM1Right(itemData, id) {
  timeTicketM1Right.value = null
  yAxisIndex2.value = 0
  optionM1Right.value = null
  clearInterval(timeTicketM1Right.value)
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.dispose()
  } else {
    myChart = echarts.init(chartIdDom)
  }

  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  // 数据
  const xData = _.map(itemData, (item) => item.areaName)
  const leftData = _.map(itemData, (item) => item.planAmt)
  const rightData = _.map(itemData, (item) => item.realAmt)
  const timeLineData = [1]
  const legend = ['计划销售额', '实际销售额']
  const textColor = '#fff'
  const lineColor = 'rgba(255,255,255,0.2)'
  const colors = [
    {
      borderColor: colorList[2],
      end: colorHoverList[2],
      start: colorList[2],
    },
    {
      borderColor: colorList[0],
      end: colorHoverList[0],
      start: colorList[0],
    },
  ]
  const dataZoomEndValue = 5
  optionM1Right.value = {
    baseOption: {
      backgroundColor: 'transparent',
      grid: [
        {
          bottom: '8%',
          containLabel: true,
          left: '15%',
          show: false,
          top: '10%',
          width: '20%',
        },
        {
          bottom: '8%',
          left: '51%',
          show: false,
          top: '10%',
          width: '0%',
        },
        {
          bottom: '8%',
          containLabel: true,
          right: '15%',
          show: false,
          top: '10%',
          width: '20%',
        },
      ],
      legend: {
        data: legend,

        // itemGap: 150,
        icon: 'horizontal',
        itemHeight: 5,
        itemWidth: 10,
        right: '10',
        textStyle: {
          color: '#ffffff',
          fontSize: 12,
        },
        top: '0',
      },
      series: [],
      timeline: {
        data: [],
        show: false,
        top: 0,
      },
      xAxis: [
        {
          axisLabel: {
            color: textColor,
            show: false,
          },
          axisLine: {
            show: false,
          },
          axisTick: {
            show: false,
          },
          inverse: true,
          position: 'top',
          splitLine: {
            lineStyle: {
              color: lineColor,
            },
            show: false,
          },
          type: 'value',
        },
        {
          gridIndex: 1,
          show: false,
        },
        {
          axisLabel: {
            color: textColor,
            show: false,
          },
          axisLine: {
            show: false,
          },
          axisTick: {
            show: false,
          },
          gridIndex: 2,
          position: 'top',
          splitLine: {
            lineStyle: {
              color: lineColor,
            },
            show: false,
          },
        },
      ],
      yAxis: [
        {
          axisLabel: {
            show: false,
          },
          axisLine: {
            lineStyle: {
              color: lineColor,
            },
            show: true,
          },
          axisTick: {
            show: true,
          },
          data: xData,
          inverse: true,
          position: 'right',
          type: 'category',
        },
        {
          axisLabel: {
            align: 'center',
            color: '#ffffff',
            ellipsis: '...',
            fontSize: 13,
            formatter: function (value) {
              return value.length > 5 ? value.substring(0, 5) + '...' : value
            },
            padding: [0, 10, 0, 10],
            show: true,
            width: '100%',
          },
          axisLine: {
            show: false,
          },
          axisTick: {
            show: false,
          },
          data: xData,
          gridIndex: 1,
          inverse: true,
          position: 'left',
          type: 'category',
        },
        {
          axisLabel: {
            show: false,
          },
          axisLine: {
            lineStyle: {
              color: lineColor,
            },
            show: true,
          },
          axisTick: {
            show: true,
          },
          data: xData,
          gridIndex: 2,
          inverse: true,
          position: 'left',
          type: 'category',
        },
      ],
    },
    dataZoom: getDataZoom({
      data: leftData.length,
      dataIndex: [0, 1, 2],
      flag: 'y',
      num: dataZoomEndValue,
    }),
    options: [],
  }
  optionM1Right.value.baseOption.timeline.data.push(timeLineData[0])
  optionM1Right.value.options.push({
    dataZoom: getDataZoom({
      data: leftData.length,
      dataIndex: [0, 1, 2],
      flag: 'y',
      num: dataZoomEndValue,
    }),
    series: [
      {
        animationEasing: 'elasticOut',
        barWidth: 18,
        data: leftData,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
            {
              color: colors[0].start,
              offset: 0,
            },
            {
              color: colors[0].end,
              offset: 1,
            },
          ]),
        },
        label: {
          color: colors[0].start,
          fontSize: 12,
          position: 'left',
          show: true,
        },
        name: legend[0],
        stack: '1',
        type: 'bar',
      },
      {
        animationEasing: 'elasticOut',
        barWidth: 18,
        data: rightData,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
            {
              color: colors[1].start,
              offset: 0,
            },
            {
              color: colors[1].end,
              offset: 1,
            },
          ]),
        },
        label: {
          color: colors[1].start,
          fontSize: 12,
          position: 'right',
          show: true,
        },
        name: legend[1],
        stack: '2',
        type: 'bar',
        xAxisIndex: 2,
        yAxisIndex: 2,
      },
    ],
    tooltip: {
      axisPointer: {
        // 默认为直线，可选为：'line' | 'shadow'
        type: 'shadow',
      },
      textStyle: {
        fontSize: 12,
      },
      trigger: 'item',
    },
  })
  // 开启定时器自动滚动
  // 动画
  // barHover(timeTicket, myChart, option, {
  //   dataZoomEndValue: dataZoomEndValue,
  //   time: 2000,
  //   xData,
  //   yAxisIndex2:0,
  // })
  if (xData.length > dataZoomEndValue) {
    timeTicketM1Right.value && clearInterval(timeTicketM1Right.value)

    const autoScroll = () => {
      const option = optionM1Right.value
      // 每次向后滚动一个，最后一个从头开始
      if (option.dataZoom[0].endValue === xData.length - 1) {
        // 1
        option.dataZoom[0].startValue = 0
        option.dataZoom[0].endValue = dataZoomEndValue
        // 2
        option.options[0].dataZoom[0].startValue = 0
        option.options[0].dataZoom[0].endValue = dataZoomEndValue
        yAxisIndex2.value = 0
      } else {
        // 1
        option.dataZoom[0].startValue = option.dataZoom[0].startValue + 1
        option.dataZoom[0].endValue = option.dataZoom[0].endValue + 1
        // 2
        option.options[0].dataZoom[0].startValue = option.options[0].dataZoom[0].startValue + 1
        option.options[0].dataZoom[0].endValue = option.options[0].dataZoom[0].endValue + 1
        yAxisIndex2.value += 1
      }
      myChart?.setOption(option)
      myChart?.hideLoading()
    }
    myChart.on('mouseover', () => {
      clearInterval(timeTicketM1Right.value)
    })

    myChart.on('mouseout', () => {
      timeTicketM1Right.value = setInterval(autoScroll, 2000)
    })
    // 初始化时开始滚动
    timeTicketM1Right.value = setInterval(autoScroll, 2000)
  } else {
    myChart.setOption(optionM1Right.value)
    myChart.hideLoading()
  }

  resize(chartIdDom, myChart)
}
/**
 * 重点经销商TOP10
 *
 * @param tableData
 * @param id
 */
export function drawM2Left(tableData, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.dispose()
  } else {
    myChart = echarts.init(chartIdDom)
  }

  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  const myColor = _.cloneDeep(colorList).reverse()
  const option: any = {
    backgroundColor: 'transparent',
    grid: {
      bottom: 0,
      containLabel: true,
      left: '5%',
      right: '10%',
      top: 0,
    },
    series: [
      {
        barWidth: 14,
        data: _.map(tableData, 'amt'),
        itemStyle: {
          color: function (params) {
            const num = myColor.length
            return myColor[params.dataIndex % num]
          },
        },
        label: {
          color: '#ffffff',
          fontSize: '13',
          position: 'right',
          show: true,
        },
        name: '重点经销商',
        type: 'bar',
        yAxisIndex: 0,
        z: 2,
      },
      {
        data: _.map(tableData, () => 0),
        emphasis: {
          scale: false,
        },
        itemStyle: {
          color: function (params) {
            const num = myColor.length
            return myColor[params.dataIndex % num]
          },
          opacity: 1,
        },
        name: '外圆',
        symbolSize: 22,
        tooltip: {
          show: false,
        },
        type: 'scatter',
        yAxisIndex: 2,
        z: 2,
      },
    ],
    tooltip: {
      formatter: function (params) {
        return params.name + ': ' + params.value + '万元'
      },
      show: true,
      trigger: 'item',
    },
    xAxis: [
      {
        show: false,
      },
    ],
    yAxis: [
      {
        axisLabel: {
          color: '#ffffff',
          fontSize: '13',
        },
        axisLine: 'none',
        axisTick: 'none',
        data: _.map(tableData, 'customerName'),
        inverse: true,
        offset: '10',
      },
      {
        axisLabel: {
          color: '#ffffff',
          fontSize: '0',
        },
        axisLine: 'none',
        axisTick: 'none',
        /* data: [10, 9, 8, 7, 6, 5, 4, 3, 2, 1],*/
        data: _.map(tableData, (item, idx: number) => tableData.length - idx),

        inverse: true,
      },
      {
        axisLine: {
          lineStyle: {
            color: 'rgba(0,0,0,0)',
          },
        },
        axisNameGap: '10',
        data: [],
        inverse: true,
        name: '',
      },
    ],
  }
  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

/**
 * 销售价格结构分析
 *
 * @param tableData
 * @param id
 */
export function drawM2Center(priceStruct, id, priceStructTypeList) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.dispose()
  } else {
    myChart = echarts.init(chartIdDom)
  }
  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })

  const colorList = [
    '#2E64FF',
    '#F0D418',
    '#FF9B42',
    'rgba(90, 216, 166, 1)',
    'rgba(237, 85, 65, 1)',
    'rgba(109, 200, 236, 1)',
    'rgba(148, 95, 185, 1)',
    'rgba(137, 205, 34, 1)',
    'rgba(218, 55, 168, 1)',
  ]
  const areaData = _.map(priceStructTypeList, (item) => {
    return {
      max: 0,
      name: item.title,
      value: priceStruct[item.prop] || 0,
    }
  })
  const data = []
  const zeroList = []
  areaData.forEach((item) => {
    data.push(item.value)
    zeroList.push(0)
  })
  const maxNum = Math.max(...data)
  const allMax = ceilNumber(maxNum)
  const dataObj = {}
  const areaStyleItemData = []
  areaData.forEach((item, index) => {
    item.max = allMax

    dataObj['data' + (index + 1)] = [...Array(areaData.length).keys()].map((x) => 0)

    dataObj['data' + (index + 1)][index] = data[index]

    areaStyleItemData.push({
      itemStyle: {
        color: colorList[index],
      },
      lineStyle: {
        color: 'transparent',
      },
      value: dataObj['data' + (index + 1)],
    })
  })
  const option = {
    angleAxis: {
      axisLabel: {
        show: false,
      },
      max: 360,
      min: 0,
      splitLine: {
        show: false,
      },
      zlevel: 0,
    },
    backgroundColor: 'transparent',
    color: colorList,

    legend: {
      bottom: '85%',
      icon: 'horizontal',
      itemHeight: 5,
      itemWidth: 10,
      left: '0',
      orient: 'horizontal',
      textStyle: {
        color: '#ffffff',
        fontSize: 12,
      },
    },
    polar: {
      center: ['50%', '58%'],
      radius: '50%',
    },
    radar: {
      axisLine: {
        lineStyle: {
          color: 'rgba(32,126,255, .5)',
        },
        show: true,
      },
      axisName: {
        color: 'red',
        show: false,
      },
      axisNameGap: '0',
      center: ['50%', '58%'],
      indicator: areaData,
      radius: '50%',
      scale: true,
      shape: 'circle',
      splitArea: {
        areaStyle: {
          color: 'rgba(32,126,255, 0.1)',
        },
      },
      splitLine: {
        lineStyle: {
          color: 'rgba(32,126,255, .5)',
        },
      },
      startAngle: 90,
      zlevel: 11,
    },
    radiusAxis: {
      axisLabel: {
        show: false,
      },
      max: allMax,
      min: 0,
      splitLine: {
        show: false,
      },
      zlevel: 0,
    },
    series: [
      {
        areaStyle: {
          color: {
            colorStops: [
              {
                color: 'rgba(32,126,255, 0.5)',
                offset: 0,
              },
              {
                color: 'rgba(32,126,255, 0.1)',
                offset: 1,
              },
            ],
            global: false,
            r: 0.5,
            type: 'radial',
            x: 0.5,
            y: 0.5,
          },
        },
        data: [
          {
            value: data,
          },
          ...areaStyleItemData,
          {
            itemStyle: {
              color: 'rgba(40, 97, 132)',
            },
            symbolSize: 13,
            value: zeroList,
          },
        ],
        itemStyle: {
          label: {
            color: '#ffffff',
            distance: 0,
            fontSize: 12,
            formatter: function (params) {
              if (params.value !== 0) {
                return params.value + '%'
              }
              return ''
            },
            show: true,
          },
        },
        symbol: 'circle',
        symbolSize: 12,
        tooltip: {
          trigger: 'none',
        },
        type: 'radar',
        z: 4,
        zlevel: 20,
      },
      {
        avoidLabelOverlap: true,
        center: ['50%', '58%'],

        clockwise: false,

        // 逆时针
        data: areaData.map((item) => {
          return {
            name: item.name,
            value: item.value,
          }
        }),
        label: {
          color: '#fff',
          fontSize: '12',
          formatter: '{c}%',
          position: 'top',
        },
        radius: ['55%', '65%'],
        startAngle: 90,
        type: 'pie',
        zlevel: -1,
      },
    ],
    tooltip: {
      formatter: function (params) {
        return params.name + ': ' + params.value + '%'
      },
      trigger: 'item',
    },
  }
  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

/**
 * 销售代表奖励TOP10
 *
 * @param tableData
 * @param id
 */
export function drawM2Right(tableData, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.dispose()
  } else {
    myChart = echarts.init(chartIdDom)
  }
  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  const newTableData = _.orderBy(tableData, ['value'], ['desc'])
  const xData = _.map(newTableData, (item) => item.name)
  const seriesItemData1 = []
  const seriesItemData2 = []
  const seriesItemData3 = []
  const seriesItemData4 = []
  const seriesItemData = []
  const colorList1 = colorList
  const colorList2 = colorHoverList
  _.map(newTableData, (item, index) => {
    // 柱子对应数值颜色
    seriesItemData.push({
      itemStyle: {
        color: {
          colorStops: [
            {
              color: colorList1[index],
              offset: 0,
            },
            {
              color: colorList2[index],
              offset: 1,
            },
          ],
          global: false,
          type: 'linear',
          x: 0,
          x2: 0,
          y: 0,
          y2: 1,
        },
      },
      label: {
        color: '#fff',
        distance: 10,
        fontSize: 12,
        position: 'top',
        show: true,
      },
      name: item.name,
      value: item.value,
    })
    // 圆柱顶部颜色
    seriesItemData1.push({
      itemStyle: {
        color: colorList1[index],
      },
      name: item.name,
      symbolPosition: 'end',
      value: item.value,
    })
    // 圆柱底部颜色
    seriesItemData2.push({
      itemStyle: {
        color: colorList2[index],
      },
      name: item.name,
      value: item.value,
    })
    // 底部内圆圈颜色
    seriesItemData3.push({
      itemStyle: {
        borderColor: colorList2[index],
        // 底部内圆圈颜色
        borderWidth: '5',
        color: 'transparent',
      },
      name: item.name,
      value: item.value,
    })
    // /底部外圆圈颜色
    seriesItemData4.push({
      itemStyle: {
        borderColor: colorList2[index],
        borderType: 'dashed',
        borderWidth: '8',
        color: 'transparent',
      },
      name: item.name,
      value: item.value,
    })
  })
  const option = {
    backgroundColor: 'transparent',
    grid: {
      bottom: 60,
      left: 5,
      right: 5,
      top: 40,
    },
    series: [
      // 圆柱顶部颜色
      {
        data: seriesItemData1,
        name: '',
        symbolOffset: [0, -5],
        symbolSize: [20, 10],
        type: 'pictorialBar',
        z: 12,
      },
      // 圆柱底部颜色
      {
        data: seriesItemData2,
        name: '',
        symbolOffset: [0, 5],
        symbolSize: [20, 10],
        type: 'pictorialBar',
        z: 12,
      },
      // 底部内圆圈颜色
      {
        data: seriesItemData3,
        name: '',
        symbolOffset: [0, 10],
        symbolSize: [25, 15],
        type: 'pictorialBar',
        z: 11,
      },
      // /底部外圆圈颜色
      {
        data: seriesItemData4,
        name: '',
        symbolOffset: [0, 15],
        symbolSize: [50, 20],
        type: 'pictorialBar',
        z: 10,
      },
      // 柱子对应数值颜色
      {
        barGap: '-100%',
        barWidth: 20,
        data: seriesItemData,
        silent: true,
        type: 'bar',
      },
    ],

    tooltip: {
      formatter: function (params) {
        return params[0].name + ': ' + params[0].value + '万元'
      },
      show: true,

      textStyle: {
        align: 'left',
        fontSize: 12,
      },
      // trigger：axis , item
      trigger: 'axis',
    },
    xAxis: {
      axisLabel: {
        color: '#fff',
        fontSize: 12,
        interval: 0,
        margin: 20,
      },
      axisLine: {
        show: false,
      },
      axisTick: {
        show: false,
      },
      data: xData,
    },
    yAxis: {
      axisLabel: {
        show: false,
      },
      axisLine: {
        show: false,
      },
      axisTick: {
        show: false,
      },
      splitLine: {
        show: false,
      },
    },
  }
  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}
// 向上取整十，整百，整千，整万的方法
function ceilNumber(number) {
  let bite = 0
  if (number < 10) {
    return 10
  }
  while (number >= 10) {
    number /= 10
    bite += 1
  }
  return Math.ceil(number) * Math.pow(10, bite)
}

/**
 * 仓库使用率
 *
 * @param num
 * @param id
 */
export function drawM3Left(num, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.clear()
  } else {
    myChart = echarts.init(chartIdDom)
  }

  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  const data = $utils.isNotEmpty(num) ? delLastZero(num.toFixed(2)) : 0
  const option: any = {
    // 极坐标系：角度轴
    angleAxis: {
      max: (100 * 360) / 180,
      show: false,
      startAngle: 180,
      type: 'value',
    },

    backgroundColor: 'transparent',
    // 极坐标系
    polar: {
      center: ['50%', '43%'],
      radius: ['50%', '65%'],
    },

    // 极坐标系：径向轴
    radiusAxis: {
      axisLabel: {
        show: false,
      },
      axisLine: {
        show: false,
      },
      axisTick: {
        show: false,
      },
      show: true,
      type: 'category',
    },

    series: [
      // 第二层：进度条背景
      {
        barGap: '-100%',
        barWidth: 8,
        coordinateSystem: 'polar',
        cursor: 'auto',
        data: [
          {
            value: 100,
          },
        ],
        emphasis: {
          itemStyle: {
            color: '#e6a23c',
          },
        },
        itemStyle: {
          color: '#e6a23c',
        },
        roundCap: true,
        type: 'bar',
        z: 1,
      },

      // 第三层；仪表盘：只显示刻度
      {
        axisLabel: {
          color: '#fff',
          distance: 10,

          formatter: function (value) {
            return value % 100 === 0 ? value : ''
          },
          // 距离刻度的距离
          lineHeight: -50,
          show: false,
        },
        axisLine: {
          lineStyle: {
            color: [
              [0, '#5fa7ca'],
              [1, '#5fa7ca'],
            ],
            opacity: 0,
            width: 2,
          },
        },
        axisTick: {
          length: 8,
          lineStyle: {
            color: 'auto',
          },
        },
        center: ['50%', '43%'],
        data: [
          {
            name: '',
            value: 100,
          },
        ],
        detail: {
          show: false,
        },
        endAngle: '0',
        max: 100,
        min: 0,
        pointer: {
          show: false,
        },
        radius: '100%',
        splitLine: {
          show: false,
        },
        splitNumber: 10,
        startAngle: '180',
        title: {
          show: false,
        },
        type: 'gauge',
      },
    ],
    title: [
      {
        text: data,
        textStyle: {
          color: '#fff',
          fontSize: '14',
        },
        top: '28%',
        x: 'center',
      },
    ],
  }
  option.title[0].text = `${data}%`
  option.series[0].data[0].value = data
  myChart.setOption(option, true)
  myChart.hideLoading()
}

/**
 * 实时发货动态
 *
 * @param sendDynamicData
 * @param id
 * @param timeTicket
 */
export function drawM3Center(sendDynamicData: Board.SendDynamicMap, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart)) {
    myChart.dispose()
  } else {
    myChart = echarts.init(chartIdDom)
  }
  myChart.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  // 数据
  // const uploadedDataURL = 'src/assets/img/analysis/amountRisk/tick.png'
  const colorList = ['rgba(250, 155, 65,1)', 'rgba(80, 187, 144,1)', 'rgba(255, 84, 84,1)']
  const chartDataList = []
  const statusList = [
    {
      key: 'waitNum',
      label: '待装车',
    },
    {
      key: 'completeNum',
      label: '已完成',
    },
  ]
  statusList.forEach((item, index) => {
    chartDataList.push({
      color: colorList[index],
      name: item.label,
      percent: numberUtils.div(sendDynamicData[item.key], sendDynamicData.totalNum, 2),
      value: sendDynamicData[item.key],
    })
  })
  const totalNum = sendDynamicData.totalNum
  const pointData = [
    {
      itemStyle: {
        borderColor: '#fff',
        borderWidth: 4,
      },
      name: '',
      symbolSize: 70,
      value: '',
      x: '55%',
      y: '20%',
    },
    {
      itemStyle: {
        borderColor: '#fff',
        borderWidth: 4,
      },
      name: '',
      symbolSize: 70,
      value: '',
      x: '78%',
      y: '35%',
    },
  ]
  pointData.forEach((item, index) => {
    item.name = chartDataList[index].name
    item.value = chartDataList[index].value
    item.itemStyle.borderColor = chartDataList[index].color
  })
  const symbolSizeList = [70, 64]
  pointData.sort(function (a, b) {
    return Number(b.value) - Number(a.value)
  })
  pointData.forEach((item, index) => {
    item.symbolSize = symbolSizeList[index]
  })
  const option = {
    backgroundColor: 'transparent',
    series: [
      /* 饼图 */
      {
        axisLabel: {
          show: false,
        },
        axisTick: {
          show: false,
        },
        center: ['35%', '50%'],
        data: chartDataList,
        endAngle: 360,
        itemStyle: {
          color: function (params) {
            return params.data.color
          },
        },
        label: {
          align: 'center',
          backgroundColor: '#fff',
          borderColor: 'auto',
          borderRadius: 80,
          borderWidth: 5,
          formatter: '{title|{b}}\n{per|{d}}{font|个}',
          height: 60,
          padding: [20, 0],
          position: 'outside',
          rich: {
            font: { align: 'left', fontSize: 14, fontWeight: 'bold' },
            per: {
              align: 'center',
              fontSize: 24,
              fontWeight: 'bold',
            },
            title: {
              align: 'center',
              color: '#555588',
              fontSize: 14,
              fontWeight: 600,
              lineHeight: 30,
            },
          },
          show: false,
          verticalAlign: 'middle',
          width: 100,
        },
        labelLine: {
          length: 30,
          length2: 40,
          show: false,
        },
        markPoint: {
          animation: false,
          data: pointData,
          itemStyle: {
            color: '#fff',
          },
          label: {
            align: 'center',
            borderRadius: 80,
            formatter: function (value) {
              return `{title|${value.data.name}}\n{per|${value.data.value}}{font|个}`
            },
            position: 'inside',
            rich: {
              font: { align: 'left', fontSize: 12 },
              per: {
                align: 'center',
                fontSize: 16,
                fontWeight: 'bold',
              },
              title: {
                align: 'center',
                color: '#555588',
                fontSize: 12,
                fontWeight: 500,
                lineHeight: 20,
              },
            },
            show: true,
            verticalAlign: 'middle',
          },
          symbol: 'circle',
          tooltip: {
            show: false,
            trigger: 'item',
          },
        },
        name: '饼图',
        pointer: {
          show: false,
        },
        radius: ['55%', '65%'],
        splitLine: {
          show: false,
        },
        splitNumber: 6,
        startAngle: 0,
        tooltip: {
          formatter: function (params) {
            return `${params.marker + params.name}：${params.value}个 (${params.percent}%)`
          },
          show: true,
          trigger: 'item',
        },
        type: 'pie',
        z: 3,
      },

      /* 内部*/
      {
        animationType: 'scale',
        center: ['35%', '50%'],
        data: [
          {
            itemStyle: {
              color: '#706dfc',
            },
            label: {
              color: '#ffffff',
              formatter: function (params) {
                return `{title|订单总数}\n{a|${params.value}}{font|个}`
              },
              position: 'center',
              rich: {
                a: {
                  align: 'center',
                  fontSize: 20,
                  fontWeight: 600,
                },
                font: {
                  fontSize: 14,
                  verticalAlign: 'center',
                },
                icon: {
                  align: 'center',
                  backgroundColor: '#206ED4',
                  height: 50,
                  // backgroundColor: {
                  //   image: uploadedDataURL
                  // }
                  // background: linear-gradient( 180deg, #206ED4 0%, #0E2A88 100%);
                },
                title: { fontSize: 14, fontWeight: 600, lineHeight: 30, padding: [-10, 0, 0, 0] },
              },
              show: true,
            },
            labelLine: {
              show: false,
            },
            value: totalNum,
          },
        ],
        emphasis: {
          scale: false,
        },
        radius: ['0', '50%'],
        tooltip: {
          show: false,
          trigger: 'item',
        },
        type: 'pie',
        z: 3,
      },
    ],
    tooltip: {
      trigger: 'item',
    },
  }

  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

function clearDrawTimer() {
  clearInterval(timeTicketM1Right.value)
}

export default {
  clearDrawTimer,
  drawM1Right,
  drawM2Center,
  drawM2Left,
  drawM2Right,
  drawM3Center,
  drawM3Left,
}
