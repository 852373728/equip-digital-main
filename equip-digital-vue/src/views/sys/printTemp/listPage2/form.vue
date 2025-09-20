<template>
  <FormWrapper ref="formWrapper" :title="title" :loading="loading" @after-back="afterBack">
    <template #container>
      <el-form
        ref="formRef"
        :model="model"
        :rules="rules"
        label-width="120px"
        label-position="right"
        style="padding: 30px"
      >
        <el-row>
          <el-col :span="12">
            <editable-item
              :editable="editable"
              :model="model"
              label="名称"
              prop="name"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input v-model="model[prop]" minlength="1" />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="12">
            <editable-item
              :editable="editable"
              :model="model"
              label="返回参数"
              prop="parameterName"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input v-model="model[prop]" minlength="1" />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="12">
            <editable-item
              :editable="editable"
              :model="model"
              label="类型"
              prop="type"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-select v-model="model[prop]" placeholder="请选择" filterable clearable auto-complete="off">
                  <el-option
                    v-for="item in codeStore.lists['PRINT_DTL_TYPE']"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </template>
            </editable-item>
          </el-col>

          <el-col :span="24">
            <editable-item
              :editable="editable"
              :model="model"
              label="参数"
              prop="parameters"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input
                  v-model="model[prop]"
                  minlength="1"
                  :rows="5"
                  type="textarea"
                  maxlength="250"
                  :autosize="{ minRows: 3, maxRows: 5 }"
                  show-word-limit
                />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="24">
            <editable-item
              :editable="editable"
              :model="model"
              label="sql语句"
              prop="statement"
              :rules="baseFormRules.input"
              label-width="120px"
            >
              <template #default="{ prop }">
                <el-input
                  v-model="model[prop]"
                  minlength="1"
                  :rows="5"
                  type="textarea"
                  maxlength="30000"
                  :autosize="{ minRows: 8, maxRows: 15 }"
                  show-word-limit
                />
              </template>
            </editable-item>
          </el-col>
          <el-col :span="24">
            <editable-item :editable="editable" :model="model" label="备注" prop="remark" label-width="120px">
              <template #default="{ prop }">
                <el-input
                  v-model="model[prop]"
                  minlength="1"
                  :rows="5"
                  type="textarea"
                  maxlength="255"
                  :autosize="{ minRows: 3, maxRows: 5 }"
                  show-word-limit
                />
              </template>
            </editable-item>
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
const emit = defineEmits(emits)
const codeStore = useCodeStore()

const defaultFormData = {
  id: '',
  name: '',
  parameterName: '',
  parameters: '',
  remark: '',
  statement: '',
  type: '',
}

const options = {
  afterOpen,
  defaultFormData,
  getAction: $api.base.baseApi.printFindDtlById,
  saveAction: $api.base.baseApi.saveDtlBasePrint,
}

const { formWrapper, formRef, model, loading, save, open, back, afterBack } = useBaseForm(options, emit)

const editable = ref(true)

const { baseFormRules } = useValidator(formRef, model)
const rules = reactive({})

const props = defineProps({
  title: {
    default: '',
    type: String,
  },
})
const { title } = toRefs(props)
function afterOpen(id, formFlag) {
  if (formFlag === Constants.formFlag.VIEW) {
    editable.value = false
  } else {
    editable.value = true
  }
}

onMounted(async () => {})

defineExpose({ open })
</script>
<style scoped></style>
