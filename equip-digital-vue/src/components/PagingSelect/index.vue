<template>
  <div class="el-select-box">
    <el-tooltip :content="label" :disabled="isTooltipDisabled || !showOverflowTooltip" placement="bottom">
      <el-select
        ref="selectRef"
        v-model="value"
        v-bind="$attrs"
        :placeholder="placeholder"
        :style="'width:100%;max-height:' + maxHeight"
        :multiple="multiple"
        filterable
        :reserve-keyword="false"
        :clearable="clearable"
        :filter-method="dataFilter"
        remote-show-suffix
        remote
        :remote-method="filter"
        :popper-class="showPagination ? popperClass + ' paging-select-popover' : ''"
        @visible-change="handleVisibleChange"
        @change="handleSelectChange"
      >
        <el-option v-for="item in visibleSelectOptions" :key="item.value" :label="item.label" :value="item">
          <slot v-if="slots.optionContent" name="optionContent" :item="item"></slot>
        </el-option>
        <div v-if="showPagination" class="pagination pl20">
          <!--suppress TypeScriptValidateTypes -->
          <el-pagination
            v-model:current-page="pageInfo.currentPage"
            small
            class="tc"
            background
            layout="total, prev, pager, next"
            :page-size="pageInfo.pageSize"
            :page-count="pageCount"
            :pager-count="pagerCount"
            :total="total"
            @size-change="changeSize"
            @current-change="handleCurrentChange"
            @prev-click="fetchPrev"
            @next-click="fetchNext"
          />
        </div>
      </el-select>
    </el-tooltip>
  </div>
</template>
<script lang="ts">
export default {
  name: 'PagingSelect',
}
</script>
<script setup lang="ts">
const slots = useSlots()

const props = defineProps({
  modelValue: {
    type: [String, Object],
    default: '',
  },
  label: {
    type: String,
    default: '',
  },
  valueType: {
    type: String,
    default: Constants.PAGING_SELECT_VALUE_COMMA,
  },
  placeholder: {
    type: String,
    default: '请选择',
  },
  actionUrl: {
    type: String,
    default: '',
  },
  action: {
    type: Function,
    default: null,
  },
  optionValueField: {
    type: String,
    default: '',
  },
  optionLabelField: {
    type: String,
    default: '',
  },
  condition: {
    type: Object,
    default: () => ({}),
  },
  processData: {
    type: Function,
    default: null,
  },
  clearable: {
    type: Boolean,
    default: true,
  },
  multiple: {
    type: Boolean,
    default: false,
  },
  autoFetch: {
    type: Boolean,
    default: false,
  },
  size: {
    type: String,
    default: 'small',
  },
  height: {
    type: [Number, String],
    default: 200,
  },
  showPagination: {
    type: Boolean,
    default: true,
  },
  beforeChange: {
    type: Function,
    default: null,
  },
  beforeOpen: {
    type: Function,
    default: null,
  },
  showOverflowTooltip: {
    type: Boolean,
    default: false,
  },
  popperClass: {
    type: String,
    default: '',
  },
  pagerCount: {
    type: Number,
    default: 5,
  },
})

const { showPagination, condition } = toRefs(props)

const emit = defineEmits(['update:modelValue', 'update:label', 'change'])

const selectRef = ref()
const objectValue = ref(null)
const loading = ref(false)
const pageCount = ref(1)
const total = ref(0)
const selectOptions = ref([])
const selectFocusVisible = ref(false)
const needReload = ref(false)
const isTooltipDisabled = ref(true)
const popperClassDiv = ref('')

const pageInfo = reactive({
  condition: {},
  pageSize: showPagination.value ? 10 : -1,
  currentPage: 1,
})

const visibleSelectOptions = computed(() => _.filter(selectOptions.value, (item) => !item.invisible))

