<template>
  <FormWrapper ref="formWrapper" :loading="loading" :title="title" @after-back="afterBack">
    <template #container>
      <div class="form-box">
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
                label="工厂名称"
                prop="factoryName"
                :rules="baseFormRules.input"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="工厂负责人" prop="responseUserId">
                <template #default="{ prop }">
                  <paging-select
                    v-model="model[prop]"
                    v-model:label="model.responseUserName"
                    placeholder="请选择"
                    action-url="/sys/user/getUserPage.json"
                    option-value-field="id"
                    option-label-field="realName"
                  ></paging-select>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="工厂地址" prop="address" label-width="100px">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :rules="baseFormRules.input"
                :editable="editable"
                :model="model"
                label="工厂简称"
                prop="shortName"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :rules="baseFormRules.input"
                :editable="editable"
                :model="model"
                label="排序"
                prop="seqNo"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" v-numeric:integer="{ precision: 10 }" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12" v-if="checkRole([Code.ROLE_TYPE._01])">
              <editable-item
                :rules="baseFormRules.input"
                :editable="editable"
                :model="model"
                label="超管可见："
                prop="superAdmin"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-switch
                    v-model="model[prop]"
                    class="ml-2"
                    :active-value="Code.YES_NO._1"
                    :inactive-value="Code.YES_NO._0"
                    style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                  />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="24">
              <editable-item :editable="editable" :model="model" label="备注" prop="remark" label-width="100px">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    minlength="1"
                    :rows="10"
                    type="textarea"
                    maxlength="1024"
                    show-word-limit
                  />
                </template>
              </editable-item>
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
import { baseEmits } from '@/hooks/useBaseForm'

const emit = defineEmits(baseEmits)

const defaultFormData = {
  address: '',
  delFlag: 0,
  factoryName: '',
  factoryStrategyVOExtList: [],
  id: '',
  remark: '',
  responseUserId: '',
  responseUserName: '',
  shortName: '',
}

const options = {
  afterOpen,
  defaultFormData,
  getAction: $api.base.baseApi.findFactoryById,
  saveAction: $api.base.baseApi.saveBaseFactory,
}

// noinspection JSUnusedGlobalSymbols
const {
  formWrapper,
  formRef,
  model,
  title,
  loading,
  save: baseSave,
  open,
  back,
  afterBack,
  saveLoading,
} = useBaseForm(options, emit)

const { baseFormRules } = useValidator(formRef, model)

const editable = ref(false)

const rules = reactive({})

function afterOpen(id, formFlag) {
  editable.value = formFlag !== Constants.formFlag.VIEW
  if (_.isEmpty(id)) {
    model.factoryStrategyVOExtList = []
  } else {
    model.factoryStrategyVOExtList.forEach((item) => {
      if (item.type) {
        item.typeName = $filters.codeFormat(item.type, 'WH_STRATEGY_TYPE')
      }
    })
  }
}

function save() {
  baseSave({ savedThenBack: false })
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
}
</style>
