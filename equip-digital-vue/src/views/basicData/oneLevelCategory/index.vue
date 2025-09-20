<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/base/category/getLevel1Page.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/base/category/deleteById.json"
          :base-search-model="condition"
          :format-data="formatData"
          show-search-form
          show-controls
          show-default-controls-right
          auto-fetch
          :exists-advanced-search="false"
        >
          <!--基础查询-->
          <template #baseSearchForm="props">
            <el-col :span="8">
              <el-form-item label="一级品类名称:" label-width="120px">
                <el-input v-model="props.form.name" size="small" clearable placeholder="请输入" />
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
            <el-table-column
              label="一级品类编码"
              prop="code"
              align="center"
              min-width="150"
              data-type="1"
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
                  @cell-click="onCellClick(scope.row)"
                >
                  <template #content>
                    <span>{{ scope.row[scope.column.property] }}</span>
                  </template>
                </editable-cell>
              </template>
            </el-table-column>
            <el-table-column
              label="一级品类名称"
              prop="name"
              header-align="center"
              align="center"
              min-width="300"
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
                  @cell-click="onCellClick(scope.row)"
                >
                  <template #content>
                    <span>{{ scope.row[scope.column.property] }}</span>
                  </template>
                </editable-cell>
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
  name: 'OneLevelManage',
}
</script>
<script setup>
const { checkPermission } = usePermission()

const props = defineProps({
  level: {
    default: '1',
    type: String,
  },
})
const { level } = toRefs(props)

const defaultRowData = {
  code: '',
  delFlag: 0,
  id: '',
  level,
  name: '',
}

const { tableRef, title, formatData, add, edit, save, remove, cancel, onCellClick } = useBaseEditPage({
  defaultRowData,
  saveAction: $api.base.baseApi.saveBaseCategory,
  saveListAction: $api.base.baseApi.batchSaveBaseCategory,
})

const condition = reactive({
  name: '',
})

const rules = reactive({
  code: [{ message: '请输入', required: true, trigger: ['blur', 'change'] }],
  name: [{ message: '请输入', required: true, trigger: ['blur', 'change'] }],
})
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.pagination {
  padding: 32px 16px;
  background: #fff;
}
</style>
