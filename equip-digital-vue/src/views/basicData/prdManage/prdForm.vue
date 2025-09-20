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
              <editable-item :editable="editable" :model="model" label="产品简称" prop="shortName">
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="一级品类"
                prop="firstCatId"
                :rules="baseFormRules.select"
              >
                <template #default>
                  <el-select v-model="model.firstCatObj" placeholder="请选择" clearable disabled value-key="label">
                    <el-option v-for="item in level1Options" :key="item.id" :label="item.name" :value="item" />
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
                    :disabled="model.id"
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
                    :disabled="model.id"
                    value-key="name"
                    @click="onLevel3Click"
                    @change="onLevel3Change"
                  >
                    <el-option
                      v-for="item in level3Options"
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
            <!--包装单位-->
            <el-col :span="12">
              <editable-item
                :editable="editable"
                :model="model"
                label="包装单位"
                prop="unit"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" disabled minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="产品规格"
                prop="specification"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input v-model="model[prop]" minlength="1" placeholder="请填写" />
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="占用体积"
                prop="occupyArea"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 10, scale: 10 }"
                    placeholder="请填写"
                  >
                    <template #append>m³</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="每吨几箱"
                prop="boxesPerTon"
                :rules="baseFormRules.input"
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
                label="每箱数量"
                prop="piecesPerBox"
                :rules="baseFormRules.input"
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
                label="每托盘层数"
                prop="layers"
                :rules="baseFormRules.input"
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
                label="每层件数"
                prop="piecesPerLayer"
                :rules="baseFormRules.input"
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
                label="价格结构"
                prop="priceStruct"
                :rules="baseFormRules.select"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['PRICE_STRUCT']"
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
                label="产品类型"
                prop="prdType"
                :rules="baseFormRules.select"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['PRD_TYPE']"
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
                label="产品结构"
                prop="prdStruct"
                :rules="baseFormRules.select"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['PRD_STRUCT']"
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
                label="生产线结构"
                prop="lineStruct"
                :rules="baseFormRules.select"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['LINE_STRUCT']"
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
                label="锁定时长"
                prop="lockHour"
                :rules="baseFormRules.input"
              >
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 10, scale: 2 }"
                    minlength="1"
                    placeholder="请填写"
                  >
                    <template #append>小时</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="保质期" prop="exp">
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
              <editable-item :editable="editable" :model="model" label="净重" prop="netWeight">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal="{ precision: 12, scale: 6 }"
                    minlength="1"
                    placeholder="请填写"
                  ></el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="毛重" prop="roughWeight">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal="{ precision: 12, scale: 6 }"
                    minlength="1"
                    placeholder="请填写"
                  ></el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="最高库存" prop="maximumStorage">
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
              <editable-item :editable="editable" :model="model" label="最低库存" prop="minimumStorage">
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
              <editable-item :editable="editable" :model="model" label="选购下限" prop="lowerPur">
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
              <editable-item :editable="editable" :model="model" label="选购上限" prop="upperPur">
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
                label="建议零售价"
                prop="listPrice"
                label-width="100px"
              >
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
              <editable-item :editable="editable" :model="model" label="出厂价" prop="factoryPrice">
                <template #default="{ prop }">
                  <el-input
                    v-model="model[prop]"
                    v-numeric:decimal.unsigned="{ precision: 10, scale: 2 }"
                    minlength="1"
                    placeholder="请填写"
                  >
                    <template #append>元/箱</template>
                  </el-input>
                </template>
              </editable-item>
            </el-col>
            <el-col :span="6">
              <editable-item :editable="editable" :model="model" label="标准成本" prop="price">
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
              <editable-item :editable="editable" :model="model" label="关联半成品" prop="matId">
                <template #default="{ prop }">
                  <paging-select
                    v-model="model[prop]"
                    v-model:label="model.matName"
                    placeholder="请选择"
                    action-url="/base/mat/getMatPage.json"
                    option-value-field="id"
                    option-label-field="name"
                    @change="matChange($event)"
                  >
                    <template #optionContent="{ item }">
                      {{ item.label }}
                      <label v-if="item.specification">({{ item.specification }})</label>
                    </template>
                  </paging-select>
                </template>
              </editable-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="6">
              <editable-item
                :editable="editable"
                :model="model"
                label="状态"
                prop="status"
                :rules="baseFormRules.select"
                label-width="100px"
              >
                <template #default="{ prop }">
                  <el-select v-model="model[prop]" placeholder="请选择">
                    <el-option
                      v-for="item in codeStore.lists['IS_ACTIVE']"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </template>
              </editable-item>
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

const route = useRoute()
const codeStore = useCodeStore()
const emit = defineEmits(baseEmits)

const defaultFormData = {
  boxesPerTon: '',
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
  layers: '',
  listPrice: '',
  matId: '',
  matName: '',
  maximumStorage: '',

  minimumStorage: '',

  model: '',
  // packagingLength: '',
  // packagingWidth: '',
  mustCheck: '',
  name: '',
  piecesPerBox: '',
  piecesPerLayer: '',
  price: '',
  secondCatId: '',
  secondCatName: '',
  secondCatObj: {
    label: '',
    value: '',
  },
  shortName: '',
  specification: '',
  status: Code.IS_ACTIVE._1,
  thirdCatId: '',
  thirdCatName: '',
  thirdCatObj: {
    label: '',
    value: '',
  },
  trayCapacity: '',
  unit: '件',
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
  getAction: $api.base.baseApi.prdFindById,
  getSaveData: () => {
    return {
      ...model,
      code: model.id ? model.code : model.fourLevelCode,
    }
  },
  saveAction: $api.base.baseApi.saveBasePrd,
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
const isRoute = ref(false)
const rules = reactive({})
const level1Options = ref([])
const level2Options = ref([])
const level3Options = ref([])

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

async function afterOpen(id, formFlag) {
  editable.value = formFlag !== Constants.formFlag.VIEW
  model.firstCatId = codeStore.lists['PRD_FIRST_CAT_ID'][0].value
  await loadLevelOptions({ level: '1', parentId: null })

  if (Constants.formFlag.ADD && route.query.thirdCatId && isRoute.value) {
    model.name = route.query.thirdCatName
    model.firstCatId = route.query.firstCatId
    model.firstCatName = route.query.firstCatName
    model.secondCatId = route.query.secondCatId
    model.secondCatName = route.query.secondCatName
    model.thirdCatId = route.query.thirdCatId
    model.thirdCatName = route.query.thirdCatName
  }
  level1Options.value.forEach((item) => {
    if (item.id === model.firstCatId) {
      model.firstCatObj = {
        label: item.name,
        value: item.id,
      }
    }
  })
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
}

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

function onLevel3Change(val) {
  if (val) {
    model.thirdCatId = val.id
    model.thirdCatName = val.name
  } else {
    model.thirdCatId = ''
    model.thirdCatName = ''
  }
  model.name = model.thirdCatName
}
async function onLevel2Click() {
  const vo = { level: '2', parentId: model.firstCatId }
  await loadLevelOptions(vo)
}

async function onLevel3Click() {
  if (_.isEmpty(model.secondCatId)) {
    model.thirdCatId = ''
    level3Options.value = []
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
function matChange(val) {
  model.matId = val.id || ''
  model.matName = val.name || ''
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
