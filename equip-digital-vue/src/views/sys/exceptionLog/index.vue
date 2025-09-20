<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :get-action="$api.commonApi.getPage"
          action-url="/base/exceptionLog/getExceptionLogPage.json"
          :base-search-model="condition"
          :show-search-form="true"
          :show-controls="true"
          :show-default-controls-right="true"
          :auto-fetch="true"
          :exists-advanced-search="false"
        >
          <!--基础查询-->
          <template #baseSearchForm="{ form: searchModel }">
            <el-col :span="8">
              <el-form-item label="操作环节:">
                <el-select v-model="searchModel.operate" placeholder="请选择" filterable clearable auto-complete="off">
                  <el-option
                    v-for="item in codeStore.lists['EXCEPTION_LOG_OPERATE']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="操作时间:">
                <el-date-picker
                  v-model="searchModel.createTsStartEnd"
                  type="daterange"
                  placeholder="请选择"
                  style="width: 100%"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  value-format="x"
                  @change="tsChange"
                />
              </el-form-item>
            </el-col>
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column label="操作环节" min-width="120" prop="operate" align="center">
              <template #default="scope">
                {{ $filters.codeFormat(scope.row[scope.column.property], 'EXCEPTION_LOG_OPERATE') }}
              </template>
            </el-table-column>
            <el-table-column label="操作动作" min-width="120" prop="actionName" align="center" show-overflow-tooltip />
            <el-table-column
              label="操作用户"
              min-width="100"
              prop="createUserName"
              align="center"
              show-overflow-tooltip
            />
            <el-table-column label="操作时间" width="170" align="center">
              <template #default="scope">
                {{ $filters.dateFormat(scope.row.createTs, 'YYYY-MM-DD HH:mm:ss') }}
              </template>
            </el-table-column>

            <el-table-column
              label="异常描述"
              min-width="300"
              prop="message"
              header-align="center"
              show-overflow-tooltip
            />

            <el-table-column label="关联单据" min-width="180" align="center" prop="billNo" show-overflow-tooltip />
          </template>
        </table-comb>
      </div>
    </d2-container>
  </div>
</template>
<script>
export default {
  // eslint-disable-next-line
  name: 'ExceptionLog'
}
</script>
<script setup>
const condition = reactive({
  operate: '',
  createTsStart: '',
  createTsEnd: '',
  createTsStartEnd: ''
})

const { tableRef, title } = $(useBasePage())

onMounted(() => {})
function tsChange(list) {
  if (list) {
    tableRef.searchModel.createTsStart = list[0]
    tableRef.searchModel.createTsEnd = list[1]
  } else {
    tableRef.searchModel.createTsStart = ''
    tableRef.searchModel.createTsEnd = ''
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.pagination {
  padding: 32px 16px;
  background: #fff;
}
</style>
