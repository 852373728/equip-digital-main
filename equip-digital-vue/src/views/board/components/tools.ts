/**
 *  echarts tooltip 自动轮播
 *  @author liuwei
 *  @param myChart  //初始化echarts的实例
 *  @param option   //指定图表的配置项和数据
 *  @param option.totalNum      //类目数量(原因：循环时达到最大值后，使其从头开始循环)
 *  @param option.time     //轮播间隔时长
 */
export function autoHover(timeTicket, myChart, option, noShowTip) {
  timeTicket && clearInterval(timeTicket)
  const defaultData = {
    noShowTip: false,
    num: 100,
    seriesIndex: 0,
    // 设置默认值
    time: 2000,
  }
  if (!option.time) {
    option.time = defaultData.time
  }
  if (!option.totalNum) {
    option.totalNum = defaultData.num
  }
  if (!option.seriesIndex) {
    option.seriesIndex = defaultData.seriesIndex
  }
  if (!noShowTip) {
    noShowTip = defaultData.noShowTip
  }
  let currentIndex = -1
  const chartHover = function () {
    myChart.dispatchAction({
      dataIndex: currentIndex,
      seriesIndex: option.seriesIndex,
      type: 'downplay',
    })
    currentIndex = (currentIndex + 1) % option.totalNum
    if (option.totalNum > option.rowNum) {
      if (currentIndex !== 0 && currentIndex % option.rowNum === 0) {
        option.options.dataZoom[0].endValue = option.options.dataZoom[0].endValue + option.rowNum
        option.options.dataZoom[0].startValue = option.options.dataZoom[0].startValue + option.rowNum
      } else if (currentIndex === 0 && option.options.dataZoom[0].endValue >= option.totalNum - 1) {
        option.options.dataZoom[0].endValue = option.rowNum - 1
        option.options.dataZoom[0].startValue = 0
      }
      myChart.setOption(option.options)
    }
    myChart.dispatchAction({
      dataIndex: currentIndex,
      seriesIndex: option.seriesIndex,
      type: 'highlight',
    })
    if (!noShowTip) {
      myChart.dispatchAction({
        dataIndex: currentIndex,
        seriesIndex: option.seriesIndex,
        type: 'showTip',
      })
    }
    if (option.isEmit && option.emitName) {
      if (currentIndex >= option.totalNum) {
        currentIndex = 0
      }
      let key = currentIndex
      if (option.typeCode) {
        key = _.values(Code[option.typeCode])[currentIndex]
      }
      $utils.emitter.emit(option.emitName, {
        key,
      })
    }
  }
  timeTicket = setInterval(chartHover, option.time)
  myChart.on('mouseover', function (params) {
    clearInterval(timeTicket)
    myChart.dispatchAction({
      dataIndex: currentIndex,
      seriesIndex: 0,
      type: 'downplay',
    })
  })

  myChart.on('mouseout', function () {
    timeTicket && clearInterval(timeTicket)
    timeTicket = setInterval(chartHover, option.time)
  })
}

export function tableInterval(tableRef, time) {
  const scrollTable = function () {
    const rowHeight = tableRef.$el
      .querySelectorAll('.el-table__body')[0]
      .querySelectorAll('.el-table__row')[0].offsetHeight
    const tableDom = tableRef.$refs.bodyWrapper.getElementsByClassName('el-scrollbar__wrap')[0]
    if (tableDom.clientHeight + tableDom.scrollTop === tableDom.scrollHeight) {
      tableDom.scrollTop = 0
    } else {
      tableDom.scrollTop += rowHeight
    }
  }
  return tableRef ? setInterval(scrollTable, time) : null
}
export function clearTime(timeTicket) {
  clearInterval(timeTicket)
  timeTicket = null
}
const getArrByKey = (data: any, k: string) => {
  const key = k || 'value'
  const res: Array<number> = []
  if (data) {
    data.forEach(function (t: any) {
      res.push(t[key])
    })
  }
  return res
}
export function getZoomScale(zoomScale) {
  // let scale = 1
  // if (zoomScale < 1) {
  //   scale = 0.9
  // }
  return {
    height: '100%',
    width: '100%',
    // transform: `scale(${scale},1)`,
    // transformOrigin: `0 ${(1 - zoomScale) * 100}%`,
    // zoom: `${1 / zoomScale}`,
  }
}
export function setZoom(zoomScale) {
  // 处理缩放导致canvas定位异常
  // document.styleSheets[document.styleSheets.length - 1].insertRule(`canvas {zoom:scale(${1 / zoomScale})}`)
  // // document.styleSheets[document.styleSheets.length - 1].insertRule(`canvas {transform:scale(${zoomScale})}`)
  // document.styleSheets[document.styleSheets.length - 1].insertRule(
  //   `canvas {transform-origin:0 ${(1 - zoomScale) * 100}%}`,
  // )
  // const vo={
  //   'mapChart','m1RightChart','m2LeftChart','m2CenterChart','m2RightChart','m3LeftChart','m3CenterChart'
  // }
  // Object.keys(vo).map((key) => {
  //   const element = document.getElementById(key)
  //
  //   // 设置元素的样式
  //   // element.style.zoom = ' + 1 / zoomScale + '
  //   element.style.transform = '20px'
  //   element.style.backgroundColor = 'yellow'
  // })

  document.styleSheets[document.styleSheets.length - 1].insertRule('canvas {zoom: ' + 1 / zoomScale + '}')
  document.styleSheets[document.styleSheets.length - 1].insertRule('canvas {transform: scale(' + zoomScale + ')}')
  document.styleSheets[document.styleSheets.length - 1].insertRule('canvas {transform-origin: 0 0}')
}
export default {
  autoHover,
  clearTime,
  getArrByKey,
  getZoomScale,
  setZoom,
  tableInterval,
}
