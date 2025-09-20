<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :base-search-model="condition"
          :get-action="$api.commonApi.getPage"
          action-url="/base/prd/getPrdPage.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/prd/deleteById.json"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          exists-advanced-search
          btn-search-float="fr"
        >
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
              :form-data="{ name: 'Prd' }"
              action="/import/importExcel.json"
              size="small"
              type="warning"
              @import-success="fetchData"
            ></import-button>
            <el-button class="ml10" type="primary" size="small" plain @click="exportDtlExcel">
              成品管理全明细导出
            </el-button>
          </template>
          <template #baseSearchForm="props">
            <el-col :span="6">
              <el-form-item label="产品编码:" label-width="120px">
                <el-input v-model="props.form.code" size="small" clearable placeholder="请输入产品编码" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="产品名称:" label-width="120px">
                <el-input v-model="props.form.name" size="small" clearable placeholder="请输入产品名称" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="品牌:" label-width="120px">
                <paging-select
                  v-model="props.form.secondCatId"
                  v-model:label="props.form.secondCatName"
                  placeholder="请选择"
                  :action="$api.base.baseApi.getCategorySelectList"
                  option-value-field="value"
                  option-label-field="label"
                  :show-pagination="false"
                  collapse-tags
                  :condition="{ level: '2' }"
                ></paging-select>
              </el-form-item>
            </el-col>
          </template>

          <template #advancedSearchForm="props">
            <el-col :span="6">
              <el-form-item label="价格结构:" label-width="120px">
                <el-select v-model="props.form.priceStruct" placeholder="请选择">
                  <el-option
                    v-for="item in codeStore.lists['PRICE_STRUCT']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="产品结构:" label-width="120px">
                <el-select v-model="props.form.prdStruct" placeholder="请选择">
                  <el-option
                    v-for="item in codeStore.lists['PRD_STRUCT']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="产品类型:" label-width="120px">
                <el-select v-model="props.form.prdType" placeholder="请选择">
                  <el-option
                    v-for="item in codeStore.lists['PRD_TYPE']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="状态:" label-width="120px">
                <el-select v-model="props.form.status" placeholder="请选择">
                  <el-option
                    v-for="item in codeStore.lists['IS_ACTIVE']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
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
              label="产品编码"
              width="120"
              prop="code"
              align="header-center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="产品名称"
              min-width="180"
              prop="name"
              align="header-center"
              show-overflow-tooltip
              sortable="custom"
            />
            <el-table-column label="规格" min-width="90" prop="specification" align="center" />
            <el-table-column label="品牌" min-width="90" prop="secondCatName" align="center" sortable="custom" />
            <el-table-column
              label="每托盘层数"
              width="115"
              prop="layers"
              align="center"
              header-align="center"
              sortable="custom"
            />
            <el-table-column
              label="每层件数"
              width="110"
              prop="piecesPerLayer"
              align="center"
              header-align="center"
              sortable="custom"
            />
            <el-table-column
              label="托盘容量"
              width="110"
              prop="trayCapacity"
              align="center"
              header-align="center"
              sortable="custom"
            >
              <template #default="scope">
                {{ parseInt(scope.row.layers) * parseInt(scope.row.piecesPerLayer) }}
              </template>
            </el-table-column>
            <el-table-column label="价格结构" width="110px" prop="priceStruct" align="center" sortable="custom">
              <template #default="{ row, column }">
                {{ $filters.codeFormat(row[column.property], 'PRICE_STRUCT') }}
              </template>
            </el-table-column>
            <el-table-column label="产品类型" width="110px" prop="prdType" align="center" sortable="custom">
              <template #default="{ row, column }">
                {{ $filters.codeFormat(row[column.property], 'PRD_TYPE') }}
              </template>
            </el-table-column>
            <el-table-column label="产品结构" width="110px" prop="prdStruct" align="center" sortable="custom">
              <template #default="{ row, column }">
                {{ $filters.codeFormat(row[column.property], 'PRD_STRUCT') }}
              </template>
            </el-table-column>
            <el-table-column label="生产线结构" width="120px" prop="lineStruct" align="center" sortable="custom">
              <template #default="{ row, column }">
                {{ $filters.codeFormat(row[column.property], 'LINE_STRUCT') }}
              </template>
            </el-table-column>
            <el-table-column label="更新时间" prop="updateTs" width="160px" align="center" sortable="custom">
              <template #default="{ row }">
                {{ $filters.dateFormat(row.updateTs || row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
              </template>
            </el-table-column>
            <el-table-column
              label="操作人"
              prop="coalesce(update_user_name,create_user_name)"
              width="100"
              align="center"
              header-align="center"
              sortable="custom"
              show-overflow-tooltip
              :sort-by="['coalesce(update_user_name,create_user_name)']"
            >
              <template #default="{ row }">{{ row.updateUserName || row.createUserName }}</template>
            </el-table-column>
          </template>
        </table-comb>
      </div>
    </d2-container>
    <PrdForm v-if="showForm" ref="formRef" @save-success="onSaveSuccess" />
  </div>
</template>
<script>
export default {
  name: 'PrdManage',
}
</script>
<script setup>
import PrdForm from './prdForm.vue'

const { checkPermission } = usePermission()
const route = useRoute()

const condition = reactive({
  code: '',
  name: '',
  prdStruct: '',
  prdType: '',
  priceStruct: '',
  secondCatId: '',
  secondCatName: '',
  status: '',
})

const { formRef, tableRef, title, remove, onSaveSuccess, fetchData } = useBasePage()
const showForm = ref(false)
onMounted(async () => {
  if (route.query.thirdCatId) {
    await nextTick(() => {
      goAdd()
    })
  }
})

function downloadTemp() {
  $api.commonApi.download('/template/import/prdImport.xls', { name: title.value + '导入模板.xls' })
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

async function exportDtlExcel() {
  await $api.commonApi.exportExcelByPrintTemp('成品管理全明细导出', tableRef.value.searchModel)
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
/* provide('getLevel1Options', () => level1Options)*/
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
