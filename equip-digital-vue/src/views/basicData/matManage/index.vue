<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :base-search-model="condition"
          :get-action="$api.commonApi.getPage"
          action-url="/base/mat/getMatPage.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/mat/deleteById.json"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          exists-advanced-search
          btn-search-float="fr"
        >
          <template #baseSearchForm="props">
            <el-col :span="8">
              <el-form-item label="物料编码:" label-width="120px">
                <el-input v-model="props.form.code" size="small" clearable placeholder="请输入物料编码" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="物料名称:" label-width="120px">
                <el-input v-model="props.form.name" size="small" clearable placeholder="请输入物料名称" />
              </el-form-item>
            </el-col>
          </template>

          <template #advancedSearchForm="props">
            <el-col :span="8">
              <el-form-item label="一级品类名称:" label-width="120px">
                <el-select
                  v-model="props.form.firstCatId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                  @change="onLevel1SearchChange"
                >
                  <el-option v-for="item in level1Options" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="二级品类名称:" label-width="120px">
                <el-select
                  v-model="props.form.secondCatId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                  @change="onLevel2SearchChange"
                  @click="onLevel2SearchClick"
                >
                  <el-option v-for="item in level2Options" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="三级品类名称:" label-width="120px">
                <el-select
                  v-model="props.form.thirdCatId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                  @click="onLevel3SearchClick"
                >
                  <el-option v-for="item in level3Options" :key="item.id" :label="item.name" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
          </template>
          <!--控制按钮-->
          <template #controlsLeft>
            <el-button
              v-permission="[Constants.PERMISSION.EDIT]"
              class="vt"
              type="success"
              size="small"
              icon="plus"
              @click="add"
            >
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
              :form-data="{ name: 'Mat' }"
              action="/import/importExcel.json"
              size="small"
              type="warning"
              @import-success="fetchData"
            ></import-button>
            <el-button class="ml10" type="primary" size="small" plain @click="exportDtlExcel">
              物料管理全明细导出
            </el-button>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column label="操作" fixed="left" width="100px" align="center">
              <template #default="scope">
                <el-button type="primary" text size="small" @click="edit(scope.row.id)">
                  {{ checkPermission([Constants.PERMISSION.EDIT]) ? '编辑' : '查看' }}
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
              label="物料编码"
              min-width="120"
              prop="code"
              header-align="center"
              show-overflow-tooltip
              data-type="1"
              fixed="left"
            />
            <el-table-column
              label="物料名称"
              min-width="180"
              prop="name"
              header-align="center"
              show-overflow-tooltip
              sortable="custom"
            />
            <el-table-column label="包装单位" min-width="110" prop="unit" align="center" sortable="custom" />
            <el-table-column label="规格" min-width="80" prop="specification" align="center" header-align="center" />
            <el-table-column
              label="计量数量"
              min-width="80"
              prop="calculateCapacity"
              align="center"
              header-align="center"
            >
              <template #default="scope">
                {{ scope.row[scope.column.property] || 0 }}
              </template>
            </el-table-column>
            <el-table-column label="计量单位" min-width="110" prop="calculateUnit" align="center" sortable="custom" />
            <el-table-column label="型号" min-width="120" prop="model" align="center" />
            <el-table-column
              label="折算后数量"
              min-width="100"
              prop="unifiedCapacity"
              align="center"
              header-align="center"
            >
              <template #default="scope">
                {{ scope.row[scope.column.property] || 0 }}
              </template>
            </el-table-column>
            <el-table-column label="折算后单位" min-width="120" prop="unifiedUnit" align="center" sortable="custom" />
            <el-table-column
              label="一级品类"
              min-width="120"
              prop="firstCatName"
              header-align="center"
              align="center"
              show-overflow-tooltip
              sortable="custom"
            />
            <el-table-column
              label="二级品类"
              min-width="120"
              prop="secondCatName"
              header-align="center"
              align="center"
              show-overflow-tooltip
              sortable="custom"
            />
            <el-table-column
              label="三级品类"
              min-width="120"
              prop="thirdCatName"
              header-align="center"
              align="center"
              show-overflow-tooltip
              sortable="custom"
            />
            <el-table-column label="托盘大小" min-width="110" prop="packagingSize" align="center" sortable="custom">
              <template #default="scope">{{ scope.row.packagingLength }}m*{{ scope.row.packagingWidth }}m</template>
            </el-table-column>
            <el-table-column
              label="每托盘层数"
              min-width="120"
              prop="layers"
              align="center"
              header-align="center"
              sortable="custom"
            />
            <el-table-column
              label="每层件数"
              min-width="110"
              prop="piecesPerLayer"
              align="center"
              header-align="center"
              sortable="custom"
            />
            <el-table-column label="更新时间" prop="updateTs" width="180px" align="center" sortable="custom">
              <template #default="{ row }">
                {{ $filters.dateFormat(row.updateTs || row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
              </template>
            </el-table-column>
            <el-table-column
              label="操作人"
              width="100"
              align="center"
              header-align="center"
              sortable="custom"
              prop="updateUserName"
            >
              <template #default="{ row }">{{ row.updateUserName || row.createUserName }}</template>
            </el-table-column>
          </template>
        </table-comb>
      </div>
    </d2-container>
    <MatForm v-if="showForm" ref="formRef" @save-success="onSaveSuccess" />
  </div>
</template>
<script>
export default {
  name: 'MatManage',
}
</script>
<script setup>
import MatForm from './matForm.vue'

const route = useRoute()
const { checkPermission } = usePermission()

const condition = reactive({
  code: '',
  firstCatId: '',
  name: '',
  secondCatId: '',
  thirdCatId: '',
})

const { formRef, tableRef, title, remove, onSaveSuccess, fetchData } = useBasePage()
const level1Options = ref([])
const level2Options = ref([])
const level3Options = ref([])
const showForm = ref(false)
onMounted(async () => {
  await loadLevelOptions({ level: '1', parentId: null })
  if (route.query.thirdCatId) {
    await nextTick(() => {
      goAdd()
    })
  }
})
async function loadLevelOptions(obj) {
  const vo = { level: obj.level, parentId: obj.parentId }
  const res = await $api.base.baseApi.getCategoryList(vo)
  if (obj.level === '1') {
    level1Options.value = res
  } else if (obj.level === '2') {
    level2Options.value = res
  } else if (obj.level === '3') {
    level3Options.value = res
  }
}
function onLevel1SearchChange() {
  tableRef.value.searchModel.secondCatId = ''
  tableRef.value.searchModel.thirdCatId = ''
  level2Options.value = []
  level3Options.value = []
}

function onLevel2SearchChange() {
  tableRef.value.searchModel.thirdCatId = ''
  level3Options.value = []
}
async function onLevel2SearchClick() {
  if (_.isEmpty(tableRef.value.searchModel.firstCatId)) {
    level2Options.value = []
    level3Options.value = []
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  const vo = { level: '2', parentId: tableRef.value.searchModel.firstCatId }
  await loadLevelOptions(vo)
}

async function onLevel3SearchClick() {
  if (_.isEmpty(tableRef.value.searchModel.firstCatId)) {
    level2Options.value = []
    level3Options.value = []
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  if (_.isEmpty(tableRef.value.searchModel.secondCatId)) {
    level3Options.value = []
    return $utils.messageUtils.onceMessage({
      message: '二级品类不能为空！',
      type: 'warning',
    })
  }
  const vo = { level: '3', parentId: tableRef.value.searchModel.secondCatId }
  await loadLevelOptions(vo)
}

function downloadTemp() {
  $api.commonApi.download('/template/import/matImport.xls', { name: title.value + '导入模板.xls' })
}
function goAdd() {
  showForm.value = false
  setTimeout(() => {
    showForm.value = true
    nextTick(() => {
      formRef.value.open(null, Constants.formFlag.ADD, 'route')
    })
  }, 100)
}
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
async function exportDtlExcel() {
  await $api.commonApi.exportExcelByPrintTemp('物料管理全明细导出', tableRef.value.searchModel)
}

provide('getLevel1Options', () => level1Options.value)
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