watch(
  () => props.modelValue,
  () => {
    if (!props.multiple) {
      objectValue.value = {
        value: props.modelValue,
        label: props.label,
      }
      return
    }
    if ($utils.isEmpty(props.modelValue)) {
      objectValue.value = null
      return
    }
    const valueList =
      props.valueType === Constants.PAGING_SELECT_VALUE_COMMA ? props.modelValue.split(',') : props.modelValue
    const labelList = props.label.split(',')

    objectValue.value = _.map(valueList, (value, idx) => {
      return {
        value,
        label: labelList[idx],
      }
    })
  },
  { immediate: true },
)

watch(
  () => props.actionUrl,
  (newVal, oldVal) => {
    if (!_.isEqual(newVal, oldVal)) {
      needReload.value = true
    }
  },
)
watch(
  () => props.label,
  () => {
    isTooltipDisabled.value = !(!props.multiple && props.label)
  },
  { immediate: true },
)
const value = computed({
  get: () => {
    return objectValue.value
  },
  set: (val) => {
    if (props.multiple) {
      emit(
        'update:modelValue',
        props.valueType === Constants.PAGING_SELECT_VALUE_COMMA ? _.map(val, 'value').join(',') : _.map(val, 'value'),
      )
      emit('update:label', _.map(val, 'label').join(','))
    } else {
      emit('update:modelValue', val.value)
      emit('update:label', val.label)
    }
  },
})

const maxHeight = computed(() => {
  if (_.isNumber(props.height)) {
    return props.height + 'px'
  }
  return props.height
})

const showEmptyTip = computed(() => selectOptions.value.length === 0 && selectFocusVisible.value)

watch(
  () => condition.value,
  (newVal, oldVal) => {
    if (!_.isEqual(newVal, oldVal)) {
      pageInfo.condition = _.cloneDeep(newVal)
      selectOptions.value = []
    }
  },
  { deep: true, immediate: true },
)

onMounted(async () => {
  if (props.autoFetch) {
    await filter()
  }
})

/**
 * 加载下拉页面
 * */
async function loadSelectPage() {
  let res = {} as Http.TPageRes
  if ($utils.isNotEmpty(props.actionUrl)) {
    res = (await $api.commonApi.getPage(props.actionUrl, pageInfo.condition, pageInfo)) as Http.TPageRes
  } else if (typeof props.action === 'function') {
    res = await props.action(pageInfo.condition)
    if (!_.has(res, 'records')) {
      res = { records: res as any[] }
    }
  }
  loading.value = true
  if ($utils.isResponseResult(res) && (res as Http.IResponseResult).success === false) {
    return $utils.messageUtils.showResponseMessage(res)
  }
  let list = res.records
  if (typeof props.processData === 'function') {
    list = props.processData(res.records)
  }
  selectOptions.value = _.map(list, (item) =>
    _.assign(item, {
      value: item[props.optionValueField],
      label: item[props.optionLabelField],
    }),
  )
  /* console.log('selectOptions.value', selectOptions.value)*/
  total.value = res.totalRecord
  pageCount.value = res.totalPage
  loading.value = false
  await nextTick(() => {
    if (selectRef.value.scrollbar) {
      selectRef.value.scrollbar.setScrollTop(0)
    }
  })
}
watch(
  () => showEmptyTip.value,
  (newVal, oldVal) => {
    popperClassDiv.value = props.popperClass === '' ? 'paging-select-popover' : props.popperClass
    if (newVal) {
      if (jq('.' + popperClassDiv.value).is(':hidden')) {
        jq('body').append('<div class="paging-select-empty-con"><p>无数据</p><i class="arrow"></i></div>')
        jq('.paging-select-empty-con').css({
          position: 'fixed',
          width: selectRef.value.$el.getBoundingClientRect().width,
          top: selectRef.value.$el.getBoundingClientRect().top + 40,
          left: selectRef.value.$el.getBoundingClientRect().left,
        })
      }
    } else {
      jq('body').find('.paging-select-empty-con').remove()
    }
  },
)
/**
 * 聚焦
 * */
