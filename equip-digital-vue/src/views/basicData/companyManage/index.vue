<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/companyManage/page.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/companyManage/delAndFilEById.json"
          show-search-form
          show-controls
          show-default-controls-right
          :auto-fetch="true"
          row-key="id"
          :exists-advanced-search="false"
          :base-search-model="condition"
          :btn-width-base-factor="18"
          >
          <template #baseSearchForm="{ form: searchModel }">
            <el-col :span="6">
              <el-form-item label="名称:">
                <el-input v-model="searchModel.name" size="small" clearable placeholder="请输入" />
              </el-form-item>
            </el-col>
          </template>

          <template #advancedSearchForm="props">

          </template>
          <!--控制按钮-->
          <template #controlsLeft>
            <el-button type="success" icon="plus" @click="add">新增</el-button>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column label="操作" fixed="left" width="110px" align="center">
              <template #default="scope">
                <el-button
                  type="primary"
                  text
                  size="small"
                  @click="edit(scope.row.id)"
                >
                  编辑
                </el-button>
                <el-button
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
              label="名称"
              min-width="200"
              prop="name"
              align="center"
              show-overflow-tooltip
            />
            <el-table-column
              label="税号"
              min-width="150"
              prop="taxpayerIdentityNumber"
              align="center"
              show-overflow-tooltip
            />
            <el-table-column
              label="电话"
              min-width="100"
              prop="phone"
              align="center"
              show-overflow-tooltip
            />
            <el-table-column
              label="地址"
              min-width="200"
              prop="address"
              align="center"
              show-overflow-tooltip
            />
            <el-table-column
              label="默认地址"
              min-width="150"
              prop="isDefault"
              align="center"
              show-overflow-tooltip
            >
              <template #default="scope">
                {{scope.row.isDefault?'是':'否'}}
              </template>
            </el-table-column>
            <el-table-column
              label="创建时间"
              min-width="150"
              align="center"
              show-overflow-tooltip>
              <template #default="scope">
                {{$filters.dateFormat(scope.row.createTs)}}
              </template>
            </el-table-column>
          </template>
        </table-comb>
      </div>
    </d2-container>
    <indexForm ref="formRef" @save-success="onSaveSuccess" />

  </div>
</template>
<script>
export default {
  name: 'CompanyManage',
}
</script>
<script setup>
const store = useStore()

import indexForm from './indexForm.vue'
const codeStore = useCodeStore()
const condition = reactive({
  state:'',
  createTsRange: []
})

const { formRef, tableRef, title, add, edit, remove, onSaveSuccess, fetchData } = useBasePage()

const defaultTime = [new Date(2000, 1, 1, 0, 0, 0), new Date(2000, 2, 1, 23, 59, 59)]
async function view(id) {
  await formRef?.value.open(id, Constants.formFlag.VIEW)
}

</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
