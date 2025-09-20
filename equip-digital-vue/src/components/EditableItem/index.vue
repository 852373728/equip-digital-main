<!--suppress JSCheckFunctionSignatures -->
<template>
  <el-form-item
    class="edit-item"
    v-bind="$attrs"
    :label="displayLabel"
    :prop="prop"
    :rules="customRules"
    :label-width="labelWidth"
  >
    <slot v-if="editable" :prop="prop" :prop-name="propName" :code-list="codeList" :unit="unit"></slot>
    <slot v-else-if="slots.content" name="content" :prop="prop" :unit="unit"></slot>
    <tooltip-over v-else :content="content" :unit="unit" />
  </el-form-item>
</template>
<script lang="ts">
export default {
  name: 'EditableItem',
}
</script>
<script setup lang="ts">
const slots = useSlots()
const store = useStore()

const props = defineProps({
  code: {
    default: '',
    type: String,
  },
  editable: {
    default: true,
    type: Boolean,
  },
  label: {
    default: '',
    type: String,
  },
  labelWidth: {
    default: '',
    type: String,
  },
  model: {
    default: () => ({}),
    type: Object,
  },
  prop: {
    default: '',
    type: String,
  },
  propName: {
    default: '',
    type: String,
  },
  rules: {
    default: () => [],
    type: [Object, Array],
  },
  unit: {
    default: '',
    type: String,
  },
})

const content = computed(() => {
  if ($utils.isNotEmpty(props.propName)) {
    return props.model[props.propName]
  }
  if ($utils.isNotEmpty(props.code)) {
    return store.code.maps[props.code][props.model[props.prop]]
  }
  if (props.prop.includes('.')) {
    return getDescendantProp(props.model, props.prop)
  }
  return props.model[props.prop]?.toString()
})

const codeList = computed(() => store.code.lists[props.code])

const displayLabel = computed(() => ($utils.isEmpty(props.label) ? '' : props.label + ':'))

const customRules = computed(() => (props.editable ? props.rules : []))

function getDescendantProp(obj, desc) {
  const arr = desc.split('.')
  // noinspection StatementWithEmptyBodyJS
  while (arr.length && (obj = obj[arr.shift()]));
  return obj
}
</script>
