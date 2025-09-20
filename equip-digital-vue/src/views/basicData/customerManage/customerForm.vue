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
              <editable-item :editable="editable" :model="model" label="客户编码" prop="code">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" disabled />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="客户名称"
                prop="name"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="结算单位" prop="closingUnit">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="联系人" prop="contactName">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="联系方式" prop="contactPhone">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="客户地址" prop="address">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="省"
                prop="province"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="市"
                prop="city"
                :rules="baseFormRules.input"
                label-width="80px"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="县/区"
                prop="countyArea"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="开户行" prop="bankName">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="银行账号" prop="bankCard">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="客户户头"
                prop="account"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="电子邮箱" prop="email">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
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
  account: '',
  address: '',
  bankCard: '',
  bankName: '',
  city: '',
  closingUnit: '',
  code: '',
  contactName: '',
  contactPhone: '',
  countyArea: '',
  email: '',
  id: '',
  name: '',
  province: '',
  remark: '',
}

const options = {
  afterOpen,
  defaultFormData,
  getAction: $api.base.baseApi.customerFindById,
  saveAction: $api.base.baseApi.saveBaseCustomer,
}

// noinspection JSUnusedGlobalSymbols
const { formWrapper, formRef, model, title, loading, save, open, back, afterBack, saveLoading } = useBaseForm(
  options,
  emit,
)

const { baseFormRules } = useValidator(formRef, model)

const editable = ref(false)

const isBankCard = (rule, value, callback) => {
  if (value) {
    if (!Number.isInteger(+value)) {
      return callback(new Error('银行卡号必须全为数字'))
    } else if (value.trim().length < 12 || value.trim().length > 19) {
      return callback(new Error('银行卡号长度必须在12到19之间'))
    }
  }
  callback()
}

const rules = reactive({
  bankCard: [
    { message: '请输入正确的银行账户', required: false, trigger: 'blur' },
    { trigger: 'blur', validator: isBankCard },
  ],
  contactPhone: [
    { message: '请填写手机号', required: false, trigger: 'blur' },
    { message: '手机号格式不正确', pattern: regExp.mobile, trigger: 'blur' },
  ],
  email: [
    { message: '请填写邮箱', required: false, trigger: 'blur' },
    { message: '邮箱格式不正确', pattern: regExp.email, trigger: 'blur' },
  ],
})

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
