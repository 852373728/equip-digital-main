import * as baseApi from '@/api/base/base.api'
import * as boardApi from '@/api/board.api'
import * as commonApi from '@/api/common.api'
import fileApi from '@/api/file/file.api'
import fileManageApi from '@/api/file/fileManage.api'
import homeApi from '@/api/home.api'
import * as loginApi from '@/api/login.api'
import prdApi from '@/api/prd.api'
import announceApi from '@/api/sys/announce.api'
import codeApi from '@/api/sys/code.api'
import corpApi from '@/api/sys/corp.api'
import deptApi from '@/api/sys/dept.api'
import menuApi from '@/api/sys/menu.api'
import roleApi from '@/api/sys/role.api'
import userApi from '@/api/sys/user.api'
import purchasingCompanyApi from '@/api/fps/purchasingCompany.api'
export default {
  base: {
    baseApi,
  },
  boardApi,
  commonApi,
  file: {
    fileApi,
    fileManageApi,
  },
  fps:{
    purchasingCompanyApi
  },
  homeApi,
  loginApi,
  prdApi,
  sys: {
    announceApi,
    codeApi,
    corpApi,
    deptApi,
    menuApi,
    roleApi,
    userApi,
  },
}
