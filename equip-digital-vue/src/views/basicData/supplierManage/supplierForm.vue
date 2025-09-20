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
              <editable-item :editable="editable" :model="model" label="供应商编码" prop="code">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" disabled />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="供应商名称"
                prop="name"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写供应商名称" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="联系人" prop="contactName">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写联系人" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="联系方式" prop="contactPhone">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写联系方式" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="地址" prop="address">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写地址" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="是否农租"
                prop="isRentDelivery"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['YES_NO']"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </template>
              </editable-item>
            </el-col>
          </el-row>

          <el-row>
            <el-col :span="24">
              <editable-item :editable="editable" :model="model" label="备注" prop="remark">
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
import { regExp } from '@/utils/validate'

const emit = defineEmits(baseEmits)

const defaultFormData = {
  address: '',
  code: '',
  contactName: '',
  contactPhone: '',
  isRentDelivery: Constants.NO,
  name: '',
}

const options = {
  afterOpen,
  defaultFormData,
  getAction: $api.base.baseApi.supplierFindById,
  saveAction: $api.base.baseApi.saveBaseSupplier,
}

// noinspection JSUnusedGlobalSymbols
const { formWrapper, formRef, model, title, loading, save, open, back, afterBack, saveLoading } = useBaseForm(
  options,
  emit,
)

const { baseFormRules } = useValidator(formRef, model)

const editable = ref(false)
const rules = reactive({
  contactPhone: [{ message: '手机号格式不正确', pattern: regExp.mobile, trigger: 'blur' }],
})
onMounted(() => {})

function afterOpen(id, formFlag) {
  editable.value = formFlag !== Constants.formFlag.VIEW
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
