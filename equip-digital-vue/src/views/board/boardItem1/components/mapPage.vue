<template>
  <div id="myMap" ref="myMap" class="myMap"></div>
</template>

<script lang="ts" setup>
import axios from 'axios'
import * as echarts from 'echarts'

const props = defineProps({
  model: {
    default: () => ({}),
    type: Object,
  },
})

// 定义当前所有的地图
let allMap = new Map()

// 当前地图
const currentMap = ref(null)
// echarts实例
const myChart = ref(null)
const defaultMapName = 'china'
const currentAdcode = ref(100000)
const hnCoordinates = [
  [
    [
      [110.106396, 20.026812],
      [110.042339, 19.991384],
      [109.997375, 19.980136],
      [109.965346, 19.993634],
      [109.898825, 19.994196],
      [109.855093, 19.984073],
      [109.814441, 19.993072],
      [109.76147, 19.981261],
      [109.712195, 20.017253],
      [109.657993, 20.01163],
      [109.585312, 19.98801],
      [109.526797, 19.943573],
      [109.498464, 19.873236],
      [109.411001, 19.895184],
      [109.349407, 19.898561],
      [109.300748, 19.917693],
      [109.25948, 19.898561],
      [109.255784, 19.867045],
      [109.231147, 19.863105],
      [109.159082, 19.79048],
      [109.169553, 19.736411],
      [109.147379, 19.704863],
      [109.093792, 19.68965],
      [109.048829, 19.619764],
      [108.993394, 19.587065],
      [108.92872, 19.524468],
      [108.855424, 19.469182],
      [108.806148, 19.450561],
      [108.765496, 19.400894],
      [108.694047, 19.387346],
      [108.644772, 19.349518],
      [108.609048, 19.276661],
      [108.591186, 19.141592],
      [108.598577, 19.055633],
      [108.630606, 19.003017],
      [108.637997, 18.924346],
      [108.595497, 18.872256],
      [108.593033, 18.809386],
      [108.65278, 18.740258],
      [108.663866, 18.67337],
      [108.641077, 18.565614],
      [108.644772, 18.486738],
      [108.68912, 18.447571],
      [108.776583, 18.441894],
      [108.881293, 18.416344],
      [108.905315, 18.389087],
      [108.944735, 18.314107],
      [109.006329, 18.323198],
      [109.108575, 18.323766],
      [109.138756, 18.268081],
      [109.17448, 18.260125],
      [109.287813, 18.264671],
      [109.355566, 18.215221],
      [109.441182, 18.199303],
      [109.467051, 18.173718],
      [109.527413, 18.169169],
      [109.584696, 18.143579],
      [109.661688, 18.175424],
      [109.726362, 18.177698],
      [109.749767, 18.193618],
      [109.785492, 18.339672],
      [109.919767, 18.375457],
      [110.022629, 18.360121],
      [110.070672, 18.376025],
      [110.090382, 18.399309],
      [110.116867, 18.506602],
      [110.214186, 18.578662],
      [110.246215, 18.609859],
      [110.329366, 18.642185],
      [110.367555, 18.631977],
      [110.499366, 18.651824],
      [110.499366, 18.751592],
      [110.578206, 18.784458],
      [110.590525, 18.838841],
      [110.585597, 18.88075],
      [110.619474, 19.152334],
      [110.676756, 19.286264],
      [110.706321, 19.320153],
      [110.729727, 19.378878],
      [110.787009, 19.399765],
      [110.844292, 19.449996],
      [110.888023, 19.518827],
      [110.920668, 19.552668],
      [111.008747, 19.60398],
      [111.061718, 19.612436],
      [111.071573, 19.628784],
      [111.043856, 19.763448],
      [111.013675, 19.850159],
      [110.966248, 20.018377],
      [110.940994, 20.028499],
      [110.871393, 20.01163],
      [110.808567, 20.035808],
      [110.778386, 20.068415],
      [110.744509, 20.074036],
      [110.717408, 20.148778],
      [110.687843, 20.163947],
      [110.655814, 20.134169],
      [110.562191, 20.110006],
      [110.526467, 20.07516],
      [110.495054, 20.077408],
      [110.387265, 20.113378],
      [110.318279, 20.108882],
      [110.28933, 20.056047],
      [110.243135, 20.077408],
      [110.144585, 20.074598],
      [110.106396, 20.026812],
    ],
  ],
]
const geoCoordMap = ref({})

watch(currentAdcode, async (newval, oldval) => {
  const nextMap = allMap.get(newval)
  if (nextMap?.childrenNum && nextMap.childrenNum > 0) {
    currentMap.value = nextMap
    if (currentMap.value.parentadcode === undefined) {
      currentMap.value.parentadcode = oldval
    }
    renderChart(nextMap)
  }
})

function open() {
  init()
}

