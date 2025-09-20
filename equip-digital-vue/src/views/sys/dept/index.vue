<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/sys/department/tree.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/sys/department/delete.json"
          :show-search-form="false"
          :show-controls="true"
          :show-default-controls-right="true"
          :auto-fetch="true"
          :show-add-btn="false"
          :format-data="formatData"
          row-key="id"
          :default-expand-all="true"
        >
          <!--控制按钮-->
          <template #controlsLeft>
            <el-button type="success" size="small" icon="plus" @click="add">新增</el-button>
            <el-button type="primary" size="small" icon="search" @click="fetchData">查询</el-button>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column label="名称" min-width="300" prop="departmentName" align="left"/>
            <el-table-column label="部门负责人" min-width="300" prop="managerName" align="left"/>

            <el-table-column label="操作" align="center" width="120">
              <template #default="scope">
                <el-button type="primary" size="small" text @click="edit(scope.row.id)">编辑</el-button>
                <el-button type="danger" size="small" text @click="remove(scope.row.id)">删除</el-button>
              </template>
            </el-table-column>
            <el-table-column label="顺序" width="200" prop="sort" align="center"/>
          </template>
        </table-comb>
      </div>
    </d2-container>
    <department-form ref="formRef" @save-success="onSaveSuccess"/>
  </div>
</template>
<script lang="ts">
export default {
  name: 'Dept'
}
</script>
<script setup lang="ts">

import { useBasePage } from '@/hooks/useBasePage'

import DepartmentForm from "./departmentForm.vue";

const { formRef, tableRef, title, add, edit, remove, fetchData, onSaveSuccess } = useBasePage()


const formatData = (data: any) => {
  return data;
}


</script>
