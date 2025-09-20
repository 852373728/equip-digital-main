<template>
  <FormWrapper ref="formWrapper" :title="title" :loading="loading" @after-back="afterBack">
    <template #container>
      <el-form
        ref="formRef"
        :model="model"
        :rules="rules"
        label-width="120px"
        label-position="right"
        style="padding: 30px"
      >
        <el-row>
          <el-col :span="24">
            <editable-item
              :editable="editable"
              :model="model"
              label="名称"
              prop="name"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input v-model="model[prop]" minlength="1" />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="24">
            <editable-item
              :editable="editable"
              :model="model"
              label="参数"
              prop="parameters"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input
                  v-model="model[prop]"
                  minlength="1"
                  :rows="5"
                  type="textarea"
                  maxlength="250"
                  :autosize="{ minRows: 3, maxRows: 5 }"
                  show-word-limit
                />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="24">
            <editable-item
              :editable="editable"
              :model="model"
              label="模板"
              prop="template"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input
                  v-model="model[prop]"
                  minlength="1"
                  :rows="5"
                  type="textarea"
                  maxlength="30000"
                  :autosize="{ minRows: 8, maxRows: 15 }"
                  show-word-limit
                />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="24">
            <el-form-item prop="printDtlRelVOList" label="执行SQL列表">
              <template #default>
                <edit-table
                  v-model:data="model.printDtlRelVOList"
                  :form-ref="formRef"
                  :default-row-data="defaultRowData"
                  :editable="editable"
                  directly-delete
                >
                  <template #tableColumns="{ getRowIndex }">
                    <el-table-column label="sql" prop="printDtlId" min-width="150" align="center">
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          v-model:label="scope.row.name"
                          placeholder="请选择"
                          action-url="/base/print/getPrintDtlPage.json"
                          option-value-field="id"
                          option-label-field="name"
                          editable-component="paging-select"
                          show-input
                          :prop="`printDtlRelVOList.${scope.$index}.${scope.column.property}`"
                          :rules="baseFormRules.select"
                          tool-tip-content=""
                          show-overflow-tooltip
                          :editable="editable"
                          @change="nameChange($event, scope.row)"
                          @cur-select-item="curSelectItem"
                        >
                          <template #content>
                            <div class="ellipsis">{{ [scope.column.property] }}</div>
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                    <el-table-column
                      prop="parameterName"
                      label="返回参数"
                      min-width="120"
                      align="center"
                      show-overflow-tooltip
                    >
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          show-input
                          :prop="`printDtlRelVOList.${getRowIndex(scope.row)}.${scope.column.property}`"
                          size="small"
                          :editable="false"
                        >
                          <template #content>
                            <div class="ellipsis">{{ scope.row[scope.column.property] }}</div>
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                    <el-table-column prop="type" label="类型" width="80" align="center">
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          show-input
                          :prop="`printDtlRelVOList.${getRowIndex(scope.row)}.${scope.column.property}`"
                          size="small"
                          :editable="false"
                        >
                          <template #content>
                            {{ $filters.codeFormat(scope.row[scope.column.property], 'PRINT_DTL_TYPE') }}
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                    <el-table-column prop="parameters" label="参数" min-width="120" align="center">
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          show-input
                          :prop="`printDtlRelVOList.${getRowIndex(scope.row)}.${scope.column.property}`"
                          size="small"
                          :editable="false"
                        >
                          <template #content>
                            {{ scope.row[scope.column.property] }}
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                    <el-table-column label="字段和排序" prop="columns" min-width="250" align="center">
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          show-input
                          :editable="editable"
                          show-overflow-tooltip
                          :prop="`printDtlRelVOList.${scope.$index}.${scope.column.property}`"
                          :rules="scope.row.columnsRules ? baseFormRules.input : null"
                          tool-tip-content=""
                          minlength="1"
                        >
                          <template #content>
                            <div class="ellipsis">
                              {{ [scope.column.property] }}
                            </div>
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                    <el-table-column label="脚本" prop="script" min-width="300" align="center">
                      <template #default="scope">
                        <editable-cell
                          v-model="scope.row[scope.column.property]"
                          show-input
                          :editable="editable"
                          show-overflow-tooltip
                          :prop="`printDtlRelVOList.${scope.$index}.${scope.column.property}`"
                          tool-tip-content=""
                          minlength="1"
                          :rows="5"
                          type="textarea"
                          :autosize="{ minRows: 3, maxRows: 10 }"
                          show-word-limit
                        >
                          <template #content>
                            <div class="ellipsis">
                              {{ scope.row[scope.column.property] }}
                            </div>
                          </template>
                        </editable-cell>
                      </template>
                    </el-table-column>
                  </template>
                </edit-table>
              </template>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </template>
    <template #footer>
      <el-button type="primary" @click="save">保存</el-button>
      <el-button @click="back">关闭</el-button>
    </template>
  </FormWrapper>