const init = () => {
  allMap.set(100000, {
    adcode: 100000,
    center: [0, 0],
    childrenNum: 34,
    hasRegister: false,
    name: defaultMapName,
    url: 'https://geo.datav.aliyun.com/areas_v3/bound/100000_full.json',
  })
  currentMap.value = allMap.get(currentAdcode.value)
  myChart.value = echarts.init(document.getElementById('myMap'))
  renderChart(currentMap.value)
  // 图表跟随屏幕自适应
  window.addEventListener('resize', () => {
    myChart.value.resize()
  })
}

/**
 * 用于处理散点图数据
 *
 * @param data
 * @param showName
 */
function convertData(data, showName) {
  const res = []
  // if (!showName) {
  //   data = _.clone(data).filter((item) => item.customerCount !== 0)
  // }
  for (let i = 0; i < data.length; i++) {
    const geoCoord = geoCoordMap.value[data[i].name]
    if (geoCoord) {
      res.push({
        ...data[i],
        value: geoCoord.concat(data[i].customerCount),
      })
    }
  }
  return res
}

function getCurrentAdCode(mapdata) {
  const currentMap = new Map()
  mapdata.features.map((item) => {
    if (item.properties.name !== '') {
      const cityinfo = {
        adcode: item.properties.adcode,
        center: item.properties.center,
        childrenNum: item.properties.childrenNum,
        hasRegister: false,
        level: item.properties.level,
        name: item.properties.name,
        parentadcode: item.properties.parent?.adcode,
        url: `https://geo.datav.aliyun.com/areas_v3/bound/${item.properties.adcode}_full.json`,
      }
      currentMap.set(cityinfo.adcode, cityinfo)
    }
  })
  return currentMap
}

