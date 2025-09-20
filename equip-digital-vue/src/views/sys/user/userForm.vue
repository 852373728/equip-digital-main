<template>
  <FormWrapper ref="formWrapper" :title="title" :loading="loading" @after-back="afterBack">
    <template #container>
      <el-form
        ref="formRef"
        :model="model as any"
        :rules="rules"
        label-width="120px"
        label-position="right"
        style="padding: 30px"
      >
        <el-row>
          <el-col :span="12">
            <el-form-item label="用户名" prop="username" required>
              <el-input v-model="model.username" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="初始密码">
              <span>{{ defaultPassword }}</span>
              <el-link v-show="!$utils.isEmpty(model.id)" type="primary" class="ml5 mr5" @click="resetPassword">
                重置密码
              </el-link>
              <span>用户可进入个人中心修改密码</span>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="工号" prop="jobNo">
              <el-input v-model="model.jobNo" minlength="1" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="部门" prop="departmentId">
              <el-cascader
                v-model="model.departmentId"
                :options="departmentTreeOptions"
                :props="{ checkStrictly: true, emitPath: false,label: 'departmentName',value:'id' }"
                :show-all-levels="false"
                style="width: 100%"
                clearable
              >
              </el-cascader>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名" prop="realName">
              <el-input v-model="model.realName" minlength="1" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机" prop="phone">
              <el-input v-model="model.phone" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="角色" prop="roleIds">
              <el-select v-model="model.roleIds" placeholder="请选择用户角色" multiple @change="handleRoleChange">
                <!--suppress TypeScriptUnresolvedReference -->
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
          <el-col :span="12" v-if="false">
            <el-form-item label="系统来源" prop="systemSource">
              <el-select v-model="model.systemSourceList" placeholder="请选择系统来源" multiple>
                <el-option
                  v-for="item in codeStore.lists['SYSTEM_SOURCE']"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否启用" prop="active">
              <el-switch v-model="model.active" :active-value="TRUE" :inactive-value="Constants.NO" />
            </el-form-item>
          </el-col>
          <!-- v-if="showFactoryList" -->
          <el-col v-if="false" :span="24">
            <el-form-item label="工厂名称:" prop="factoryRelList">
              <edit-table
                ref="tableRef"
                v-model:data="model.factoryRelList"
                :form-ref="formRef"
                :default-row-data="defaultRowData"
                :editable="true"
                add-row-position="bottom"
                :max-height="500"
                directly-delete
              >
                <template #tableColumns="{ getRowIndex }">
                  <el-table-column label="工厂名称" prop="factoryId" min-width="200" align="center">
                    <template #default="scope">
                      <editable-item
                        :editable="true"
                        :prop="`factoryRelList.${getRowIndex(scope.row)}.${scope.column.property}`"
                        :rules="baseFormRules.select"
                      >
                        <template #default>
                          <el-select
                            v-model="scope.row[scope.column.property]"
                            placeholder="请选择"
                            filterable
                            clearable
                            auto-complete="off"
                            style="width: 100%"
                            @change="handleFactoryChange($event, scope.row)"
                          >
                            <el-option
                              v-for="item in factoryOptions"
                              :key="item.id"
                              :label="item.factoryName"
                              :value="item.id"
                            />
                          </el-select>
                        </template>
                      </editable-item>
                    </template>
                  </el-table-column>
                  <el-table-column label="子工厂名称" prop="subFactoryCodeList" min-width="400" align="center">
                    <template #default="scope">
                      <editable-item
                        :editable="true"
                        :prop="`factoryRelList.${getRowIndex(scope.row)}.${scope.column.property}`"
                        :rules="scope.row.subFactory === Constants.NO ? null : baseFormRules.select"
                      >
                        <template #default>
                          <el-select
                            v-model="scope.row[scope.column.property]"
                            placeholder="请选择"
                            filterable
                            clearable
                            auto-complete="off"
                            style="width: 100%"
                            multiple
                            :max-collapse-tags="5"
                            :disabled="scope.row.subFactory === Constants.NO"
                          >
                            <div style="padding: 5px 20px 10px; text-align: right">
                              <el-button
                                style=""
                                type="primary"
                                size="small"
                                @click="handleSelectAllSubFactory(scope.row)"
                              >
                                全选
                              </el-button>
                              <el-button
                                style=""
                                type="default"
                                size="small"
                                @click="handleSelectResetSubFactory(scope.row)"
                              >
                                重置
                              </el-button>
                            </div>
                            <el-option
                              v-for="item in subFactoryCodeCache[scope.row.subFactory]"
                              :key="item.id"
                              :label="item.name"
                              :value="item.id"
                            />
                          </el-select>
                        </template>
                      </editable-item>
                    </template>
                  </el-table-column>
                </template>
              </edit-table>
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
import { reactive, ref } from 'vue'

