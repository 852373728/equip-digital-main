<template>
  <FormWrapper ref="formWrapper" :loading="loading" :title="title" @after-back="afterBack">
    <template #container>
      <div class="form-box">
        <el-form
          ref="formRef"
          :model="model"
          :rules="rules"
          label-width="100px"
          label-position="right"
          style="padding: 30px"
        >
          <el-row>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="产品编码" prop="code">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" disabled />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="产品名称" prop="name">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" disabled />
                </template>
              </editable-item>
            </el-col>
          </el-row>

          <el-row>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="通用价格"
                prop="commonPrice"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 10, scale: 2 }"
                    minlength="1"
                    placeholder="请填写"
                  >
                    <template #append>元/件</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item label="主图一:" prop="fileList1">
                <multi-upload
                  ref="uploadRef"
                  accept=".jpg,.jpeg,.png"
                  v-bind="$attrs"
                  :file-tip="editable ? '文件类型：图片' : ''"
                  :form-data="{ bizId: model.id, bizType: Code.FILE_BIZ_TYPE._51 }"
                  :file-list="model.fileList1"
                  :show-upload-button="editable"
                  :upload-enabled="editable"
                  :deletable="editable"
                  :limit="1"
                  @upload-success="handleUploadSuccess"
                  @upload-remove-success="uploadRemoveSuccess"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item label="主图二:" prop="fileList2">
                <multi-upload
                  ref="uploadRef"
                  accept=".jpg,.jpeg,.png,.pdf"
                  v-bind="$attrs"
                  :file-tip="editable ? '文件类型：图片/PDF' : ''"
                  :form-data="{ bizId: model.id, bizType: Code.FILE_BIZ_TYPE._52 }"
                  :file-list="model.fileList2"
                  :show-upload-button="editable"
                  :upload-enabled="editable"
                  :deletable="editable"
                  :limit="1"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item label="主图三:" prop="fileList3">
                <multi-upload
                  ref="uploadRef"
                  accept=".jpg,.jpeg,.png"
                  v-bind="$attrs"
                  :file-tip="editable ? '文件类型：图片' : ''"
                  :form-data="{ bizId: model.id, bizType: Code.FILE_BIZ_TYPE._53 }"
                  :file-list="model.fileList3"
                  :show-upload-button="editable"
                  :upload-enabled="editable"
                  :deletable="editable"
                  :limit="1"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="24">
              <el-form-item label="产品详情内容排版" prop="content" label-width="150px" :rules="baseFormRules.input">
                <t-editor ref="editor" v-model="model.content" :bottom-offset-height="150" />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </div>
    </template>
    <template #footer>
      <el-button v-show="editable" type="primary" :loading="saveLoading" @click="save">保存</el-button>
      <el-button type="primary" plain @click="back()">关闭</el-button>
    </template>
  </FormWrapper>
</template>
<script setup>
const codeStore = useCodeStore()
import { baseEmits } from '@/hooks/useBaseForm'

const emit = defineEmits(baseEmits)

const defaultFormData = {
  id: '',
  code: '',
  name: '',
  shortName: '',
  commonPrice: '',
  content: '',
  fileList1: [],
  fileList2: [],
  fileList3: [],
}

const options = {
  defaultFormData,
  getAction: $api.base.baseApi.prdFindById,
  saveAction: $api.base.baseApi.saveBasePrd,
  afterOpen,
  beforeSave() {
    // if (model.fileList === 0) {
    //   $utils.messageUtils.onceMessage({
    //     message: '最低库存只能小于或等于最高库存！',
    //     type: 'warning',
    //   })
    //   return false
    // }
    return true
  },
  getSaveData: () => {
    return {
      ...model,
      code: model.id ? model.code : model.fourLevelCode,
    }
  },
}

// noinspection JSUnusedGlobalSymbols
const {
  formWrapper,
  formRef,
  model,
  loading,
  title,
  save,
  open: baseOpen,
  back,
  afterBack,
  saveLoading,
} = useBaseForm(options, emit)

const { baseFormRules } = useValidator(formRef, model)

const editable = ref(false)
const getFileListValidator = (flag) => {
  return (rule, value, callback) => {
    if (model[flag] === undefined || model[flag].length === 0) {
      callback(new Error('请上传主图一！'))
    }
    callback()
  }
}

const rules = reactive({
  fileList1: [{ required: true, validator: getFileListValidator('fileList1'), trigger: ['blur', 'change'] }],
})

function open(id, flag) {
  baseOpen(id, flag)
}
async function afterOpen(id, formFlag) {
  if (formFlag === Constants.formFlag.VIEW) {
    editable.value = false
  } else {
    editable.value = true
  }
  model.firstCatId = codeStore.lists['PRD_FIRST_CAT_ID'][0].value
  model.fileList1 = await loadFileList(Code.FILE_BIZ_TYPE._51)
  model.fileList2 = await loadFileList(Code.FILE_BIZ_TYPE._52)
  model.fileList3 = await loadFileList(Code.FILE_BIZ_TYPE._53)

  setTimeout(() => {
    formRef.value?.clearValidate()
  }, 200)
}

async function loadFileList(bizType) {
  return await $api.file.fileApi.findFileList({
    bizId: model.id,
    bizType,
  })
}
async function handleUploadSuccess(vo) {
  model.fileList1.length = 0
  formRef.value?.clearValidate(['fileList1'])
  model.fileList1 = await loadFileList(Code.FILE_BIZ_TYPE._51)
}
function uploadRemoveSuccess() {
  model.fileList1.length = 0
  formRef.value?.clearValidate(['fileList1'])
}
defineExpose({ open })
</script>

<style lang="scss" scoped>
.form-box {
  :deep(.el-table) {
    th {
      padding: 5px 0;
    }
  }
  :deep(.el-form) {
    .el-table td {
      padding: 5px 0;
    }
  }
  :deep(.cell) {
    .el-form-item__content {
      line-height: 28px;
    }
  }
  :deep(.el-form-item__label) {
    padding-right: 5px;
  }
}
</style>
