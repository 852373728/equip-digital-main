import { defineStore } from 'pinia'

const useCustomStore = defineStore('custom', {
  /** *
   *类似于组件的 data数据的 ,用来存储全局状态的
   * 1、必须是箭头函数
   */
  state: () => {
    return {
      budgetYear: '',
      applyBatchNo: ''
    }
  },

  /** *
   *封装处理数据的函数（业务逻辑)：修改数据
   */
  actions: {
    async fetchBudgetYear() {
      const budgetYear = await $api.budget.budgetApi.getBudgetYear()
      this.$patch((state) => (state.budgetYear = budgetYear))
    },

    async fetchBatchNo() {
      const applyBatchNo = await $api.project.projectApi.getCurrentBatchNo(Code.PROJECT_BATCH_TYPE._1)
      this.$patch((state) => (state.budgetYear = applyBatchNo))
    }
  }
})

export default useCustomStore
