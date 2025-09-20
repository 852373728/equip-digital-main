<template>
  <d2-container>
    <div class="app-container">
      <table-comb
        ref="tableRef"
        :name="title"
        :get-action="$api.commonApi.postPageList"
        action-url="/base/prdMat/getExistsFactoryList.json"
        :remove-action="$api.commonApi.remove"
        remove-action-url="/base/prdMat/deleteById.json"
        :base-search-model="condition"
        :format-data="formatData"
        show-search-form
        show-controls
        show-default-controls-right
        auto-fetch
        :exists-advanced-search="false"
        :show-pagination="false"
      >
        <!--基础查询-->
        <template #baseSearchForm="{ form: formSearchModel }">
          <el-col :span="6">
            <el-form-item label="成品名称:" label-width="100px">
              <el-input v-model="formSearchModel.prdName" size="small" clearable placeholder="请输入" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="物料名称:" label-width="100px">
              <el-input v-model="formSearchModel.matName" size="small" clearable placeholder="请输入" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="工厂:" label-width="100px">
              <el-select
                v-model="formSearchModel.factoryId"
                placeholder="请选择"
                filterable
                clearable
                auto-complete="off"
                style="width: 100%"
              >
                <el-option
                  v-for="item in allFactoryList"
                  :key="item.factoryId"
                  :label="item.factoryName"
                  :value="item.factoryId"
                />
              </el-select>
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
                @click="edit(scope.row)"
              >
                编辑
              </el-button>
              <el-button
                v-show="!scope.row.editMode"
                v-permission="[Constants.PERMISSION.DEL]"
                type="danger"
                text
                size="small"
                @click="remove(scope.row)"
              >
                删除
              </el-button>
              <el-button v-show="scope.row.editMode" type="primary" text size="small" @click="save(scope.row)">
                保存
              </el-button>
              <el-button v-show="scope.row.editMode" type="primary" text size="small" @click="cancel(scope.row)">
                取消
              </el-button>
            </template>
          </el-table-column>
          <el-table-column label="成品名称" prop="prdId" align="center" min-width="150" data-type="1" sortable="custom">
            <template #default="scope">
              <editable-item
                :editable="scope.row.editMode"
                :prop="`tableData.${scope.$index}.${scope.column.property}`"
                :rules="rules[scope.column.property]"
              >
                <template #default>
                  <paging-select
                    v-model="scope.row[scope.column.property]"
                    v-model:label="scope.row.prdName"
                    placeholder="请选择"
                    action-url="/base/prd/getPrdPage.json"
                    option-value-field="id"
                    option-label-field="name"
                  >
                    <template #optionContent="{ item }">
                      {{ item.name }}
                    </template>
                  </paging-select>
                </template>
                <template #content>
                  {{ scope.row.prdName }}
                </template>
              </editable-item>
            </template>
          </el-table-column>
          <el-table-column label="物料名称" prop="matId" align="center" min-width="150" data-type="1" sortable="custom">
            <template #default="scope">
              <editable-item
                :editable="scope.row.editMode"
                :prop="`tableData.${scope.$index}.${scope.column.property}`"
                :rules="rules[scope.column.property]"
              >
                <template #default>
                  <paging-select
                    v-model="scope.row[scope.column.property]"
                    v-model:label="scope.row.matName"
                    placeholder="请选择"
                    action-url="/base/mat/getMatPage.json"
                    option-value-field="id"
                    option-label-field="name"
                  >
                    <template #optionContent="{ item }">
                      {{ item.label }}
                      <label v-if="item.specification">({{ item.specification }})</label>
                    </template>
                  </paging-select>
                </template>
                <template #content>
                  {{ scope.row.matName }}
                </template>
              </editable-item>
            </template>
          </el-table-column>
          <el-table-column label="工厂名称" prop="factoryId" header-align="center" min-width="300" sortable="custom">
            <template #default="scope">
              <editable-item
                :editable="scope.row.editMode"
                :prop="`tableData.${scope.$index}.${scope.column.property}`"
                :rules="rules[scope.column.property]"
              >
                <template #default>
                  <el-select
                    v-model="scope.row[scope.column.property]"
                    placeholder="请选择"
                    filterable
                    clearable
                    auto-complete="off"
                    style="width: 100%"
                    @change="factoryIdChange($event, scope.row)"
                  >
                    <el-option
                      v-for="item in allFactoryList"
                      :key="item.factoryId"
                      :label="item.factoryName"
                      :value="item.factoryId"
                    />
                  </el-select>
                </template>
                <template #content>
                  {{ scope.row.factoryName }}
                </template>
              </editable-item>
            </template>
          </el-table-column>
          <el-table-column label="操作人" prop="opRealName" align="center" min-width="100" sortable="custom" />
          <el-table-column label="操作时间" prop="updateTs" width="180px" align="center" sortable="custom">
            <template #default="{ row }">
              {{ $filters.dateFormat(row.updateTs || row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
            </template>
          </el-table-column>
        </template>
      </table-comb>
    </div>
  </d2-container>
</template>

<script>
export default {
  name: 'PrdMatExistsFactory',
}
</script>
<script setup>
const { checkPermission } = usePermission()

const defaultRowData = {
  factoryId: '',
  factoryName: 0,
  id: '',
  matCalculateCapacity: '',
  matId: '',
  matLayers: '',
  matName: '',
  prdId: '',
  prdName: '',
}
function getSaveData(rowData) {
  const vo = Object.assign(
    {},
    {
      ...rowData,
    },
  )
  Object.keys(vo).map((key) => {
    if (_.includes(['createTs', 'createUserId', 'updateTs', 'updateUserId', 'opRealName'], key)) {
      delete vo[key]
    }
  })
  return [rowData]
}

function getSaveListData() {
  const list = _.cloneDeep(tableData.value).filter((rowData) => rowData.editMode === true)
  _.map(list, (item) => {
    Object.keys(item).map((key) => {
      if (_.includes(['createTs', 'createUserId', 'updateTs', 'updateUserId', 'opRealName'], key)) {
        delete item[key]
      }
    })
  })
  return list
}
const saveBeforeValidate = (rowData) => {
  console.log('tableData.value', tableData.value)
  const list = tableData.value.filter((item, index, selfArr) => {
    const idx =
      selfArr.findIndex((x) => {
        return x.prdId === item.prdId && x.matId === item.matId && x.factoryId === item.factoryId
      }) === index
    return idx
  })
  if (list.length !== tableData.value.length) {
    $utils.messageUtils.onceMessage({
      message: '相同的 成品名称、物料名称、工厂名称 只能有一条！',
      type: 'error',
    })
    return false
  }
  return true
}
const saveListBeforeValidate = () => {
  const list = tableData.value.filter((item, index, selfArr) => {
    const idx =
      selfArr.findIndex((x) => {
        return x.prdId === item.prdId && x.matId === item.matId && x.factoryId === item.factoryId
      }) === index
    return idx
  })
  if (list.length !== tableData.value.length) {
    $utils.messageUtils.onceMessage({
      message: '相同的 成品名称、物料名称、工厂名称 只能有一条！',
      type: 'error',
    })
    return false
  }
  return true
}
const { tableRef, title, formatData, add, edit, save, remove, cancel, tableData } = useBaseEditPage({
  defaultRowData,
  getSaveData,
  getSaveListData,
  saveAction: $api.base.baseApi.batchSavePrdMat,
  saveBeforeValidate,
  saveListAction: $api.base.baseApi.batchSavePrdMat,
  saveListBeforeValidate,
})

const condition = reactive({
  factoryId: '',
  matName: '',
  prdName: '',
})
const allFactoryList = ref([])
const rules = reactive({
  factoryId: [{ message: '请选择', required: true, trigger: ['blur', 'change'] }],
  matId: [{ message: '请选择', required: true, trigger: ['blur', 'change'] }],
  prdId: [{ message: '请选择', required: true, trigger: ['blur', 'change'] }],
})
onMounted(() => {
  nextTick(async () => {
    const list = await $api.base.baseApi.getFactoryCombo()
    allFactoryList.value = []
    _.map(list, (item) => {
      if (item.subFactory === Constants.NO || $utils.isEmpty(item.subFactory)) {
        allFactoryList.value.push({
          factoryId: item.id,
          factoryName: item.factoryName,
        })
      } else {
        _.map(item.subFactoryList, (item2) => {
          allFactoryList.value.push({
            factoryId: item2.subFactoryCode,
            factoryName: item2.subFactoryName,
          })
        })
      }
    })
    console.log('allFactoryList.value', allFactoryList.value)
  })
})
function factoryIdChange(val, rowData) {
  console.log('val', val)
  Object.assign(rowData, { factoryName: val.factoryName })
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.pagination {
  padding: 32px 16px;
  background: #fff;
}
</style>
