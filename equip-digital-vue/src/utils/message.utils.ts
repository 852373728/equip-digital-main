import { message } from './libs/resetMessage'

export { message }
/**
 * 显示一次消息
 * */
export const onceMessage = message
/**
 * 显示一次消息
 * */
/**
 * 显示服务端返回消息
 * */
export const showResponseMessage = (res, options = {}) => {
  return new Promise((resolve, reject) => {
    message({
      duration: res.success ? 3000 : 6000,
      message: res.message || '系统服务异常，请联系管理员！',
      showClose: true,
      type: res.success ? 'success' : 'error',
      ...options,
    })
    if (res.success) {
      return resolve(res)
    }
    reject(res)
  })
}
export const showResponseErrorMessage = (message, options = {}) => {
  return showResponseMessage({ message, success: false }, options)
}
/**
 * 通用确认方法
 * */
export const confirm = (
  message,
  { title = '提示', confirmButtonText = '确定', cancelButtonText = '取消', type = 'warning', ...options } = {},
) => {
  // @ts-ignore
  return MessageBox.confirm(message, title, {
    cancelButtonText,
    confirmButtonText,
    type,
    ...options,
  })
}
