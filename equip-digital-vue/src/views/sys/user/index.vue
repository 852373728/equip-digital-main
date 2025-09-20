<template>
  <div>
    <d2-container>
      <div class="app-container">
        <table-comb
          ref="tableRef"
          :name="title"
          :base-search-model="condition"
          :get-action="$api.commonApi.getPage"
          action-url="/sys/user/getUserPage.json"
          :remove-action="$api.commonApi.remove"
          remove-action-url="/sys/user/deleteUser.json"
          :show-search-form="true"
          :show-controls="true"
          :show-default-controls-right="true"
          :auto-fetch="true"
          btn-search-float="fr"
          fetch-data-while-condition-change
        >
          <!--基础查询-->
          <template #baseSearchForm="props">
            <!-- <el-col :span="7">
              <el-form-item label="工厂名称:" label-width="90px">
                <el-select
                  v-model="props.form.factoryId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                >
                  <el-option v-for="item in factoryOptions" :key="item.id" :label="item.factoryName" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col> -->
            <el-col :span="7">
              <el-form-item label="用户名:" label-width="80px">
                <el-input
                  v-model="props.form.userName"
                  size="small"
                  clearable
                  placeholder="请输入用户名/工号/姓名/手机号"
                />
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="角色:" label-width="80px">
                <el-select
                  v-model="props.form.roleId"
                  placeholder="请选择"
                  filterable
                  clearable
                  auto-complete="off"
                  style="width: 100%"
                >
                  <el-option
                    v-for="item in roleOptions"
                    :key="item.value"
                    :label="item.label"
                    :disabled="item.disabled"
                    :value="item.value"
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
            <!--<el-button v-role="[Code.ROLE_TYPE._01]" type="info" plain size="small" icon="iconfont icon-download">-->
            <!--<a :href="require('@/assets/template/import/用户导入模板.xls')" download>下载模板</a>-->
            <!--</el-button>-->
            <!--<el-button v-role="[Code.ROLE_TYPE._01]" type="info" plain size="small" icon="iconfont icon-import" @click="openImportDialog">导入</el-button>-->
          </template>
          <!--表格-->
          <template #tableColumns>
            <el-table-column
              v-if="checkPermission([Constants.PERMISSION.EDIT, Constants.PERMISSION.DEL])"
              label="操作"
              fixed="left"
              width="150px"
              align="center"
            >
              <template #default="scope">
                <el-button
                  v-permission="[Constants.PERMISSION.EDIT]"
                  type="primary"
                  text
                  size="small"
                  @click="edit(scope.row.id)"
                >
                  编辑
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
            <el-table-column label="账号" min-width="150" sortable="custom" prop="username" align="center">
              <template #default="scope">
                {{ scope.row[scope.column.property] }}
              </template>
            </el-table-column>
            <el-table-column label="姓名" min-width="150" sortable="custom" prop="realName" align="center">
              <template #default="scope">
                {{ scope.row[scope.column.property] }}
              </template>
            </el-table-column>
            <el-table-column
              label="部门"
              min-width="200"
              prop="departmentName"
              header-align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column
              label="工厂名称"
              min-width="200"
              prop="factoryName"
              header-align="center"
              show-overflow-tooltip
              data-type="1"
            />
            <el-table-column label="联系电话" min-width="150" sortable="custom" prop="phone" align="center">
              <template #default="scope">
                {{ scope.row[scope.column.property] }}
              </template>
            </el-table-column>
            <el-table-column label="角色" min-width="250" header-align="center">
              <template #default="scope">
                <div v-if="scope.row.roleNames">
                  <el-tag
                    v-for="roleType in scope.row.roleNames"
                    :key="roleType"
                    class="mr5 mt5"
                    effect="light"
                    :type="roleType.includes('管理') ? 'danger' : ''"
                  >
                    {{ roleType }}
                  </el-tag>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="启用" width="100" align="center">
              <template #default="scope">
                <el-tag effect="dark" :type="activeMap[scope.row.id].type">{{ activeMap[scope.row.id].label }}</el-tag>
              </template>
            </el-table-column>
          </template>
        </table-comb>
      </div>
    </d2-container>
    <UserForm ref="formRef" @save-success="onSaveSuccess" />
    <!--    <import-dialog ref="importDialog" @importSuccess="importSuccess" />-->
  </div>
</template>
<script>
export default {
  name: 'User',
}
</script>
<script setup>
import UserForm from './userForm.vue'

const store = useStore()
// const { checkRole } = usePermission()

const condition = reactive({
  corpId: '',
  departmentId: '',
  factoryId: '',
  roleId: '',
  userName: '',
})

const { formRef, tableRef, title, add, edit, remove, onSaveSuccess } = useBasePage()

const roleOptions = ref(null)
let corpTreeOptions = ref(null)
const factoryOptions = ref(null)
const activeMap = computed(() => $utils.mapKeyValue(tableRef.value.tableData, 'id', getActive))

const getActive = function (rowData) {
  const extend = {
    [Code.IS_ACTIVE._1]: {
      type: 'success',
    },
    [Code.IS_ACTIVE._0]: {
      type: 'info',
    },
  }
  return $utils.mapKeyValue(store.code.lists['IS_ACTIVE'], 'value', (item) => Object.assign(item, extend[item.value]))[
    rowData.active || Code.IS_ACTIVE._0
  ]
}
// const fetchFactoryOptions = async (inputValue) =>
//   (factoryOptions.value = await $api.base.baseApi.getFactoryCombo(inputValue))
async function loadSelectOptions() {
  await fetchRoleOptions()
 // await fetchCorpTreeOptions()
  // await fetchFactoryOptions()
}

const fetchRoleOptions = async (inputValue) =>
  (roleOptions.value = await $api.sys.roleApi.findRoleSelectList(inputValue))
// const fetchCorpTreeOptions = async () => (corpTreeOptions = await $api.sys.corpApi.getSelectTree())

onActivated(async () => {
  await loadSelectOptions()
})

provide('getRoleOptions', () => roleOptions.value)
// provide('getCorpTreeOptions', () => corpTreeOptions)
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
