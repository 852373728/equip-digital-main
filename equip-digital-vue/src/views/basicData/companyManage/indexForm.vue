<template>
  <FormWrapper ref="formWrapper" :loading="loading" :title="title" @after-back="thisafterBack"
               @after-open="formWrapperAfterOpen">
    <template #container>
      <div class="form-box">
        <el-form
          ref="formRef"
          :model="model"
          :rules="rules"
          label-width="120px"
          label-position="right"
          style="padding: 20px"
        >

          <div class="sub-item mb20">
            <div class="sub-tit pr">
              公司信息
            </div>
            <div class="sub-con">
              <el-row>
                <el-col :span="12">
                  <editable-item
                    :editable="editable"
                    :model="model"
                    label="名称"
                    prop="name"
                    :rules="baseFormRules.input"
                    :class="!editable ? 'mb10' : ''"
                    label-width="90px"
                  >
                    <template #default="{ prop }">
                      <el-input v-model="model[prop]" minlength="1" placeholder="请填写" maxlength="64"
                                show-word-limit/>
                    </template>
                  </editable-item>
                </el-col>
                <el-col :span="12">
                  <editable-item
                    :editable="editable"
                    :model="model"
                    label="税号"
                    :rules="baseFormRules.input"
                    prop="taxpayerIdentityNumber"
                    :class="!editable ? 'mb10' : ''"
                    label-width="90px"
                  >
                    <template #default="{ prop }">
                      <el-input v-model="model[prop]" minlength="1" placeholder="请填写" maxlength="64"
                                show-word-limit/>
                    </template>
                  </editable-item>
                </el-col>
                <el-col :span="12">
                  <editable-item
                    :editable="editable"
                    :model="model"
                    label="电话"
                    prop="phone"
                    :class="!editable ? 'mb10' : ''"
                    label-width="90px"
                  >
                    <template #default="{ prop }">
                      <el-input v-model="model[prop]" minlength="1" placeholder="请填写" maxlength="11"
                                show-word-limit/>
                    </template>
                  </editable-item>
                </el-col>
                <el-col :span="12">
                  <editable-item
                    :editable="editable"
                    :model="model"
                    label="地址"
                    prop="address"
                    :class="!editable ? 'mb10' : ''"
                    label-width="90px"
                  >
                    <template #default="{ prop }">
                      <el-input v-model="model[prop]" minlength="1" placeholder="请填写" maxlength="64"
                                show-word-limit/>
                    </template>
                  </editable-item>
                </el-col>
              </el-row>
              <el-row>
                <el-col :span="20" v-for="bank in model.bankList">
                  <el-col :span="12">
                    <editable-item
                      :editable="editable"
                      label="银行"
                      prop="bankName"
                      :class="!editable ? 'mb10' : ''"
                      label-width="90px"
                    >
                      <template #default="{ prop }">
                        <el-input v-model="bank[prop]" minlength="1" placeholder="请填写" maxlength="64"
                                  show-word-limit/>
                      </template>
                    </editable-item>
                  </el-col>
                  <el-col :span="12">
                    <editable-item
                      :editable="editable"
                      label="卡号"
                      prop="bankCard"
                      :class="!editable ? 'mb10' : ''"
                      label-width="90px"
                    >
                      <template #default="{ prop }">
                        <el-input v-model="bank[prop]" minlength="1" placeholder="请填写" maxlength="64"
                                  show-word-limit/>
                      </template>
                    </editable-item>
                  </el-col>
                </el-col>

                <el-col :span="4" style="text-align: center">
                  <el-button type="primary" @click="addBank">
                    <el-icon style="margin-right: 5px;">
                      <Plus/>
                    </el-icon>
                    新增银行
                  </el-button>
                </el-col>
              </el-row>


              <el-row>
                <el-col :span="12">
                  <editable-item
                    :editable="editable"
                    :model="model"
                    label="默认地址"
                    prop="isDefault"
                    :class="!editable ? 'mb10' : ''"
                    label-width="90px"
                  >
                    <template #default="{ prop }">
                      <el-switch v-model="model[prop]" active-text="是" inactive-text="否"/>
                    </template>
                  </editable-item>

                </el-col>
              </el-row>
            </div>
          </div>

        </el-form>
      </div>
    </template>
    <template #footer>
      <el-button v-show="showSave" type="primary" size="default" :loading="saveLoading" @click="saveData">
        保存
      </el-button>
      <el-button size="default" @click="back">关闭</el-button>
    </template>
  </FormWrapper>
</template>
<script setup>
import {baseEmits} from '@/hooks/useBaseForm'
import {getJwtHeaders} from "@/utils/request";

const emit = defineEmits(baseEmits)

const headers = getJwtHeaders();


const defaultFormData = {
  id: '',
  name: '',
  taxpayerIdentityNumber: '',
  bankName: '',
  bankCard: '',
  phone: '',
  address: '',
  bankList: [],
  isDefault: false
}

const options = {
  defaultFormData,
  getAction: $api.fps.purchasingCompanyApi.getJoinFileById,
  saveAction: $api.fps.purchasingCompanyApi.savePurchasingCompany,
  beforeSave,
  afterOpen,
  afterLoadData,
}

const {
  formWrapper,
  formRef,
  model,
  title,
  loading,
  save,
  open,
  back,
  afterBack,
  saveLoading,
  submit,
  resetForm
} = useBaseForm(
  options,
  emit,
)

const {baseFormRules} = useValidator(formRef, model)
let editable = ref(false)
let showSave = ref(false)

const rules = reactive({})

async function afterOpen(id, formFlag) {
  if (formFlag === Constants.formFlag.VIEW) {
    editable.value = false
  } else {
    editable.value = true
    disabledUploadFlag.value = false;
  }
  showSave.value = editable.value
}

function afterLoadData(id) {

  setFileList(model.fileVOList);
}

function beforeSave() {
  return true
}

async function saveData() {
  const res = await submit();
}


const fileList = ref([]);
const onlyImgUrlList = ref([]);
const disabledUploadFlag = ref(true);


function setFileList(allFileList) {
  _.forEach(allFileList, (file) => {
    fileList.value.push({
      name: file.fileName,
      url: `${process.env.VITE_APP_BASE_API}/companyManage/file/preview.json/${file.id}`,
    });
    onlyImgUrlList.value.push(`${process.env.VITE_APP_BASE_API}/companyManage/file/preview.json/${file.id}`);
  });
}






function formWrapperAfterOpen() {
  fileList.value = [];
}

function thisafterBack() {

  afterBack();
  model.bankList = [];
}

onMounted(() => {
})

function addBank() {

  model.bankList.push({})
}


defineExpose({open})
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

.print-btn-box {
  position: absolute;
  right: 10px;
  top: -2px;
}
</style>
<style>
.eimrg .el-upload.el-upload--picture-card {
  display: flex !important;
}
</style>
