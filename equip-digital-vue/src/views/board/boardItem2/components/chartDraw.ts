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

/**
 * 采购订单分析
 *
 * @param itemData
 * @param id
 */
export function drawM1Left(itemData, id) {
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
  const data1 = _(itemData)
    .omit(['准交率', '偏差率'])
    .map((value, name) => ({
      name,
      value,
    }))
    .value()
  const arrName = _.map(data1, (item) => item.name)
  const arrValue = _.map(data1, (item) => item.value)
  const sumValue = $utils.numberUtils.sum(arrValue, 2)
  const optionData = getData(data1)

  function getData(data1) {
    const res = {
      series: [],
      yAxis: [],
    }
    for (let i = 0; i < data1.length; i++) {
      res.series.push({
        center: ['35%', '50%'],
        clockWise: false,
        data: [
          {
            name: data1[i].name,
            value: data1[i].value * 0.75,
          },
          {
            emphasis: {
              scale: false,
            },
            itemStyle: {
              borderWidth: 0,
              color: 'rgba(0,0,0,0)',
            },
            name: '',
            value: sumValue - data1[i].value * 0.75,
          },
        ],
        // 顺时加载
        emphasis: {
          scale: false,
        },
        itemStyle: {
          borderWidth: 5,
          label: {
            show: false,
          },
          labelLine: {
            show: false,
          },
          // opacity:'0.95'
        },

        label: {
          show: false,
        },

        // 鼠标移入变大
        legendHoverLink: true,
        name: '',

        radius: [92 - i * 25 + '%', 80 - i * 25 + '%'],
        type: 'pie',
      })
      res.series.push({
        avoidLabelOverlap: true,

        center: ['35%', '50%'],
        clockWise: false,
        data: [
          {
            emphasis: {
              scale: false,
            },
            itemStyle: {
              borderWidth: 0,
              color: 'rgb(3, 31, 62,.2)',
            },
            tooltip: {
              show: false,
            },
            value: 7.5,
          },
          {
            emphasis: {
              scale: false,
            },
            itemStyle: {
              borderWidth: 0,
              color: 'rgba(0,0,0,0)',
            },
            name: '',
            tooltip: {
              show: false,
            },
            value: 2.5,
          },
        ],

        // 顺时加载
        emphasis: {
          scale: false,
        },

        itemStyle: {
          borderWidth: 5,
          label: {
            show: false,
          },
          labelLine: {
            show: false,
          },
        },
        label: {
          show: false,
        },
        name: '',

        // 鼠标移入变大
        radius: [92 - i * 25 + '%', 80 - i * 25 + '%'],

        silent: true,

        type: 'pie',

        z: 1,
      })
      res.yAxis.push(((data1[i].value / sumValue) * 100).toFixed(2) + '%')
    }
    return res
  }

  const option = {
    backgroundColor: 'transparent',
    color: colorList,
    legend: {
      bottom: '50%',
      data: arrName,
      formatter: function (name) {
        return '{title|' + name + '} {value|' + itemData[name] + '}  {title|单}'
      },
      icon: 'circle',
      itemGap: 8,
      itemHeight: 10,
      itemWidth: 10,
      left: '35%',
      padding: [0, 10],
      show: true,
      textStyle: {
        rich: {
          title: {
            color: '#fff',
            fontSize: 12,
            lineHeight: 13,
          },
          value: {
            color: '#fff',
            fontSize: 12,
            lineHeight: 13,
          },
        },
      },
      top: '5%',

      width: 40,
    },
    series: optionData.series,
    tooltip: {
      formatter: (params) => {
        if (params.name !== '') {
          return params.name + ' : ' + params.value / 0.75 + '单\n' + '(' + (params.percent / 0.75).toFixed(2) + '%)'
        }
      },
    },
    xAxis: [
      {
        show: false,
      },
    ],
  }

  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

/**
 * 月采购支付分析
 *
 * @param itemData
 * @param id
 */
export function drawM1Center(itemData, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart) && myChart !== undefined) {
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
  const chartData = [
    {
      name: '已支付总额',
      value: _.map(itemData, (item) => item[0].value),
    },
    {
      name: '待支付总额',
      value: _.map(itemData, (item) => item[1].value),
    },
  ]
  const lineData = _.map(itemData, (item) => item[2].value)
  const xData = _.keys(itemData)
  const textColor = '#fff'
  const lineColor = 'rgba(255,255,255,0.2)'
  const symbol =
    'path://M12.000,-0.000 C12.000,-0.000 16.074,60.121 22.731,60.121 C26.173,60.121 -3.234,60.121 0.511,60.121 C7.072,60.121 12.000,-0.000 12.000,-0.000 Z'
  const seriesData = []
  _.map(chartData, (item, index) => {
    seriesData.push({
      barWidth: '50%',
      data: item.value,
      itemStyle: {
        color: {
          colorStops: [
            {
              color: colorList[index],
              offset: 0,
            },
            {
              color: colorHoverList[index],
              offset: 1,
            },
          ],
          globalCoord: false,
          type: 'linear',
          x: 0,
          x2: 0,
          y: 0,
          y2: 1,
        },
      },
      label: {
        show: false,
      },
      name: item.name,
      symbol: symbol,
      type: 'pictorialBar',
    })
  })
  const option = {
    backgroundColor: 'transparent',
    color: colorList,
    grid: {
      bottom: '5%',
      containLabel: true,
      left: '5%',
      right: '5%',
      top: '15%',
    },
    legend: {
      // 设置高度、
      itemGap: 12,
      // 设置宽度
      itemHeight: 8,
      itemWidth: 8,
      textStyle: {
        color: '#fff',
        fontSize: 12,
      },
      top: '10',
      x: 'center',
    },
    series: [
      ...seriesData,
      {
        data: lineData,
        itemStyle: {
          color: colorList[2],
        },
        lineStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            {
              color: colorHoverList[2],
              offset: 0,
            },
            {
              color: colorList[2],
              offset: 0.5,
            },
            {
              color: colorHoverList[2],
              offset: 1,
            },
          ]),
          shadowBlur: 10,
          shadowColor: colorList[2],
        },
        name: '货款支付占比',
        smooth: true,
        symbol: 'none',
        type: 'line',
        yAxisIndex: 1,
      },
      {
        data: [],
        emphasis: {
          scale: true,
        },
        itemStyle: {
          color: textColor,
          shadowBlur: 10,
          shadowColor: '#333',
        },
        name: '货款支付占比',
        rippleEffect: {
          brushType: 'stroke',
          period: 5,
          scale: 3,
        },
        showEffectOn: 'render',
        type: 'effectScatter',
        yAxisIndex: 1,
      },
    ],
    tooltip: {
      // backgroundColor: 'rgba(0, 49, 85, 1)',
      // borderColor: 'rgba(0, 151, 251, 1)',
      borderRadius: 0,
      borderWidth: 1,
      formatter(params) {
        let str = params[0].name + '<br/>'
        for (let i = 0; i < params.length; i++) {
          const markerStr1 =
            '<span style="display:inline-block;margin-right:4px;border-radius:10px;width:10px;height:10px;background-color:'
          const markerStr2 = '"></span>'
          const unit = i === 2 ? '（%）' : '（万元）'
          str += markerStr1 + colorList[i] + markerStr2 + params[i].seriesName + '：' + params[i].value + unit + '<br/>'
        }
        return str
      },
      show: true,

      textStyle: {
        align: 'left',
        color: '#333',
        fontSize: 12,
      },
      // trigger：axis , item
      trigger: 'axis',
    },
    xAxis: {
      axisLabel: {
        //	margin:15,
        color: textColor,
        fontSize: 12,
        fontStyle: 'normal',
        interval: 0,
      },
      axisLine: {
        // 坐标轴轴线相关设置
        lineStyle: {
          color: lineColor,
        },
      },
      axisTick: {
        // 坐标轴刻度相关设置。
        show: false,
      },
      boundaryGap: true,
      data: xData,
      name: '',
      splitLine: {
        lineStyle: {
          color: lineColor,
        },
        // 坐标轴在 grid 区域中的分隔线。
        show: true,
      },
      type: 'category',
    },
    yAxis: [
      {
        axisLabel: {
          color: textColor,
          fontSize: 12,
          fontStyle: 'normal',
        },
        axisLine: {
          show: false,
        },
        axisTick: {
          show: false,
        },
        name: '万元',
        nameTextStyle: {
          color: textColor,
        },
        splitLine: {
          lineStyle: {
            color: lineColor,
          },
          show: true,
        },
        splitNumber: 5,
        type: 'value',
      },
      {
        axisLabel: {
          color: '#fff',
          formatter: function (value) {
            return value + '%'
          },
          show: true,
        },
        axisLine: {
          lineStyle: {
            color: lineColor,
          },
          show: true,
        },
        axisTick: {
          show: false,
        },
        min: 0,
        name: '',
        nameTextStyle: {
          color: '#fff',
        },
        splitLine: {
          lineStyle: {
            color: lineColor,
          },
          show: true,
        },
        splitNumber: 5,
      },
    ],
  }

  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

