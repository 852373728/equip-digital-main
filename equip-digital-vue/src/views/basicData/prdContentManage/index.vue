<template>
  <d2-container>
    <div class="app-container">
      <table-comb
        ref="tableRef"
        :name="title"
        :base-search-model="condition"
        :get-action="$api.commonApi.getPage"
        action-url="/base/prd/getPrdPage.json"
        show-search-form
        show-controls
        show-default-controls-right
        auto-fetch
        exists-advanced-search
        btn-search-float="fr"
      >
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
              <el-button type="primary" text size="small" @click="edit(scope.row.id)">编辑</el-button>
            </template>
          </el-table-column>
          <el-table-column
            label="产品编码"
            min-width="120"
            prop="code"
            align="header-center"
            show-overflow-tooltip
            data-type="1"
          />
          <el-table-column label="产品名称" min-width="180" prop="name" align="center" show-overflow-tooltip />
          <el-table-column label="规格" min-width="80" prop="specification" align="center" />
          <el-table-column label="品牌" min-width="80" prop="secondCatName" align="center" />
          <el-table-column label="每托盘层数" min-width="100" prop="layers" align="center" header-align="center" />
          <el-table-column label="每层件数" min-width="90" prop="piecesPerLayer" align="center" header-align="center" />
          <el-table-column label="托盘容量" min-width="90" prop="trayCapacity" align="center" header-align="center">
            <template #default="scope">
              {{ parseInt(scope.row.layers) * parseInt(scope.row.piecesPerLayer) }}
            </template>
          </el-table-column>
          <el-table-column label="价格结构" min-width="80" prop="priceStruct" align="center">
            <template #default="{ row, column }">
              {{ $filters.codeFormat(row[column.property], 'PRICE_STRUCT') }}
            </template>
          </el-table-column>
          <el-table-column label="产品类型" min-width="80" prop="prdType" align="center">
            <template #default="{ row, column }">
              {{ $filters.codeFormat(row[column.property], 'PRD_TYPE') }}
            </template>
          </el-table-column>
          <el-table-column label="产品结构" min-width="80" prop="prdStruct" align="center">
            <template #default="{ row, column }">
              {{ $filters.codeFormat(row[column.property], 'PRD_STRUCT') }}
            </template>
          </el-table-column>
          <el-table-column label="生产线结构" min-width="90" prop="lineStruct" align="center">
            <template #default="{ row, column }">
              {{ $filters.codeFormat(row[column.property], 'LINE_STRUCT') }}
            </template>
          </el-table-column>
          <el-table-column label="更新时间" width="100px" align="center">
            <template #default="{ row }">
              {{ $filters.dateFormat(row.updateTs || row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
            </template>
          </el-table-column>
          <el-table-column label="操作人" width="100" align="center" header-align="center">
            <template #default="{ row }">{{ row.updateUserName || row.createUserName }}</template>
          </el-table-column>
        </template>
      </table-comb>
    </div>
    <PrdForm v-if="showForm" ref="formRef" @save-success="onSaveSuccess" />
  </d2-container>
</template>
<script>
export default {
  name: 'PrdManage',
}
</script>
<script setup>
import PrdForm from './form.vue'

const condition = reactive({
  code: '',
  firstCatId: '',
  name: '',
  secondCatId: '',
  thirdCatId: '',
})

const { formRef, tableRef, title, onSaveSuccess } = useBasePage()

const showForm = ref(false)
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
