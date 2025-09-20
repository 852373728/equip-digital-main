// 第2屏动画
export function barHover(timeTicket, myChart, option, parames) {
  timeTicket && clearInterval(timeTicket)
  const autoScroll = () => {
    // 每次向后滚动一个，最后一个从头开始
    if (option.dataZoom[0].endValue === parames.xData.length - 1) {
      // 1
      option.dataZoom[0].startValue = 0
      option.dataZoom[0].endValue = parames.dataZoomEndValue
      // 2
      option.options[0].dataZoom[0].startValue = 0
      option.options[0].dataZoom[0].endValue = parames.dataZoomEndValue
      parames.yAxisIndex2 = 0
    } else {
      // 1
      option.dataZoom[0].startValue = option.dataZoom[0].startValue + 1
      option.dataZoom[0].endValue = option.dataZoom[0].endValue + 1
      // 2
      option.options[0].dataZoom[0].startValue = option.options[0].dataZoom[0].startValue + 1
      option.options[0].dataZoom[0].endValue = option.options[0].dataZoom[0].endValue + 1
      parames.yAxisIndex2 += 1
    }
    myChart?.setOption(option)
    myChart?.hideLoading()
  }
  myChart.on('mouseover', () => {
    clearInterval(timeTicket)
  })

  myChart.on('mouseout', () => {
    timeTicket = setInterval(autoScroll, parames.time || 2000)
  })

  // 初始化时开始滚动
  timeTicket = setInterval(autoScroll, parames.time || 2000)
}

export default {
  barHover,
}
