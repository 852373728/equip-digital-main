import * as auth from '@/utils/auth'
import emitter from '@/utils/bus'
import * as businessUtils from '@/utils/business.utils'
import * as common from '@/utils/common.utils'
import * as excelUtils from '@/utils/excel.utils'
import * as messageUtils from '@/utils/message.utils'
import * as numberUtils from '@/utils/number.utils'
import * as treeUtils from '@/utils/tree.utils'

export default {
  ...common,
  auth,
  businessUtils,
  emitter,
  excelUtils,
  messageUtils,
  numberUtils,
  treeUtils,
}
