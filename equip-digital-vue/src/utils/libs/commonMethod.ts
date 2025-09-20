// noinspection JSUnresolvedFunction

/**
 * 近一年月份(近半年)
 * */
export function getNearlyYearMonth(showType, monthNum) {
  const dataArr = []
  const dataArr2 = []
  const data = new Date()
  // 获取到当前月份,设置月份
  data.setMonth(data.getMonth() + 1, 1)
  const monthCount = monthNum || 12
  for (let i = 0; i < monthCount; i++) {
    // 每次循环一次 月份值减1
    data.setMonth(data.getMonth() - 1)
    const m = data.getMonth() + 1
    let m2 = m
    dataArr.push(m + '月')
    m2 = m < 10 ? '0' + m : m
    dataArr2.push(data.getFullYear() + '-' + m2)
  }
  let list = []
  if (showType === 'yyyy-mm') {
    list = dataArr2
  } else {
    list = dataArr
  }
  // dataArr.reverse()
  return list
}
/**
 * 近一年[start,end]
 * */
export function getPassYearFormatDate(showType) {
  const dataArr = []
  const data = new Date()
  // 获取到当前月份,设置月份
  data.setMonth(data.getMonth() + 1, 1)
  for (let i = 0; i < 12; i++) {
    // 每次循环一次 月份值减1
    data.setMonth(data.getMonth() - 1)
    let m = data.getMonth() + 1
    m = m < 10 ? '0' + m : m
    dataArr.push(data.getFullYear() + '-' + m)
  }
  const _dataArr = dataArr.reverse()

  return [_dataArr[0], _dataArr[11]]
}
/**
 * 近一月，近7天——dayNum：天数，showType：'yyyy-mm-dd'/'mm-dd'/'dd'
 * */
export function getLastDates(dayNum, showType) {
  const d = new Date()
  const list = []
  for (let i = 1; i <= dayNum; i++) {
    let month
    const r = d.getDate() - 1
    d.setDate(Math.abs(r))
    const day = d.getDate() < 10 ? '0' + d.getDate() : d.getDate()
    r < 0
      ? (month = d.getMonth() < 10 ? '0' + d.getMonth() : d.getMonth())
      : (month = d.getMonth() + 1 < 10 ? '0' + parseInt(d.getMonth() + 1) : d.getMonth() + 1)
    const year = new Date().getFullYear()
    if (showType === 'dd') {
      list.push(day)
    } else if (showType === 'mm-dd') {
      list.push(month + '-' + day)
    } else if (showType === 'yyyy-mm-dd') {
      list.push(year + '-' + month + '-' + day)
    }
  }
  return list
}
/**
 * 两个日期之间所有月份，showType：'yyyy-mm'
 * */
export function getBetweenMonth(start, end, showType) {
  const result = []
  const s = start.split('-')
  const e = end.split('-')
  const min = new Date()
  const max = new Date()
  min.setFullYear(s[0], s[1] * 1 - 1, 1)
  max.setFullYear(e[0], e[1] * 1 - 1, 1)
  const curr = min
  while (max.getTime() - curr.getTime() >= 0) {
    const month = curr.getMonth()
    let monthStr = month + 1
    if (monthStr >= 1 && monthStr <= 9) {
      monthStr = '0' + monthStr
    }
    let str = curr.getFullYear() + '-' + monthStr
    const s = curr.getFullYear() + '-0'
    if (str === s) {
      str = curr.getFullYear() + '-1'
    }
    result.push(str)
    curr.setMonth(month + 1)
  }
  let _result = []
  if (showType === 'yyyy年mm月') {
    result.forEach((item) => {
      item = item.replace('-', '年') + '月'
      _result.push(item)
    })
  } else {
    _result = result
  }
  return _result.reverse()
}
