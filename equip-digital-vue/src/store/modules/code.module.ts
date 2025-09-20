import { defineStore } from 'pinia'

import type Code from '@/common/code.js'
import TCodeArray = CodeModule.TCodeArray

const useCodeStore = defineStore({
  id: 'code',
  state: () => ({
    codeMap: {},
  }),
  getters: {
    lists: (state) => _.mapValues(state.codeMap, 'options') as TCodeArray,
    maps: (state): Code => _.mapValues(state.codeMap, 'map'),
    keyMaps: (state): Code => _.mapValues(state.codeMap, 'keyMaps'),
  },
  actions: {
    async loadCodeMap() {
      const groupMap = await $api.sys.codeApi.getCodeGroupMapFromCache()
      _.each(groupMap, (codeList, typeCode) => {
        const codeMap = {
          map: {},
          options: [],
          keyMaps: {},
        }
        codeMap.map = $utils.mapKeyValue(codeList, 'configCode', 'configName')
        codeMap.options = _.map(codeList, (item) =>
          _.assign(
            {
              value: item.configCode,
              label: item.configName,
            },
            item,
          ),
        )
        codeMap.keyMaps = $utils.mapKeyValue(codeMap.options, 'configCode', (value) => value)
        this.setCodeMap({ typeCode, codeMap })
      })
    },

    async setCodeMap({ typeCode, codeMap }) {
      this.$patch((state) => {
        state.codeMap[typeCode] = codeMap
      })
    },

    getName(typeCode, value) {
      return this.maps[typeCode][value]
    },

    getCodeObject(typeCode, value) {
      return this.keyMaps[typeCode][value]
    },
  },
})

export default useCodeStore
