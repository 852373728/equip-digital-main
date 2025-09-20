<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/base/category/getLevel3Page.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/category/deleteById.json"
          :base-search-model="condition"
          :format-data="formatData"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          :exists-advanced-search="false"
          @after-fetch-data="afterFetchData"
        >
          <!--基础查询-->
          <template #baseSearchForm="scope">
            <el-col :span="6">
              <el-form-item label="一级品类名称:" label-width="120px">
                <el-select
                  v-model="scope.form.parentParentId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                  @change="onLevel1SearchChange($event)"
                >
                  <el-option v-for="item in level1Options" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="二级品类名称:" label-width="120px">
                <el-select
                  v-model="scope.form.parentId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                  @click="onLevel2SearchClick()"
                >
                  <el-option v-for="item in level2SearchOptions" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="三级品类名称:" label-width="120px">
                <el-input v-model="scope.form.name" size="small" clearable placeholder="请输入" />
              </el-form-item>
            </el-col>
          </template>
          <!--控制按钮-->
          <template #controlsLeft>
            <el-button v-permission="[Constants.PERMISSION.EDIT]" type="success" size="small" icon="plus" @click="add">
              新增
            </el-button>
            <el-button
              v-permission="[Constants.PERMISSION.EDIT]"
              class="vt"
              type="primary"
              size="small"
              icon="download"
              @click="downloadTemp"
            >
              下载模板
            </el-button>
            <import-button
              v-permission="[Constants.PERMISSION.EDIT]"
              button-text="导入数据"
              :form-data="{ name: 'ThirdCategory' }"
              action="/import/importExcel.json"
              size="small"
              type="warning"
              @import-success="fetchData"
            ></import-button>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column
              v-if="checkPermission([Constants.PERMISSION.EDIT, Constants.PERMISSION.DEL])"
              label="操作"
              align="center"
              width="180"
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

                <el-button
                  v-show="scope.row.parentParentId === parentParentId"
                  type="primary"
                  text
                  size="small"
                  @click="goAddPage(scope.row, 'prd')"
                >
                  创建该成品
                </el-button>
                <el-button
                  v-show="scope.row.parentParentId !== parentParentId"
                  type="primary"
                  text
                  size="small"
                  @click="goAddPage(scope.row, 'mat')"
                >
                  创建该物料
                </el-button>
              </template>
            </el-table-column>
            <el-table-column
              label="一级品类名称"
              prop="parentParentId"
              header-align="center"
              align="center"
              min-width="150"
              sortable="custom"
            >
              <template #default="scope">
                <editable-cell
                  v-model="scope.row.parentParentObj"
                  editable-component="el-select"
                  :show-input="scope.row.editMode"
                  :prop="`tableData.${scope.$index}.${scope.column.property}`"
                  :rules="rules[scope.column.property]"
                  tool-tip-content=""
                  filterable
                  clearable
                  value-key="name"
                  @cell-click="onCellClick(scope.row)"
                  @change="onLevel1Change($event, scope.row)"
                >
                  <template #edit-component-slot>
                    <el-option v-for="item in level1Options" :key="item.id" :label="item.name" :value="item" />
                  </template>
                  <template #content>
                    <div class="ellipsis">{{ scope.row.parentParentName }}</div>
                  </template>
                </editable-cell>
              </template>
            </el-table-column>
            <el-table-column
              label="二级品类名称"
              prop="parentId"
              header-align="center"
              align="center"
              min-width="150"
              sortable="custom"
            >
              <template #default="scope">
                <editable-cell
                  v-model="scope.row.parentObj"
                  editable-component="el-select"
                  :show-input="scope.row.editMode"
                  :prop="`tableData.${scope.$index}.${scope.column.property}`"
                  :rules="rules[scope.column.property]"
                  tool-tip-content=""
                  filterable
                  clearable
                  value-key="label"
                  @cell-click="onLevel2Click(scope.row)"
                  @change="onLevel2Change($event, scope.row)"
                >
                  <template #edit-component-slot>
                    <el-option
                      v-for="item in scope.row.level2Options"
                      :key="item.id"
                      :label="item.name"
                      :value="item"
                    />
                  </template>
                  <template #content>
                    <div class="ellipsis">{{ scope.row.parentName }}</div>
                  </template>
                </editable-cell>
              </template>
            </el-table-column>
            <el-table-column
              label="三级品类名称"
              prop="name"
              header-align="center"
              align="center"
              min-width="150"
              sortable="custom"
            >
              <template #default="scope">
                <editable-cell
                  v-model="scope.row[scope.column.property]"
                  :show-input="scope.row.editMode"
                  :prop="`tableData.${scope.$index}.${scope.column.property}`"
                  :rules="rules[scope.column.property]"
                  tool-tip-content=""
                  minlength="1"
                  clearable
                  @cell-click="onCellClick(scope.row)"
                >
                  <template #content>
                    <span>{{ scope.row[scope.column.property] }}</span>
                  </template>
                </editable-cell>
              </template>
            </el-table-column>
            <el-table-column
              label="三级品类编码"
              prop="code"
              align="center"
              width="150"
              data-type="1"
              sortable="custom"
            >
              <template #default="scope">
                <editable-cell
                  v-model="scope.row[scope.column.property]"
                  :show-input="false"
                  :prop="`tableData.${scope.$index}.${scope.column.property}`"
                  tool-tip-content=""
                  minlength="1"
                  @cell-click="onCellClick(scope.row)"
                >
                  <template #content>
                    <span>{{ scope.row[scope.column.property] }}</span>
                  </template>
                </editable-cell>
              </template>
            </el-table-column>
            <el-table-column label="计量单位" prop="calculateUnit" align="center" width="150" data-type="1">
              <template #default="scope">
                <editable-item
                  v-model="scope.row[scope.column.property]"
                  :prop="`tableData.${scope.$index}.${scope.column.property}`"
                  size="small"
                  :editable="scope.row.editMode"
                  :rules="rules[scope.column.property]"
                >
                  <template #default>
                    <el-input v-model="scope.row[scope.column.property]"></el-input>
                  </template>
                  <template #content>
                    <div class="ellipsis">{{ scope.row[scope.column.property] }}</div>
                  </template>
                </editable-item>
              </template>
            </el-table-column>
            <el-table-column label="更新人" prop="opRealName" align="center" min-width="100" sortable="custom" />
            <el-table-column label="更新时间" prop="updateTs" width="180px" align="center" sortable="custom">
              <template #default="{ row }">
                {{ $filters.dateFormat(row.updateTs || row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
              </template>
            </el-table-column>
          </template>
        </table-comb>
      </div>
    </d2-container>
  </div>
</template>

<script>
export default {
  name: 'ThreeLevelManage',
}
</script>
<script setup>
const router = useRouter()
const codeStore = useCodeStore()

const { checkPermission } = usePermission()

const props = defineProps({
  level: {
    default: '3',
    type: String,
  },
})
const { level } = toRefs(props)

const defaultRowData = {
  code: '',
  delFlag: 0,
  id: '',
  level,
  level2Options: [],
  name: '',
  parentId: '',
  parentName: '',
  parentObj: { label: '', value: '' },
  parentParentId: '',
  parentParentName: '',
  parentParentObj: { id: '', name: '' },
}

const { tableRef, title, formatData, add, edit, save, remove, cancel, onCellClick, fetchData } = useBaseEditPage({
  defaultRowData,
  saveAction: $api.base.baseApi.saveBaseCategory,
  saveListAction: $api.base.baseApi.batchSaveBaseCategory,
})

const condition = reactive({
  name: '',
  parentId: '',
  parentParentId: '',
})
const parentParentId = computed(() => codeStore.lists['PRD_FIRST_CAT_ID'][0].value)

// const isCode = (rule, value, callback) => {
//   const num = /^[\d]{4}$/
//   if (!num.test(value)) {
//     callback(new Error('只能输入四位数字！'))
//   } else {
//     callback()
//   }
// }
const rules = reactive({
  calculateUnit: [{ message: '请输入', required: true, trigger: ['blur'] }],
  // code: [
  //   { required: false, message: '请输入', trigger: ['blur', 'change'] },
  //   { validator: isCode, trigger: ['blur', 'change'] }
  // ],
  name: [{ message: '请输入', required: true, trigger: ['blur', 'change'] }],
  parentId: [{ message: '请选择', required: true, trigger: ['blur', 'change'] }],
  parentParentId: [{ message: '请选择', required: true, trigger: ['blur', 'change'] }],
})
const level1Options = ref([])
const level2SearchOptions = ref([])

onMounted(async () => {
  await loadLevel1Options()
})

function afterFetchData(data) {
  data.forEach((item) => {
    item.parentParentObj = {
      id: item.parentParentId,
      name: item.parentParentName,
    }
    item.parentObj = {
      label: item.parentName,
      value: item.parentId,
    }
  })
}
async function loadLevel1Options() {
  const vo = { level: '1' }
  level1Options.value = await $api.base.baseApi.getCategoryList(vo)
}
async function loadLevel2Options(rowData) {
  const vo = { level: '2', parentId: rowData.parentParentId }
  const res = await $api.base.baseApi.getCategoryList(vo)
  res.forEach((item) => {
    item.value = item.id
    item.label = item.name
  })
  rowData.level2Options = res
}
async function onLevel1Change(val, rowData) {
  rowData.level2Options = []
  rowData.parentParentId = val.id
  rowData.parentParentName = val.name
  rowData.parentId = ''
  rowData.parentName = ''
  rowData.parentObj = { label: '', value: '' }
}

async function onLevel2Change(val, rowData) {
  rowData.parentId = val.id
  rowData.parentName = val.name
}
async function onLevel2Click(rowData) {
  if (_.isEmpty(rowData.parentParentId)) {
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  await loadLevel2Options(rowData)
}
function onLevel1SearchChange(val) {
  tableRef.value.searchModel.parentId = ''
  level2SearchOptions.value = []
}
async function onLevel2SearchClick() {
  if (_.isEmpty(tableRef.value.searchModel.parentParentId)) {
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  const vo = { level: '2', parentId: tableRef.value.searchModel.parentParentId }
  level2SearchOptions.value = await $api.base.baseApi.getCategoryList(vo)
}
function downloadTemp() {
  $api.commonApi.download('/template/import/thirdCategoryImport.xls', { name: '三级品类导入模板.xls' })
}
function goAddPage(rowData, flag) {
  console.log(rowData)
  const vo = {
    firstCatId: rowData.parentParentId,
    firstCatName: rowData.parentParentName,
    id: $utils.getTimestamp().toString(),
    secondCatId: rowData.parentId,
    secondCatName: rowData.parentName,
    thirdCatId: rowData.id,
    thirdCatName: rowData.name,
  }
  if (flag === 'mat') {
    vo.calculateUnit = rowData.calculateUnit
    router.push({ path: '/basicData/matManage', query: vo })
  } else {
    router.push({ path: '/basicData/prdManage', query: vo })
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.pagination {
  padding: 32px 16px;
  background: #fff;
}
</style>
