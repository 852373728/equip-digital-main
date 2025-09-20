/**
 * 登录
 * @param data
 */
export const login = (params) => $api.commonApi.postParams('login', params)
/**
 * 获取登录失败次数
 */
export const getLoginFailCount = () => $api.commonApi.get('/getLoginFailCount')
/**
 * 获取密钥
 */
export const getEncryptKey = () => $api.commonApi.get('/getEncryptKey')
/**
 * 登出
 */
export const logout = () => $api.commonApi.get('/logout')

export const getValidateCode = async () => {
  const res: any = await $api.commonApi.get('/captcha.jpg')
  return 'data:image/jpeg;base64,' + res
}