import { regExp } from '@/utils/validate'

const codeStore = useCodeStore()
const emit = defineEmits(emits)

const defaultFormData = {
  active: TRUE,
  assignDepartments: '',
  corpId: '',
  departmentId: '',
  deptName: '',
  education: '',
  entryTs: '',
  factoryId: '',
  factoryRelList: [],
  id: '',
  jobNo: '',
  phone: '',
  positionName: '',
  realName: '',
  roleIds: [],
  roleTypes: [],
  subFactoryCode: '',
  systemSource: '',
  systemSourceList: [],
  username: '',
}

const originFactoryRelList = ref([])

const defaultRowData = {
  factoryId: '',
  factoryName: '',
  id: '',
  subFactory: Constants.NO,
  subFactoryCode: '',
  subFactoryCodeList: [],
}
function beforeSave() {
  if (_.uniqBy(model.factoryRelList, 'factoryId').length !== model.factoryRelList.length) {
    $utils.messageUtils.message.error('工厂名称不能重复！')
    return false
  }
  return true
}

function afterLoadData() {
  originFactoryRelList.value = model.factoryRelList
}

const departmentTreeOptions = ref([]);
async function fetchDepartmentList() {
  departmentTreeOptions.value = await $api.sys.deptApi.getDeptTree();
}

onMounted(async () => {
  await fetchDepartmentList()
})

const options = {
  afterLoadData,
  afterOpen,
  beforeSave,
  defaultFormData,
  getAction: $api.sys.userApi.getUserById,
  getSaveData,
  saveAction: $api.sys.userApi.saveUser,
}

// noinspection JSUnusedGlobalSymbols
const {
  formWrapper,
  formRef,
  model,
  title,
  loading,
  save,
  open,
  back,
  afterBack: baseAfterBack,
} = useBaseForm(options, emit)

const { baseFormRules /*, tableDataNotEmpty*/ } = useValidator(formRef, model)

const rules = reactive({
  corpId: [{ message: '请选择企业', required: true, trigger: 'blur' }],
  // departmentId: [{ message: '请选择部门', required: true, trigger: 'blur' }],
  jobNo: [
    { message: '请填写工号', required: false, trigger: 'blur' },
    { max: 50, message: '长度在 2 到 50 个字符', min: 2, trigger: 'blur' },
  ],
  phone: [
    { message: '请填写手机号', required: true, trigger: 'blur' },
    { message: '手机号格式不正确', pattern: regExp.mobile, trigger: 'blur' },
  ],
  username: [
    { message: '请填写用户名', required: true, trigger: 'blur' },
    { max: 20, message: '长度在 2 到 20 个字符', min: 2, trigger: 'blur' },
  ],
  realName: [
    { message: '请填写姓名', required: true, trigger: 'blur' },
    { max: 20, message: '长度在 2 到 20 个字符', min: 2, trigger: 'blur' },
  ],
  /* roleIds: [{ required: true, message: '请选择权限', trigger: 'blur' }],*/
  /* factoryId: [{ required: true, message: '请选择工厂', trigger: 'blur' }],*/
  /* factoryRelList: [{ validator: tableDataNotEmpty, trigger: 'blur' }],*/
})

const defaultPassword = ref(null)
const factoryOptions = ref([])
const subFactoryCodeCache = ref({})

