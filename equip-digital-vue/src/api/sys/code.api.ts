import request from '@/utils/request'

const env = import.meta.env.VITE_APP_ENV

const codeApi = {
  getCodeMap(typeCode) {
    return request({
      url: '/sys/code/map.json',
      method: 'get',
      params: {
        typeCode,
      },
    })
  },

  async findCodeList(typeCode) {
    const _url = '/sys/code/list.json'
    let codeList = await request({
      url: _url,
      method: 'get',
      params: {
        typeCode,
      },
    })
    // @ts-ignore
    codeList = _.map(codeList, (item) =>
      _.assign(
        {
          code: item.configCode,
          name: item.configName,
        },
        item,
      ),
    )
    return codeList
  },

  getCodeGroupMapFromCache() {
    return request({
      url: '/sys/code/getCodeGroupMapFromCache.json',
      method: 'get',
    })
  },

  async findSelectList(typeCode, hasAll) {
    const codeList = await this.findCodeList(typeCode)
    const list = _.map(codeList, (item) =>
      _.assign(
        {
          value: item.configCode,
          label: item.configName,
        },
        item,
      ),
    )

    if (hasAll) {
      list.unshift({
        value: '',
        label: '全部',
      })
    }
    return list
  },

  findEnumPackageList() {
    return request({
      url: '/sys/code/findEnumPackageList.json',
      method: 'get',
    })
  },

  generateCode: () => $api.commonApi.get('/sys/code/generateCode.json', { isDev: env === 'dev' }),

  getEnumPackageName(typeCode) {
    return request({
      url: '/sys/code/getEnumPackageName.json',
      method: 'get',
      params: {
        typeCode,
      },
    })
  },

  generateEnum(data) {
    return $api.commonApi.save('/sys/code/generateEnum.json', data)
  },

  saveCodeList(data) {
    return $api.commonApi.save('/sys/code/saveCodeList.json', data)
  },

  deleteById(id) {
    return $api.commonApi.remove(id, '/sys/code/deleteById.json')
  },

  /**
   * 删除
   * */
  deleteByTypeCode(typeCode, url) {
    return request({
      url: url,
      method: 'post',
      params: {
        typeCode,
      },
    })
  },

  /**
   * 枚举列表
   * */
  findEnumList(typeCode) {
    return request({
      url: '/sys/code/findEnumList.json',
      method: 'get',
      params: {
        typeCode,
      },
    })
  },

  reloadCodeCache() {
    return request({
      url: '/sys/code/reloadCodeCache.json',
      method: 'get',
    })
  },
}

export default codeApi
