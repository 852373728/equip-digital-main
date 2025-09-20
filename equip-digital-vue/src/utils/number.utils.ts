// noinspection JSUnresolvedFunction

/**
 * 合计
 * */
export const sum = (arr, precision = 0) => {
  return _.chain(arr)
    .map((num) => {
      if (_.isNaN(num)) {
        return 0
      }
      return Number(num) || 0
    })
    .sum()
    .round(precision)
    .value()
}
/**
 * 相减
 * */
export const sub = (num1, num2, precision = 0) => $utils.numberUtils.round(num1 - num2, precision)
/**
 * 相乘
 * */
export const multiply = (num1, num2, precision = 0) => $utils.numberUtils.round(num1 * num2, precision)
/**
 * 相除
 * */
export const div = (num1, num2, precision = 0, { trailingZero = false, isPercent = false } = {}) => {
  const num = $utils.numberUtils.round(num1 / num2, precision)
  if (_.isNaN(num)) {
    return 0
  }
  if (trailingZero) {
    return addZeroes(num, precision)
  }
  if (isPercent) {
    return $utils.numberUtils.round(num * 100, Math.abs(precision - 2)) + '%'
  }
  return num
}

export const addZeroes = (num, precision) => num.toFixed(Math.max(((num + '').split('.')[1] || '').length, precision))

/**
 * @param num 数字
 * @param startFrom 从几开始，默认为 1
 * @example 5 ==> [0, 1, 2, 3, 4]
 *
 * */
export const numberToArray = (num, startFrom = 1) => [...Array(num).keys()].map((x) => x + startFrom)
/**
 * 数量保留小数位
 * */
export const round = (value, precision = 6) => _.round(_.round(Number(value), precision + 1), precision)