/**
 * 货物采购金额TOP10
 *
 * @param itemData
 * @param id
 */
export function drawM1Right(itemData, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart) && myChart !== undefined) {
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
  const newItemData = _.sortBy(itemData, 'value')
  const myColor = _.cloneDeep(colorList).reverse()
  const nameData = _.map(newItemData, 'label') as string[]
  const numData = _.map(newItemData, 'value')
  const barData1 = []
  const barData2 = []
  const barData3 = []
  const barData4 = []
  _.map(nameData, (item, index) => {
    barData1.push(99.5)
    barData2.push(100)
    barData3.push(0)
    barData4.push(nameData.length - index)
  })
  const option: any = {
    backgroundColor: 'transparent',
    grid: {
      bottom: 0,
      containLabel: true,
      left: '5%',
      right: '8%',
      top: 0,
    },
    series: [
      {
        barWidth: 14,
        data: numData,
        itemStyle: {
          color: function (params) {
            const num = myColor.length
            return myColor[params.dataIndex % num]
          },
        },
        label: {
          color: '#ffffff',
          fontSize: '12',
          position: 'right',
          show: true,
        },
        name: '货物采购金额',
        type: 'bar',
        yAxisIndex: 0,
        z: 2,
      },
      {
        data: barData3,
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
          formatter: function (value) {
            return value.length > 11 ? value.substring(0, 11) + '...' : value
          },
        },
        axisLine: 'none',
        axisTick: 'none',
        data: nameData,
        offset: '10',
      },
      {
        axisLabel: {
          color: '#ffffff',
          fontSize: '0',
        },
        axisLine: 'none',
        axisTick: 'none',
        data: barData4,
      },
      {
        axisLine: {
          lineStyle: {
            color: 'rgba(0,0,0,0)',
          },
        },
        axisNameGap: '10',
        data: [],
        name: '',
      },
    ],
  }
  myChart.setOption(option, true)
  myChart.hideLoading()
  resize(chartIdDom, myChart)
}

