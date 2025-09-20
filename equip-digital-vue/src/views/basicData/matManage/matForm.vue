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
          style="padding: 30px 30px 30px 10px"
        >
          <el-row>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="物料编码" prop="code" label-width="120px">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" disabled />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="物料名称" prop="name">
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
                label="一级品类"
                prop="firstCatId"
                :rules="baseFormRules.select"
              >
                <template #default>
                  <el-select
                    v-model="model.firstCatObj"
                    placeholder="请选择"
                    clearable
                    filterable
                    value-key="name"
                    @change="onLevel1Change"
                  >
                    <el-option
                      v-for="item in level1Options"
                      :key="item.id"
                      :label="item.name"
                      :value="{ id: item.id, name: item.name }"
                    />
                  </el-select>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="二级品类"
                prop="secondCatId"
                :rules="baseFormRules.select"
              >
                <template #default>
                  <el-select
                    v-model="model.secondCatObj"
                    placeholder="请选择"
                    clearable
                    filterable
                    value-key="name"
                    @change="onLevel2Change"
                    @click="onLevel2Click"
                  >
                    <el-option
                      v-for="item in level2Options"
                      :key="item.id"
                      :label="item.name"
                      :value="{ id: item.id, name: item.name }"
                    />
                  </el-select>
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="三级品类"
                prop="thirdCatId"
                :rules="baseFormRules.select"
              >
                <template #default>
                  <el-select
                    v-model="model.thirdCatObj"
                    placeholder="请选择"
                    clearable
                    filterable
                    value-key="name"
                    @click="onLevel3Click"
                    @change="onLevel3Change"
                  >
                    <el-option
                      v-for="item in level3Options"
                      :key="item.id"
                      :label="item.name"
                      :value="{ id: item.id, name: item.name,calculateUnit:item.calculateUnit }"
                    />
                  </el-select>
                </template>
              </editable-item>
            </el-col>
            <!--四级编码-->
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="四级编码" prop="fourLevelCode">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    minlength="1"
                    maxlength="4"
                    oninput="if(value.length>4)value=value.slice(0,4)"
                    placeholder="请填写"
                    disabled
                  />
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="别名" prop="shortName">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="是否标准规格"
                prop="isStandard"
                :rules="baseFormRules.select"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择" @change="handleIsStandardChange">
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
            <el-col :span="6">
              <editable-item
                v-if="model.isStandard === Constants.NO"
                :editable="editable"
                :model="model"
                label-width="90px"
                label="是否包膜"
                prop="isPackaging"
                :rules="baseFormRules.select"
              >
                <template #default="{ prop }">
                  <el-select
                    v-model="model[prop]"
                    :disabled="$utils.isNotEmpty(model.id) && model.isStandard === TRUE"
                    placeholder="请选择"
                    @change="handleIsPackagingChange"
                  >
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
            <!--计量单位-->
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="计量单位" prop="calculateUnit">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" disabled />
                </template>
              </editable-item>
            </el-col>
            <!--计量数量-->
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="计量数量"
                prop="calculateCapacity"
                label-width="90px"
                :rules="!isDisabled ? rules.calculateCapacity : null"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 20, scale: 6 }"
                    placeholder="请填写"
                    minlength="1"
                    :disabled="isDisabled"
                  />
                </template>
              </editable-item>
            </el-col>
            <!--包装单位-->
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="包装单位"
                prop="unit"
                :rules="!isDisabled ? rules.unit : null"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" :disabled="isDisabled" />
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <!--折算数量、单位-->
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="折算单位"
                prop="unifiedUnit"
                :rules="!isDisabled ? rules.unifiedUnit : null"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" :disabled="isDisabled" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="折算数量"
                prop="unifiedCapacity"
                label-width="90px"
                :rules="!isDisabled ? rules.unifiedCapacity : null"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 20, scale: 6 }"
                    placeholder="请填写"
                    minlength="1"
                    :disabled="isDisabled"
                  />
                </template>
              </editable-item>
            </el-col>
            <!--规格、型号-->
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="规格"
                prop="specification"
                :rules="!isDisabled ? rules.specification : null"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12">
              <editable-item :editable="editable" :model="model" label="型号" prop="model">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <!--托盘大小-->
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="托盘大小"
                prop="sizeType"
                :rules="baseFormRules.select"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['MAT_SIZE_TYPE']"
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
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="每托盘层数"
                prop="layers"
                :rules="!isDisabled ? baseFormRules.input : null"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:integer.unsigned="{ precision: 10 }"
                    minlength="1"
                    placeholder="请填写"
                    :disabled="isDisabled"
                  />
                </template>
              </editable-item>
            </el-col>

            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="每层件数"
                prop="piecesPerLayer"
                :rules="!isDisabled ? baseFormRules.input : null"
                label-width="90px"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:integer.unsigned="{ precision: 10 }"
                    minlength="1"
                    placeholder="请填写"
                    :disabled="isDisabled"
                  />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="最高库存"
                prop="maximumStorage"
                label-width="120px"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:integer.unsigned="{ precision: 10 }"
                    minlength="1"
                    placeholder="请填写"
                  />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="最低库存"
                prop="minimumStorage"
                label-width="90px"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:integer.unsigned="{ precision: 10 }"
                    minlength="1"
                    placeholder="请填写"
                  />
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="单价" prop="price" label-width="120px">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 10, scale: 2 }"
                    minlength="1"
                    placeholder="请填写"
                  >
                    <template #append>元</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="保质期" prop="exp" label-width="90px">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:integer.unsigned="{ precision: 4 }"
                    minlength="1"
                    placeholder="请填写"
                  >
                    <template #append>天</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="是否必检"
                prop="mustCheck"
                :rules="baseFormRules.select"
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
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="来源"
                prop="matSource"
                :rules="baseFormRules.select"
                label-width="90px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['MAT_SOURCE']"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="重要物料" prop="active">
                <el-radio-group v-model="model.isImportant" size="default">
                  <el-radio-button v-for="item in codeStore.lists['YES_NO']" :key="item.value" :label="item.value">
                    {{ item.label }}
                  </el-radio-button>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </div>
    </template>
    <template #footer>
      <el-button
        v-show="editable"
        v-permission="[Constants.PERMISSION.EDIT]"
        type="primary"
        :loading="saveLoading"
        @click="save"
      >
        保存
      </el-button>
      <el-button type="primary" plain @click="back()">关闭</el-button>
    </template>
  </FormWrapper>
