// noinspection JSUnusedGlobalSymbols

import dayjs from 'dayjs'
import durationExt from 'dayjs/plugin/duration'
import { writeFileSync } from 'fs'
import AutoImport from 'unplugin-auto-import/vite'

dayjs.extend(durationExt)

export function durationLogger() {
  const timeObj = {
    buildEndTs: null,
    buildStartTs: null,
    finishTs: null,
    timespan: 0,
  }
  return {
    buildEnd: () => {
      timeObj.buildEndTs = dayjs()
      console.log(
        'Build End At：',
        timeObj.buildEndTs.format('YYYY-MM-DD HH:mm:ss'),
        ', Duration: ',
        dayjs.duration(timeObj.buildEndTs.diff(timeObj.buildStartTs)).format('mm:ss'),
      )
    },
    buildStart: () => {
      timeObj.buildStartTs = dayjs()
      console.log('Build Start At：', timeObj.buildStartTs.format('YYYY-MM-DD HH:mm:ss'))
      dayjs.duration(timeObj.buildStartTs.diff(timeObj.buildStartTs)).format('mm:ss')
    },
    closeBundle: () => {
      timeObj.finishTs = dayjs()
      console.log(
        'Finished At：',
        timeObj.finishTs.format('YYYY-MM-DD HH:mm:ss'),
        ', Duration: ',
        dayjs.duration(timeObj.finishTs.diff(timeObj.buildStartTs)).format('mm:ss'),
      )
    },
  }
}

export function autoImport() {
  return AutoImport({
    // auto generation auto-imports.d.ts file
    dts: false,

    eslintrc: {
      // Default `false`
      enabled: false,
      // Default `./.eslintrc-auto-import.json`
      filepath: './.eslintrc-auto-import.json',
      // Default `true`, (true | false | 'readonly' | 'readable' | 'writable' | 'writeable')
      globalsPropValue: false,
    },

    imports: [
      'vue',
      'vue-router',
      {
        '@/api': [['default', '$api']],
        '@/common/code': [['default', 'Code']],
        '@/common/constants': [['*', 'Constants'], 'TRUE', 'FALSE'],
        '@/common/enum': [['default', 'Enum']],
        '@/filters': [['default', '$filters']],
        '@/hooks/useBaseForm': ['useBaseForm'],
        '@/hooks/useBasePage': ['useBasePage', 'useBaseEditPage'],
        '@/hooks/usePermission': ['usePermission'],
        '@/hooks/useValidator': ['useValidator'],
        '@/store': [['default', 'useStore']],
        '@/store/modules/app.module': [['default', 'useAppStore']],
        '@/store/modules/code.module': [['default', 'useCodeStore']],
        '@/store/modules/custom.module': [['default', 'useCustomStore']],
        '@/store/modules/menu.module': [['default', 'useMenuStore']],
        '@/store/modules/tagsView.module': [['default', 'useTagsViewStore']],
        '@/store/modules/user.module': [['default', 'useUserStore']],
        '@/utils': [['default', '$utils']],
        '@/utils/common.utils': [['*', 'commonUtils']],
        '@/utils/libs/dayjs': [['default', 'dayjs']],
        '@/utils/libs/lodash': [
          ['default', '_'],
          ['default', '__'],
        ],
        '@/utils/message.utils': [['*', 'messageUtils']],
        '@/utils/number.utils': [['*', 'numberUtils']],
        'element-plus': [
          ['ElMessageBox', 'MessageBox'],
          ['ElLoading', 'Loading'],
        ],
        jquery: [['default', 'jq']],
      },
    ],
  })
}

export function registerProxyEvents(proxy) {
  proxy.on('proxyRes', function (proxyRes, req) {
    if (req.url.includes('/sys/code/generateCode.json')) {
      console.log('proxy req for' + req.url)
      let buffer = new Buffer('')
      proxyRes.on('data', function (data) {
        buffer = Buffer.concat([buffer, data])
      })

      proxyRes.on('end', function () {
        try {
          const res = JSON.parse(buffer.toString())
          Object.keys(res.info).forEach((fileName) => {
            writeFileSync(`src/common/${fileName.replace(/.js$/, '.ts')}`, res.info[fileName])
          })
        } catch (e) {
          console.error(e)
        }
      })
    }
  })
}

export const viewFileLoading = ({ command }) => ({
  configureServer({ middlewares }) {
    if (command !== 'serve') {
      return
    }
    middlewares.use((req, res, next) => {
      req.startTime = new Date()
      const calResponseTime = function () {
        const endTime = new Date()
        const duration = dayjs(endTime).diff(req.startTime, 'millisecond')
        if (duration >= 1000) {
          console.log(
            `【加载开始时间】${dayjs(req.startTime).format('YYYY-MM-DD HH:mm:ss')}`,
            `【加载结束时间】${dayjs(endTime).format('YYYY-MM-DD HH:mm:ss')}`,
            `【耗时】${duration}`,
            `【URL】${req.url}`,
          )
        }
      }

      res.once('finish', calResponseTime)
      /* res.once('close', calResponseTime)*/
      next()
    })
  },
  name: 'configure-server',
})
