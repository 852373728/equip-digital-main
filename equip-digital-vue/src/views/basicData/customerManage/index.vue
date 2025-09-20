<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :base-search-model="condition"
          :get-action="$api.commonApi.getPage"
          action-url="/base/customer/getCustomerPage.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/customer/deleteById.json"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          :exists-advanced-search="false"
          btn-search-float="fr"
        >
          <template #baseSearchForm="props">
            <el-col :span="8">
              <el-form-item label="客户编码:" label-width="120px">
                <el-input v-model="props.form.code" size="small" clearable placeholder="请输入客户编码" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="客户名称:" label-width="120px">
                <el-input v-model="props.form.name" size="small" clearable placeholder="请输入客户名称" />
              </el-form-item>
            </el-col>
          </template>
          <!--控制按钮-->
          <template #controlsLeft>
            <el-button v-permission="[Constants.PERMISSION.EDIT]" type="success" size="small" icon="plus" @click="add">
              新增
            </el-button>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column
              v-if="checkPermission([Constants.PERMISSION.EDIT, Constants.PERMISSION.DEL])"
              label="操作"
              fixed="left"
              width="150px"
              align="center"
            >
              <template #default="scope">
                <el-button
                  v-permission="[Constants.PERMISSION.EDIT]"
                  type="primary"
                  text
                  size="small"
                  @click="edit(scope.row.id)"
                >
                  编辑
                </el-button>
                <el-button
                  v-permission="[Constants.PERMISSION.DEL]"
                  type="danger"
                  text
                  size="small"
                  @click="remove(scope.row.id)"
                >
                  删除
                </el-button>
              </template>
            </el-table-column>
            <el-table-column
              label="客户编码"
              min-width="120"
              prop="code"
              align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column label="客户名称" min-width="120" prop="name" align="center" show-overflow-tooltip />
            <el-table-column label="联系人" min-width="120" prop="contactName" align="center" show-overflow-tooltip />
            <el-table-column label="联系方式" min-width="120" prop="contactPhone" align="center" />
            <el-table-column
              label="客户地址"
              min-width="200"
              prop="address"
              header-align="center"
              show-overflow-tooltip
            />
            <el-table-column
              label="客户户头"
              min-width="200"
              prop="account"
              header-align="center"
              show-overflow-tooltip
            />
            <el-table-column label="成交订单数" min-width="100" prop="dealCount" header-align="center" align="center" />
          </template>
        </table-comb>
      </div>
    </d2-container>
    <CustomerForm v-if="showForm" ref="formRef" @save-success="onSaveSuccess" />
  </div>
</template>
<script>
export default {
  name: 'CustomerManage',
}
</script>
<script setup>
import CustomerForm from './customerForm.vue'

const { checkPermission } = usePermission()

const condition = reactive({
  code: '',
  name: '',
})

const { formRef, tableRef, title, remove, onSaveSuccess } = useBasePage()

const showForm = ref(false)
function add() {
  showForm.value = false
  setTimeout(() => {
    showForm.value = true
    nextTick(() => {
      formRef.value.open(null, Constants.formFlag.ADD)
    })
  }, 100)
}
function edit(id) {
  showForm.value = false
  setTimeout(() => {
    showForm.value = true
    nextTick(() => {
      formRef.value.open(id, Constants.formFlag.EDIT)
    })
  }, 100)
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