</template>
<script setup>
import { baseEmits } from '@/hooks/useBaseForm'

const codeStore = useCodeStore()
const route = useRoute()

const emit = defineEmits(baseEmits)

const defaultFormData = {
  calculateCapacity: '',
  calculateUnit: '',
  code: '',
  exp: '',
  firstCatId: '',
  firstCatName: '',
  firstCatObj: {
    label: '',
    value: '',
  },
  fourLevelCode: '',
  id: '',
  isImportant: Constants.NO,
  isPackaging: Constants.NO,
  isStandard: Constants.YES,
  layers: '',
  matSource: '',
  maximumStorage: '',
  minimumStorage: '',
  model: '',
  mustCheck: '',
  name: '',
  packagingLength: '',
  packagingWidth: '',
  piecesPerLayer: '',
  price: '',
  secondCatId: '',
  secondCatName: '',
  secondCatObj: {
    label: '',
    value: '',
  },
  sizeType: '',
  specification: '',
  thirdCatId: '',
  thirdCatName: '',
  thirdCatObj: {
    label: '',
    value: '',
  },
  trayCapacity: '',
  unifiedCapacity: '',
  unifiedUnit: '',
  unit: '',
}

const options = {
  afterLoadData,
  afterOpen,
  beforeSave() {
    if (parseInt(model.maximumStorage) < parseInt(model.minimumStorage)) {
      $utils.messageUtils.onceMessage({
        message: '最低库存只能小于或等于最高库存！',
        type: 'warning',
      })
      return false
    }
    return true
  },
  defaultFormData,
  getAction: $api.base.baseApi.matFindById,
  getSaveData: () => {
    return {
      ...model,
      code: model.id ? model.code : model.fourLevelCode,
    }
  },
  saveAction: $api.base.baseApi.saveBaseMat,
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
const level1Options = ref([])
const level2Options = ref([])
const level3Options = ref([])
const isDisabled = ref(false)
const isRoute = ref(false)
watch(
  () => model.layers,
  (val) => {
    if (val && model.piecesPerLayer) {
      model.trayCapacity = parseInt(val) * parseInt(model.piecesPerLayer)
    }
  },
)

watch(
  () => model.piecesPerLayer,
  (val) => {
    if (val && model.layers) {
      model.trayCapacity = parseInt(model.layers) * parseInt(val)
    }
  },
)
watch(
  () => model.isStandard,
  () => {
    if (model.isStandard === Constants.NO) {
      isDisabled.value = true
      model.piecesPerLayer = ''
      model.layers = ''
      if (model.isPackaging === Constants.NO) {
        model.unit = model.calculateUnit
      }
      model.unifiedUnit = model.calculateUnit
      model.calculateCapacity = '1'
      model.unifiedCapacity = '1'
      nextTick(() => {
        formRef.value?.clearValidate('unit')
        formRef.value?.clearValidate('unifiedUnit')
        formRef.value?.clearValidate('calculateCapacity')
        formRef.value?.clearValidate('unifiedCapacity')
        formRef.value?.clearValidate('specification')
      })
    } else {
      isDisabled.value = false
    }
  },
  { deep: true },
)

watch(
  () => model.calculateUnit,
  () => {
    if (model.isStandard === Constants.NO) {
      if (model.isPackaging !== Constants.YES) {
        model.unit = model.calculateUnit
      }
      model.unifiedUnit = model.calculateUnit
    }
  },
  { deep: true },
)

watch(
  () => model.sizeType,
  (val) => {
    if (val) {
      const list = codeStore.lists['MAT_SIZE_TYPE']
      let sizeType = ''
      list.forEach((item) => {
        if (model.sizeType === item.value) {
          sizeType = item.label.replace('m', '').split('*')
        }
      })
      model.packagingLength = sizeType[0]
      model.packagingWidth = sizeType[1]
    } else {
      model.packagingLength = ''
      model.packagingWidth = ''
    }
  },
)
async function afterOpen(id, formFlag) {
  editable.value = formFlag !== Constants.formFlag.VIEW
  await loadLevelOptions({ level: '1', parentId: null })
  if (Constants.formFlag.ADD && route.query.thirdCatId && isRoute.value) {
    model.name = route.query.thirdCatName
    model.firstCatId = route.query.firstCatId
    model.firstCatName = route.query.firstCatName
    model.secondCatId = route.query.secondCatId
    model.secondCatName = route.query.secondCatName
    model.thirdCatId = route.query.thirdCatId
    model.thirdCatName = route.query.thirdCatName
    model.calculateUnit = route.query.calculateUnit
  }

  if (model.firstCatId) {
    model.firstCatObj = {
      label: model.firstCatName,
      value: model.firstCatId,
    }
  }
  if (model.secondCatId) {
    model.secondCatObj = {
      label: model.secondCatName,
      value: model.secondCatId,
    }
  }
  if (model.thirdCatId) {
    model.thirdCatObj = {
      label: model.thirdCatName,
      value: model.thirdCatId,
    }
  }

  if (model.isImportant === null) {
    model.isImportant = Constants.NO
  }
}
async function afterLoadData(id) {
  if (id) {
    const vo1 = { level: '2', parentId: model.firstCatId }
    await loadLevelOptions(vo1)
    const vo2 = { level: '3', parentId: model.secondCatId }
    await loadLevelOptions(vo2)
    const code = model.firstCatCode + model.secondCatCode + model.thirdCatCode
    model.fourLevelCode = model.code.split(code)[1]
  }
}

const numberValidator = (rule, value, callback) => {
  if (value) {
    if (value === 0 || value === '0') {
      return callback(new Error('不能为0！'))
    }
  }
  callback()
}

// const checkFourLevelCode = (rule, value, callback) => {
//   if (value) {
//     if (value.length !== 4) {
//       return callback(new Error('请输入4位编码！'))
//     }
//   }
//   callback()
// }
const rules = computed(() => {
  return {
    calculateCapacity: [
      { message: '请填写', required: !isDisabled.value, trigger: 'blur' },
      { trigger: 'blur', validator: numberValidator },
    ],
    // fourLevelCode: [
    //   { required: true, message: '请填写', trigger: 'blur' },
    //   { validator: checkFourLevelCode, trigger: 'blur' }
    // ],
    calculateUnit: [
      { message: '请填写', required: true, trigger: 'blur' },
      { trigger: 'blur', validator: numberValidator },
    ],
    specification: { message: '请填写', required: !isDisabled.value, trigger: ['blur', 'change'] },
    unifiedCapacity: [
      { message: '请填写', required: !isDisabled.value, trigger: 'blur' },
      { trigger: 'blur', validator: numberValidator },
    ],
    unifiedUnit: [
      { message: '请填写', required: !isDisabled.value, trigger: 'blur' },
      { trigger: 'blur', validator: numberValidator },
    ],
    unit: [
      { message: '请填写', required: !isDisabled.value, trigger: 'blur' },
      { trigger: 'blur', validator: numberValidator },
    ],
  }
})

async function loadLevelOptions(obj) {
  const vo = { level: obj.level, parentId: obj.parentId }
  const res = await $api.base.baseApi.getCategoryList(vo)
  switch (obj.level) {
    case '1':
      level1Options.value = res
      break
    case '2':
      level2Options.value = res
      break
    case '3':
      level3Options.value = res
      break
    default:
      level3Options.value = []
  }
}
function onLevel1Change(val) {
  if (val) {
    model.firstCatId = val.id
  } else {
    model.firstCatId = ''
  }
  model.secondCatId = ''
  model.thirdCatId = ''
  model.thirdCatName = ''
  level2Options.value = []
  model.secondCatObj = {
    label: '',
    value: '',
  }
  level3Options.value = []
  model.thirdCatObj = {
    label: '',
    value: '',
  }
  model.name = model.thirdCatName
}

function onLevel2Change(val) {
  if (val) {
    model.secondCatId = val.id
  } else {
    model.secondCatId = ''
  }
  model.thirdCatId = ''
  model.thirdCatName = ''
  model.name = model.thirdCatName
  level3Options.value = []
  model.thirdCatObj = {
    label: '',
    value: '',
  }
}
async function onLevel2Click() {
  if (_.isEmpty(model.firstCatId)) {
    level2Options.value = []
    model.secondCatId = ''
    model.secondCatObj = {
      label: '',
      value: '',
    }
    level3Options.value = []
    model.thirdCatId = ''
    model.thirdCatName = ''
    model.thirdCatObj = {
      label: '',
      value: '',
    }
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  const vo = { level: '2', parentId: model.firstCatId }
  await loadLevelOptions(vo)
}

function onLevel3Change(val) {
  if (val) {
    model.thirdCatId = val.id
    model.thirdCatName = val.name
    model.calculateUnit = val.calculateUnit
  } else {
    model.thirdCatId = ''
    model.thirdCatName = ''
    model.calculateUnit = ''
  }
  model.name = model.thirdCatName
}
async function onLevel3Click() {
  if (_.isEmpty(model.firstCatId)) {
    level2Options.value = []
    model.secondCatId = ''
    model.secondCatObj = {
      label: '',
      value: '',
    }
    level3Options.value = []
    model.thirdCatId = ''
    model.thirdCatObj = {
      label: '',
      value: '',
    }
    return $utils.messageUtils.onceMessage({
      message: '一级品类不能为空！',
      type: 'warning',
    })
  }
  if (_.isEmpty(model.secondCatId)) {
    level3Options.value = []
    model.thirdCatId = ''
    model.thirdCatObj = {
      label: '',
      value: '',
    }
    return $utils.messageUtils.onceMessage({
      message: '二级品类不能为空！',
      type: 'warning',
    })
  }
  const vo = { level: '3', parentId: model.secondCatId }
  await loadLevelOptions(vo)
}
function open(id, flag, routeFlag) {
  isRoute.value = routeFlag === 'route'
  baseOpen(id, flag)
}
function handleIsStandardChange(value) {
  if (value === Constants.YES) {
    model.isPackaging = Constants.NO
  }
}
function handleIsPackagingChange(value) {
  if (value === Constants.YES) {
    model.unit = '箱'
  } else {
    model.unit = model.calculateUnit
  }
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