const renderChart = async (cMap) => {
  myChart.value.clear()
  myChart.value.showLoading({
    color: 'transparent',
    fontSize: '14px',
    maskColor: 'transparent',
    text: '数据正在加载，请稍候...',
    textColor: '#fff',
    zlevel: 3,
  })
  const { data: mapdata } = await axios.get(cMap?.url)
  // 海南省处理
  mapdata.features = _.cloneDeep(mapdata.features).filter((item) => item.properties.adcode !== '100000_JD')
  Object.keys(mapdata.features).forEach((key) => {
    if (mapdata.features[key].properties.adcode === 460000) {
      mapdata.features[key].geometry.coordinates = hnCoordinates
    }
  })

  const currentName = cMap?.name
  // 判断是否注册过
  if (!cMap?.hasRegister) {
    echarts.registerMap(currentName, mapdata)
    const currentCityMap = getCurrentAdCode(mapdata)
    allMap = new Map([...allMap, ...currentCityMap])
    allMap.get(cMap?.adcode).hasRegister = true
  }
  geoCoordMap.value = {}
  const seriesData = _.map(props.model.countrySaleAnalysis.list, (item) => {
    return { ...item, name: item.province }
  })
  _.each(seriesData, (item, index) => {
    Object.keys(mapdata.features).forEach((key) => {
      if (item.name === mapdata.features[key].properties.name) {
        if (mapdata.features[key].properties.centroid === undefined || item.name === '三沙市') {
          geoCoordMap.value[item.name] = mapdata.features[key].properties.center
        } else {
          geoCoordMap.value[item.name] = mapdata.features[key].properties.centroid
        }
      }
    })
  })
  const mapSeriesData = _.map(_.clone(seriesData), (item) => {
    return Object.assign(
      {},
      {
        ...item,
        label: {
          show: false,
        },
      },
    )
  })
  const maxValue = _(seriesData).map('value').max() || 100
  const option: any = {
    geo: {
      aspectScale: 0.92,
      emphasis: {
        show: false,
      },
      itemStyle: {
        areaColor: '#031525',
        borderColor: '#FFFFFF',
      },
      label: {
        show: false,
      },
      map: currentName,
      // 是否显示南海诸岛
      regions: [
        {
          itemStyle: {
            areaColor: '#3a7fd5',

            label: {
              show: false,
            },
            // opacity为0不绘制该图形
            opacity: 0,
          },
          name: '南海诸岛',
          value: 0,
        },
      ],

      roam: false,

      selectedMode: 'false',

      top: '0',

      zoom: 1,
    },

    // 层级地图配置
    series: [
      // convertData(seriesData),
      // 未知作用
      {
        coordinateSystem: 'geo',
        data: convertData(seriesData, true),
        emphasis: {
          show: true,
        },
        itemStyle: {
          color: '#F7C034',
          shadowBlur: 10,
          shadowColor: '#F7C034',
          show: true,
          zlevel: 3,
        },
        label: {
          formatter(d) {
            return `${d.name}`
          },
          offset: [0, 0],
          position: 'right',
          show: true,
          zlevel: 2,
        },
        rippleEffect: {
          brushType: 'stroke',
          // 涟漪特效
          period: 4,
          scale: 4,
          zlevel: 3,
        },
        symbol: 'circle',
        symbolSize: function (val) {
          return 8 + val[2] / 1000
        },

        type: 'effectScatter',
      },
      {
        aspectScale: 0.92,
        data: mapSeriesData,
        emphasis: {
          itemStyle: {
            areaColor: '#F7C034',
          },
          label: {
            color: '#333',
            show: true,
            textBorderColor: '#FFF',
            textBorderWidth: 2,
          },
        },
        itemStyle: {
          areaColor: '#3071c9',
          borderColor: new echarts.graphic.LinearGradient(
            0,
            0,
            0,
            1,
            [
              {
                color: '#53D9FF',
                offset: 0,
              },
              {
                color: '#53D9FF',
                offset: 1,
              },
            ],
            false,
          ),
          borderWidth: 1,
          shadowBlur: 10,
          shadowColor: 'rgba(10,76,139,1)',
          shadowOffsetY: 1,
        },
        label: {
          color: '#333',
          formatter(d) {
            return `${d.name}`
          },
          offset: [0, 0],
          position: 'right',
          show: false,
          textBorderColor: '#FFF',
          textBorderWidth: 2,
        },
        map: currentName,
        name: `${currentName}地图`,
        roam: false,
        selectedMode: 'false',
        top: '0',
        type: 'map',
        zoom: 1,
      },
      // 地图点的动画效果-气球
      {
        coordinateSystem: 'geo',
        data: convertData(seriesData, false),
        emphasis: {
          scale: true,
        },

        itemStyle: {
          borderColor: '#F7C034',
          borderWidth: 0.6,
          color: '#F7C034',
          opacity: 1,
        },

        label: {
          color: '#fff',
          fontSize: 12,
          fontWeight: 'normal',
          formatter(params) {
            return params.data.customerCount
          },
          lineHeight: 15,
          show: true,
        },

        name: '气球',
        rippleEffect: {
          brushType: 'stroke',
        },
        showEffectOn: 'render',
        symbol: 'pin',

        symbolSize: function (val) {
          if (String(val[2]).length === 1) {
            return [32, 28]
          }
          if (String(val[2]).length === 2) {
            return [42, 38]
          }
          return [48, 44]
        },
        // symbolSize: [45, 40],
        type: 'scatter',
        zlevel: 2,
      },
    ],

    tooltip: {
      color: '#F7C034',
      formatter(params) {
        if (params.data === undefined) {
          return ''
        }
        return `<div style="padding: 5px;"><div>${params.name}</div><div>销售总额：${
          numberUtils.div(params?.data?.amt, 10000, 4) || 0
        }万元</div><div>销售件数：${params?.data?.num || 0}件</div><div>经销商数：${
          params?.data?.customerCount || 0
        }个</div><div>二批客户数：${params?.data?.secondCustomerCount || 0}个</div></div>`
      },
    },

    // 热力图配置
    visualMap: {
      align: 'center',
      bottom: '10%',
      calculable: true,
      inRange: {
        color: ['#3a7fd5', '#3a7fd5'],
      },
      itemWidth: 10,
      left: 'left',
      max: maxValue,
      min: 0,
      orient: 'vertical',
      seriesIndex: '1',
      show: false,
    },
  }
  if (currentName === '海南省') {
    option.geo.center = [109.844902, 19.0392]
    option.geo.layoutCenter = ['50%', '40%']
    option.geo.layoutSize = '300%'

    option.series[1].center = [109.844902, 19.0392]
    option.series[1].layoutCenter = ['50%', '40%']
    option.series[1].layoutSize = '300%'
  } else {
    option.geo.center = undefined
    option.geo.layoutCenter = undefined
    option.geo.layoutSize = undefined

    option.series[1].center = undefined
    option.series[1].layoutCenter = undefined
    option.series[1].layoutSize = undefined
  }
  myChart.value.clear()
  myChart.value.setOption(option, true)
  myChart.value.hideLoading()
  convertData(seriesData, false)
  // const _t = -1
  // const newData = convertData(seriesData, false)
  // setInterval(() => {
  //   myChart.value.dispatchAction({
  //     dataIndex: _t % newData.length,
  //     seriesIndex: 2,
  //     type: 'downplay',
  //   })
  //   _t++
  //   myChart.value.dispatchAction({
  //     dataIndex: _t % newData.length,
  //     seriesIndex: 2,
  //     type: 'highlight',
  //   })
  //   myChart.value.dispatchAction({
  //     dataIndex: _t % newData.length,
  //     seriesIndex: 2,
  //     type: 'showTip',
  //   })
  // }, 2000)
}

defineExpose({ open })
</script>

<style lang="scss" scoped>
/* 这里是组件的样式 */
.myMap {
  margin: 0 auto;
  width: 100%;
  height: 100%;
}
</style>