async function handleVisibleChange(visible) {
  if (visible && _.isFunction(props.beforeOpen) && !props.autoFetch) {
    const result = await props.beforeOpen()
    if (!result) {
      return
    }
  }
  if (needReload.value) {
    await filter()
    needReload.value = false
  }
  if (visible && pageInfo.condition[props.optionLabelField] !== '') {
    if (selectRef.value.query === '' || !props.multiple) {
      await filter()
    }
  }
  selectFocusVisible.value = visible
}
function handleSelectChange(val) {
  emit('change', val)
}
async function filter(keyword = '') {
  jq('body').find('.paging-select-empty-con').remove()
  pageInfo.condition[props.optionLabelField] = keyword
  pageInfo.currentPage = 1
  if (!props.showPagination && selectOptions.value.length > 0) {
    return _.each(selectOptions.value, (item) => {
      item.invisible = !_.includes(item.label, keyword)
    })
  }
  await loadSelectPage()
}

/**
 * 下一页
 * */
async function fetchNext() {
  await loadSelectPage()
}

/**
 * 上一页
 * */
async function fetchPrev() {
  await loadSelectPage()
}

/**
 * 翻页
 * */
async function handleCurrentChange(page) {
  if (showPagination.value) {
    pageInfo.currentPage = page
    await loadSelectPage()
  }
}

/**
 * 更改页条
 * */
async function changeSize(limit) {
  pageInfo.pageSize = limit
  await loadSelectPage()
}
async function dataFilter(data) {
  pageInfo.condition[props.optionLabelField] = data
  pageInfo.currentPage = 1
  await loadSelectPage()
}

defineExpose({ selectOptions, loadSelectPage })
</script>
<style rel="stylesheet/scss" lang="scss" scoped>
:deep(.el-select-dropdown .el-select-dropdown__item.selected) {
  background: transparent !important;
}
.option-con {
  &::-webkit-scrollbar-track-piece {
    background: #d3dce6;
  }
  &::-webkit-scrollbar {
    width: 6px;
  }
  &::-webkit-scrollbar-thumb {
    border-radius: 20px;
    background: #99a9bf;
  }
}
.el-select-box {
  position: relative;
  .el-select {
    vertical-align: top;
    :deep(.el-input__inner) {
      height: 28px !important;
    }
  }
}
</style>
<style rel="stylesheet/scss" lang="scss">
.paging-select-popover {
  min-width: 350px;
  .el-scrollbar {
    padding-bottom: 40px;
  }
  .pagination {
    position: absolute;
    left: 0;
    bottom: 10px;
    margin-top: 0;
    width: 100%;
  }
}
.paging-select-empty-con {
  position: absolute;
  left: 0;
  top: calc(100% + 10px);
  z-index: 200;
  border: 1px solid var(--el-border-color-light);
  width: 100%;
  height: 40px;
  background: var(--el-color-white);
  box-shadow: var(--el-box-shadow-light);
  animation: select-height-move 0.2s;
  p {
    margin: 0;
    padding: 10px 0;
    text-align: center;
    font-size: 12px;
    color: var(--el-text-color-secondary);
  }
  .arrow {
    position: absolute;
    left: 50%;
    top: -5px;
    z-index: 1;
    margin-left: -5px;
    width: 10px;
    height: 10px;
    &::before {
      position: absolute;
      right: 0;
      z-index: -1;
      box-sizing: border-box;
      border: 1px solid var(--el-border-color-light);
      border-right-color: transparent !important;
      border-bottom-color: transparent !important;
      border-top-left-radius: 2px;
      width: 10px;
      height: 10px;
      background: var(--el-color-white);
      content: ' ';
      transform: rotate(45deg);
    }
  }
}
@keyframes select-height-move {
  from {
    height: 0;
    opacity: 0;
  }
  to {
    height: 44px;
    opacity: 1;
  }
}
</style>
