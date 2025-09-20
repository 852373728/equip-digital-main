import request from '@/utils/request'

const prdApi = {
  /**
   * =============== 成品入库 =================
   * */

  /**
   * 成品入库单详情
   * */
  findStgPlanById(id) {
    return request({
      url: '/stg/plan/findStgPlanById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },

  /**
   * 成品入库单-计划明细
   * */
  getStgPlanDtlById(id) {
    return request({
      url: '/stg/plan/getStgPlanDtlPrdById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },
  /**
   * 成品入库单-实际入库单列表
   * */
  getInfoListById(id) {
    return request({
      url: '/stg/plan/getInfoListById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },

  /**
   * =============== 成品组盘 =================
   * */
  /**
   * 成品组盘-实际组盘详情列表
   * */
  getAssemblyListById(id) {
    return request({
      url: '/stg/plan/getAssemblyListById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },
  /**
   * =============== 成品发货 =================
   * */

  /**
   * 成品发货-根据id查找详情数据
   * */
  findSendById(id) {
    return request({
      url: '/send/findById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },
  /**
   * 成品发货-根据id查找发货明细(补车明细)
   * */
  getSendDtlList(vo) {
    return request({
      url: '/send/getSendDtlList.json',
      method: 'get',
      params: {
        ...vo,
      },
    })
  },

  /**
   * 成品发货-根据id查找发货明细
   * */
  getSendDtlPrdList(id, sendNo) {
    return request({
      url: '/send/getSendDtlPrdList.json',
      method: 'get',
      params: {
        id,
        sendNo,
      },
    })
  },

  /**
   * 成品发货-根据id查找发货补车明细(列表弹窗)
   * */
  getSendPrdSupplementList(id) {
    return request({
      url: '/send/getSendPrdSupplementList.json',
      method: 'get',
      params: {
        id,
      },
    })
  },
  /**
   * 成品发货-保存
   * */
  saveSend: (data) => $api.commonApi.save('/send/save.json', data),
  /**
   * =============== 发货审核 =================
   * */
  /**
   * 发货审核-根据id查找详情数据
   * */
  getSendAuditFindById(id) {
    return request({
      url: '/send/audit/findById.json',
      method: 'get',
      params: {
        id,
      },
    })
  },
  /**
   * 发货审核-审核
   * */
  auditSend(data) {
    return request({
      url: '/send/audit/audit.json',
      method: 'post',
      data,
    })
  },
  /**
   * =============== 排产 =================
   * */

  /**
   * 成品发货-根据id查找详情数据
   * */
  getPrdPlan(prdPlanId) {
    return request({
      url: '/prd/plan/getPrdPlan.json',
      method: 'get',
      params: {
        prdPlanId,
      },
    })
  },
  /**
   * 保存排产单
   * */
  savePrdPlan: (data) => $api.commonApi.save('/prd/plan/savePrdPlan.json', data),
  /**
   * 审批排产单
   * */
  approvalPrdPlan(data) {
    return request({
      url: '/prd/plan/approval.json',
      method: 'get',
      params: {
        ...data,
      },
    })
  },

  /**
   * 审批排产单-检查产品配方信息
   * */
  checkPrdInfo(prdId) {
    return request({
      url: '/prd/plan/checkPrdInfo.json',
      method: 'get',
      params: {
        prdId,
      },
    })
  },
  /**
   * ===============领料接收 =================
   * */

  /**
   * 领料接收-获取领料单详情
   * */
  getMatInPrdReq(prdReqId) {
    return request({
      url: '/prd/mat/in/getPrdReq.json',
      method: 'get',
      params: {
        prdReqId,
      },
    })
  },
  /**
   * ===============投资领用 =================
   * */

  /**
   * 投资领用-获取领料单详情
   * */
  getByPrdMatOutId(prdMatOutId) {
    return request({
      url: '/prd/mat/out/getByPrdMatOutId.json',
      method: 'get',
      params: {
        prdMatOutId,
      },
    })
  },
  /**
   * 投资领用-获取领料单详情
   * */
  getByMat(prdMatOutId) {
    return request({
      url: 'prd/mat/out/getByMat.json',
      method: 'get',
      params: {
        prdMatOutId,
      },
    })
  },
}

export default prdApi