/**
 * 产能价格结构分析
 *
 * @param priceStruct
 * @param id
 * @param timeTicket
 */
export function drawM2Left(priceStruct: Partial<Board.PriceStruct>, id) {
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart) && myChart !== undefined) {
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
  const areaData = _.map(priceStruct, (item: any) => {
    return { max: 0, name: item.name.replace('_', '.'), value: numberUtils.multiply(item.percent, 100, 2) }
  })
  const data = []
  areaData.forEach((item) => {
    data.push(item.value)
  })
  const maxNum = Math.max(...data)
  const allMax = ceilNumber(maxNum)
  areaData.forEach((item) => {
    item.max = allMax
  })
  const dataList = _.map(data, (x, xIndex) => {
    return {
      itemStyle: {
        color: colorList[xIndex],
      },
      lineStyle: {
        color: 'transparent',
      },
      value: _.map(data, (y, yIndex) => {
        if (xIndex === yIndex) {
          return x
        }
        return 0
      }),
    }
  })
  console.log('dataList', dataList)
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
      // 设置高度、
      itemGap: 5,
      // 设置宽度
      itemHeight: 8,
      itemWidth: 8,
      // icon: 'horizontal',
      // top: '-45px',
      orient: 'vertical',
      right: '0',
      textStyle: {
        color: '#ffffff',
        fontSize: 12,
      },
      top: '0',
    },
    polar: {
      center: ['40%', '50%'],
      radius: '55%',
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
      center: ['40%', '50%'],
      indicator: areaData,
      radius: '55%',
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
          ...dataList,
          {
            itemStyle: {
              color: 'rgba(40, 97, 132)',
            },
            symbolSize: 13,
            value: [0, 0, 0],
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
        center: ['40%', '50%'],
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
          formatter: '{d}%',
          // position: 'top',
        },
        labelLine: {
          length: 5,
          length2: 10,
        },
        radius: ['65%', '75%'],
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
 * 达产率VS产线利用率
 *
 * @param tableData
 * @param id
 * @param timeTicket
 */
const timeTicketM2Center = ref(null)
const yAxisIndex2 = ref(0)
const optionM2Center = ref(null)
export function drawM2Center(tableData: Partial<Board.ProductionRatio>[], id) {
  timeTicketM2Center.value = null
  yAxisIndex2.value = 0
  optionM2Center.value = null
  const chartIdDom = document.getElementById(id)
  let myChart = echarts.getInstanceByDom(chartIdDom)
  if ($utils.isNotEmpty(myChart) && myChart !== undefined) {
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
  const xData = _.map(tableData, (item) => item.factoryName)
  const leftData = _.map(tableData, (item) => numberUtils.multiply(item.productionPercent, 100, 2))
  const rightData = _.map(tableData, (item) => numberUtils.multiply(item.lineUsePercent, 100, 2))
  const timeLineData = [1]
  const legend = ['生产达产率', '产线利用率']
  const textColor = '#fff'
  const lineColor = 'rgba(255,255,255,0.2)'
  const colors = [
    {
      borderColor: 'rgba(65,250,240,1)',
      end: 'rgba(43,163,205,0)',
      start: 'rgba(65,250,240,1)',
    },
    {
      borderColor: 'rgba(265,242,53,1)',
      end: 'rgba(265,242,53,0)',
      start: 'rgba(265,242,53,1)',
    },
  ]
  const dataZoomEndValue = 5
  optionM2Center.value = {
    baseOption: {
      backgroundColor: 'transparent',
      grid: [
        {
          bottom: '8%',
          containLabel: true,
          left: '5%',
          show: false,
          top: '10%',
          width: '37%',
        },
        {
          bottom: '8%',
          left: '54%',
          show: false,
          top: '10%',
          width: '0%',
        },
        {
          bottom: '8%',
          containLabel: true,
          right: '20%',
          show: false,
          top: '10%',
          width: '17%',
        },
      ],
      legend: {
        data: legend,
        // itemGap: 150,
        icon: 'horizontal',
        itemHeight: 5,
        itemWidth: 20,
        right: '20',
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
            color: textColor,
            ellipsis: '...',
            fontSize: 13,
            lineHeight: 15,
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
          data: xData.map(function (value) {
            return {
              textStyle: {
                align: 'center',
              },
              value: value,
            }
          }),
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
  optionM2Center.value.baseOption.timeline.data.push(timeLineData[0])
  optionM2Center.value.options.push({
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
          formatter: function (params) {
            return params.value + '%'
          },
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
          formatter: function (params) {
            return params.value + '%'
          },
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
    timeTicketM2Center.value && clearInterval(timeTicketM2Center.value)

    const autoScroll = () => {
      const option = optionM2Center.value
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
      clearInterval(timeTicketM2Center.value)
    })

    myChart.on('mouseout', () => {
      timeTicketM2Center.value = setInterval(autoScroll, 2000)
    })
    // 初始化时开始滚动
    timeTicketM2Center.value = setInterval(autoScroll, 2000)
  } else {
    myChart.setOption(optionM2Center.value)
    myChart.hideLoading()
  }
  resize(chartIdDom, myChart)
}
function clearDrawTimer() {
  clearInterval(timeTicketM2Center.value)
}

export default {
  clearDrawTimer,
  drawM1Center,
  drawM1Left,
  drawM1Right,
  drawM2Center,
  drawM2Left,
}