</template>
<script lang="ts">
import { baseEmits } from '@/hooks/useBaseForm'

const emits = baseEmits
</script>
<script setup lang="ts">
const emit = defineEmits(emits)

const defaultFormData = {
  code: '',
  codeName: '',
  id: '',
  parameters: '',
  printDtlRelVOList: [],
  template: '',
}
const defaultRowData = {
  columns: '',
  columnsRules: false,
  name: '',
  parameterName: '',
  parameters: '',
  printDtlId: '',
  rowNo: 0,
  script: '',
  type: '',
}
const options = {
  afterLoadData,
  afterOpen,
  afterValidate,
  defaultFormData,
  getAction: $api.base.baseApi.printFindById,
  saveAction: $api.base.baseApi.saveBasePrint,
}

const { formWrapper, formRef, model, loading, save, open, back, afterBack } = useBaseForm(options, emit)

const editable = ref(true)

const { baseFormRules } = useValidator(formRef, model)
const rules = reactive({})
const props = defineProps({
  title: {
    default: '',
    type: String,
  },
})
const { title } = toRefs(props)

watch(
  () => model.printDtlRelVOList,
  (newValue, oldValue) => {
    let list = []
    if (newValue) {
      _.map(newValue, (item) => {
        item.columnsRules = _.includes([Code.PRINT_DTL_TYPE._2, Code.PRINT_DTL_TYPE._3], item.type)
      })
      list = newValue.filter((rowData) => rowData.rowState !== Constants.rowState.DELETED)
    }
    return [list]
  },
  { deep: true },
)
function afterOpen(id, formFlag) {
  if (formFlag === Constants.formFlag.VIEW) {
    editable.value = false
  } else {
    editable.value = true
  }
  if (_.isEmpty(id)) {
    model.printDtlRelVOList = []
  }
}
async function afterLoadData(id) {
  model.printDtlRelVOList = []
  if (id) {
    const res = await $api.base.baseApi.getPrintDtlList(id)
    res.forEach((item) => {
      model.printDtlRelVOList.push({
        columns: item.columns,
        columnsRules: _.includes([Code.PRINT_DTL_TYPE._2, Code.PRINT_DTL_TYPE._3], item.type),
        name: item.name,
        parameterName: item.parameterName,
        parameters: item.parameters,
        printDtlId: item.id,
        rowNo: 0,
        type: item.type,
      })
    })
  }
}
function curSelectItem(item) {
  return item
}
function nameChange(val, rowData) {
  rowData.printDtlId = val.id
  rowData.name = val.name
  rowData.parameterName = val.parameterName
  rowData.type = val.type
  rowData.parameters = val.parameters
  rowData.columnsRules = _.includes([Code.PRINT_DTL_TYPE._2, Code.PRINT_DTL_TYPE._3], val.type)
}
function afterValidate() {
  const nameList = model.printDtlRelVOList.map((item) => {
    return item.name
  })
  if (new Set(nameList).size !== nameList.length) {
    $utils.messageUtils.onceMessage({
      message: '执行SQL列表不能重复！',
      type: 'warning',
    })
    return false
  }
}
onMounted(async () => {})

defineExpose({ open })
</script>
<style scoped></style>
