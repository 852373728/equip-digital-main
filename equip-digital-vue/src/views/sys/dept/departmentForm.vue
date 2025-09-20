<template>
  <FormWrapper ref="formWrapper" :title="title" @after-back="afterBack">
    <template #container>
      <div class="form-box">
        <el-form ref="formRef" :model="model" :rules="rules" label-width="120px" style="padding: 30px">
          <el-row>
            <el-col :span="12">
              <el-form-item label="名称" prop="departmentName">
                <el-input v-model="model.departmentName" minlength="1"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="上级部门" prop="parentId">
                <el-cascader
                  v-model="model.parentId"
                  :options="departmentTreeOptions"
                  :props="{ checkStrictly: true, emitPath: false,label: 'departmentName',value:'id' }"
                  :show-all-levels="false"
                  style="width: 100%"
                  clearable
                  @change="handleParentIdChange"
                >
                </el-cascader>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="部门负责人" prop="managerId">
                <paging-select
                  v-model="model.managerId"
                  v-model:label="model.managerName"
                  placeholder="请选择"
                  action-url="/sys/user/getUserPage.json"
                  option-value-field="id"
                  option-label-field="realName"
                ></paging-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="排序" prop="sort">
                <el-input-number v-model="model.sort" :min="0" :max="999" :step="10" :step-strictly="false"/>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </div>
    </template>
    <template #footer>
      <el-button type="primary" @click="save">保存</el-button>
      <el-button @click="back">关闭</el-button>
    </template>
  </FormWrapper>
</template>
<script lang="ts">
export default {
  name: 'DepartmentForm'
}
</script>
<script setup lang="ts">
import {baseEmits, useBaseForm} from '@/hooks/useBaseForm'

const emit = defineEmits(baseEmits)

const defaultFormData = {
  id: null,
  departmentName: '',
  parentId: null,
  sort: 0,
}

const options = {
  defaultFormData,
  getAction: $api.sys.deptApi.getDeptById,
  saveAction: $api.sys.deptApi.saveDept,
}

const {formWrapper, formRef, model, title, open, back, afterBack,} = useBaseForm(options, emit)

const rules = ref({
  departmentName: [{required: true, message: '请输入部门名称', trigger: 'blur'}],
  sort: [{required: true, message: '请输入排序', trigger: 'blur'}]
})


const departmentTreeOptions = ref([]);

onMounted(async () => {
  await fetchDepartmentList()
})

watch(
  () => model.permissionPrefixCode,
  (val) => {

  },
)

async function fetchDepartmentList() {
  departmentTreeOptions.value = await $api.sys.deptApi.getDeptTree();
}

async function save() {
  try {
    await formRef.value.validate()
    const res = await $api.sys.deptApi.saveDept(model)
    await $utils.messageUtils.showResponseMessage(res)
    back()
    emit('save-success')
    await fetchDepartmentList()
  } catch (e) {
  }
}

function handleParentIdChange(value: any) {
  console.log("value is ", value);
  const parent = $utils.treeUtils.getNodeById(departmentTreeOptions.value, value)
  if (parent?.children) {
    model.sort = _(parent.children).map('sort').max() + 10;
  }
}

defineExpose({open})
</script>

<style lang="scss" scoped>
.form-box {
  :deep(.el-form-item) {
    margin-bottom: 20px;
  }
}
</style>