async function afterOpen(id, formFlag) {
  defaultPassword.value = await $api.sys.userApi.getDefaultPassword(id)
  // @ts-ignore
  factoryOptions.value = [];// await $api.base.baseApi.getFactoryCombo()
  if ($utils.isNotEmpty(model.systemSource)) {
    model.systemSourceList = model.systemSource.split(',')
  }

  if (showFactoryList.value) {
    _.map(model.factoryRelList, async (item) => {
      if ($utils.isEmpty(item.subFactory) || item.subFactory === Constants.NO) {
        item.subFactoryCodeList = []
      } else {
        await loadSubFactoryOptions(item.subFactory)
        item.subFactoryCodeList = _(subFactoryCodeCache.value[item.subFactory])
          .filter((item2) => _.includes(item.subFactoryCode, item2.id))
          .map('id')
          .value()
      }
    })
  }
  setRoleTypes()
}
const getRoleOptions = inject('getRoleOptions') as () => []
const roleOptions = computed(() => getRoleOptions())

/* const selectedRoles = computed(() => _.filter(roleOptions.value, (item) => _.includes(model.roleIds, item.id)))*/
const showFactoryList = computed(() => !_.includes(model.roleTypes, Code.ROLE_TYPE._01))

async function resetPassword() {
  await $utils.messageUtils.confirm(`确定重置密码为${defaultPassword.value}吗？`)
  const res = await $api.sys.userApi.resetPassword(model.id)
  await $utils.messageUtils.showResponseMessage(res)
  back()
}

async function loadSubFactoryOptions(subFactory) {
  const list = await $api.sys.codeApi.findCodeList('SUB_FACTORY_' + subFactory)
  // const list = codeStore.lists['SUB_FACTORY_' + subFactory]
  subFactoryCodeCache.value[subFactory] = _.map(list, (val, idx) => {
    return {
      ...val,
      id: val.configCode,
      name: val.configName,
    }
  })
}
function getSaveData() {
  if (showFactoryList.value && model.factoryRelList.length > 0) {
    model.factoryId = model.factoryRelList[0].factoryId
    model.factoryIds = _.map(model.factoryRelList, 'factoryId')
    _.map(model.factoryRelList, (item) => {
      if ($utils.isEmpty(item.id)) {
        item.id = item.factoryId
      }
      item.subFactoryCode = $utils.isEmpty(item.subFactoryCodeList) ? '' : item.subFactoryCodeList.join(',')
    })
  } else {
    model.factoryId = ''
    model.factoryIds = []
  }
  model.systemSource = model.systemSourceList.join(',')
  model.isSaveFactory = TRUE
  return model
}

function handleRoleChange() {
  setRoleTypes()
  nextTick(() => {
    if (!showFactoryList.value) {
      model.factoryRelList = []
    } else {
      if (originFactoryRelList.value.length !== 0) {
        model.factoryRelList = originFactoryRelList.value
      }
    }
  })
}

function setRoleTypes() {
  model.roleTypes = _(roleOptions.value)
    // @ts-ignore
    .filter((item) => _.includes(model.roleIds, item.id))
    .map('roleType')
    .value()
}
async function handleFactoryChange(val, rowData) {
  rowData.subFactoryCodeList = []
  if ($utils.isNotEmpty(val)) {
    factoryOptions.value.forEach((item) => {
      if (val === item.id) {
        rowData.factoryName = item.factoryName
        rowData.subFactory = item.subFactory
      }
    })
    await loadSubFactoryOptions(rowData.subFactory)
  } else {
    rowData.subFactory = Constants.NO
  }
}
async function handleSelectAllSubFactory(rowData) {
  await loadSubFactoryOptions(rowData.subFactory)
  rowData.subFactoryCodeList = _.map(subFactoryCodeCache.value[rowData.subFactory], 'id')
}
function handleSelectResetSubFactory(rowData) {
  rowData.subFactoryCodeList = []
}

function afterBack() {
  model.factoryRelList.length = 0
  baseAfterBack()
}
defineExpose({ open })
</script>
<style scoped></style>
