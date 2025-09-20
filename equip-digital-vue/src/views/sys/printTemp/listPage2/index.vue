<template>
  <table-comb
    ref="tableRef"
    :name="title"
    :base-search-model="condition"
    :get-action="$api.commonApi.getPage"
    action-url="/base/print/getPrintDtlPage.json"
    :remove-action="$api.commonApi.remove"
    remove-action-url="/base/print/deleteDtlById.json"
    :show-search-form="true"
    :show-controls="true"
    :show-default-controls-right="false"
    :auto-fetch="true"
    btn-search-float="fr"
  >
    <template #baseSearchForm="props">
      <el-col :span="8">
        <el-form-item label="名称:" label-width="80px">
          <el-input v-model="props.form.name" size="small" clearable placeholder="请输入名称" />
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="关联模板:" label-width="80px">
          <paging-select
            v-model="props.form.printId"
            v-model:label="props.form.printName"
            placeholder="请选择"
            action-url="/base/print/getPrintPage.json"
            option-value-field="id"
            option-label-field="name"
          ></paging-select>
        </el-form-item>
      </el-col>
    </template>
    <template #controlsLeft>
      <el-button type="success" size="small" icon="plus" @click="add">新增</el-button>
    </template>
    <!--表格-->
    <template #tableColumns>
      <el-table-column label="操作" fixed="left" width="150px" align="center">
        <template #default="scope">
          <el-button type="primary" text size="small" @click="edit(scope.row.id)">编辑</el-button>
          <el-button type="danger" text size="small" @click="remove(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
      <el-table-column label="名称" min-width="150" prop="name" align="center" show-overflow-tooltip>
        <template #default="scope">
          {{ scope.row[scope.column.property] }}
        </template>
      </el-table-column>
      <el-table-column label="返回参数" min-width="150" prop="parameterName" align="center" show-overflow-tooltip>
        <template #default="scope">
          {{ scope.row[scope.column.property] }}
        </template>
      </el-table-column>
      <el-table-column label="类型" min-width="120" prop="type" align="center" show-overflow-tooltip>
        <template #default="scope">
          {{ $filters.codeFormat(scope.row[scope.column.property], 'PRINT_DTL_TYPE') }}
        </template>
      </el-table-column>
      <el-table-column label="参数" min-width="300" prop="parameters" align="center" show-overflow-tooltip>
        <template #default="scope">
          {{ scope.row[scope.column.property] }}
        </template>
      </el-table-column>
      <el-table-column label="创建/更新时间" width="180" prop="createTs" align="center">
        <template #default="scope">
          {{ $filters.dateFormat(scope.row[scope.column.property], 'YYYY-MM-DD HH:mm:ss') }}
        </template>
      </el-table-column>
      <el-table-column label="创建/更新人" width="180" prop="createUserName" header-align="center">
        <template #default="scope">
          {{ scope.row[scope.column.property] }}
        </template>
      </el-table-column>
    </template>
  </table-comb>
  <FormPage ref="formRef" :title="title" @save-success="onSaveSuccess" />
</template>
<script setup>
import FormPage from './form.vue'

const condition = reactive({
  name: '',
  printId: '',
  printName: '',
})
const props = defineProps({
  title: {
    default: '',
    type: String,
  },
})
const { title } = toRefs(props)

const { formRef, tableRef, add, edit, remove, onSaveSuccess } = useBasePage()
</script>
<style scoped></style>
