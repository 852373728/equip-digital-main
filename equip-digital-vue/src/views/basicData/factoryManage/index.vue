<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/base/factory/getFactoryPage.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/factory/deleteById.json"
          :base-search-model="condition"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          :exists-advanced-search="false"
        >
          <!--基础查询-->
          <template #baseSearchForm="props: any">
            <el-col :span="8">
              <el-form-item label="工厂编号:">
                <el-input v-model="props.form.code" size="small" clearable placeholder="请输入工厂编号" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="工厂名称:">
                <el-input v-model="props.form.factoryName" size="small" clearable placeholder="请输入工厂名称" />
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
              align="center"
              width="120"
            >
              <template #default="scope">
                <el-button
                  v-show="!scope.row.editMode"
                  v-permission="[Constants.PERMISSION.EDIT]"
                  type="primary"
                  text
                  size="small"
                  @click="edit(scope.row.id)"
                >
                  编辑
                </el-button>
                <el-button
                  v-show="!scope.row.editMode"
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
              label="排序"
              prop="seqNo"
              align="center"
              min-width="100"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂编号"
              prop="code"
              header-align="center"
              align="center"
              min-width="150"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂名称"
              min-width="200"
              prop="factoryName"
              header-align="center"
              align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂负责人"
              min-width="150"
              prop="responseUserName"
              header-align="center"
              align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂地址"
              min-width="250"
              prop="address"
              header-align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂仓库数"
              prop="whCount"
              header-align="center"
              align="center"
              min-width="120"
              data-type="1"
            >
              <template #default="scope">
                {{ scope.row[scope.column.property] }}
              </template>
            </el-table-column>
            <el-table-column
              label="备注"
              min-width="300"
              prop="remark"
              header-align="center"
              show-overflow-tooltip
              data-type="1"
            />
          </template>
        </table-comb>
      </div>
    </d2-container>
    <FactoryForm v-if="showForm" ref="formRef" @save-success="onSaveSuccess" />
  </div>
</template>

<script lang="ts">
export default {
  name: 'FactoryManage',
}
</script>
<script setup lang="ts">
import FactoryForm from './factoryForm.vue'

const { checkPermission } = usePermission()

const { formRef, tableRef, title, remove, onSaveSuccess } = useBasePage()
const condition = reactive({
  code: '',
  factoryName: '',
})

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

<style rel="stylesheet/scss" lang="scss" scoped>
.pagination {
  padding: 32px 16px;
  background: #fff;
}
</style>
