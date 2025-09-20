<template>
  <el-upload
    ref="uploadRef"
    class="vt"
    style="display: inline-block; margin-left: 10px; line-height: 28px"
    :action="importAction"
    :auto-upload="autoUpload"
    :show-file-list="showFileList"
    accept="application/vnd.ms-excel"
    :on-success="importDone"
    :data="formData"
    :before-upload="beforeUpload"
    :on-change="handleChange"
    :headers="$api.commonApi.getJwtHeaders()"
  >
    <el-button class="btn-upload" :type="type" :plain="plain" :size="size" :icon="icon">{{ buttonText }}</el-button>
  </el-upload>
</template>
<script lang="ts">
export default {
  name: 'ImportButton',
}
</script>
<script setup lang="ts">
const emit = defineEmits(['import-success', 'import-error', 'import-completed', 'import-change'])

const props = defineProps({
  action: {
    type: String,
    default: '',
  },
  type: {
    type: String,
    default: 'primary',
  },
  size: {
    type: String,
    default: 'small',
  },
  icon: {
    type: String,
    default: 'Upload',
  },
  buttonText: {
    type: String,
    default: '导入',
  },
  showFileList: {
    type: Boolean,
    default: false,
  },
  plain: {
    type: Boolean,
    default: true,
  },
  formData: {
    type: Object,
    default: () => {},
  },
  beforeUpload: {
    type: Function,
    default: () => {},
  },
  autoUpload: {
    type: Boolean,
    default: true,
  },
})
const uploadRef = ref(null)
const importAction = computed(() => {
  return $api.commonApi.API_PREFIX + props.action
})

function importDone(res) {
  $utils.messageUtils
    .showResponseMessage(res)
    .then((res) => {
      emit('import-success', res)
    })
    .catch((res) => {
      emit('import-error', res)
    })
    .finally((res) => {
      emit('import-completed', res)
    })
}
function handleChange(file, filelist) {
  emit('import-change', file, filelist)
}
const submitUpload = () => {
  if (!props.autoUpload) {
    uploadRef.value!.submit()
  }
}
defineExpose({ submitUpload })
</script>
