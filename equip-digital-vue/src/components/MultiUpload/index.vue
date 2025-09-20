<!--suppress HtmlUnknownAttribute, HtmlUnknownTag -->
<template>
  <el-upload
    ref="uploadRef"
    v-loading="loading"
    v-bind="$attrs"
    element-loading-text="正在上传文件，请稍候..."
    element-loading-background="rgba(255, 255, 255, 0.9)"
    class="multi-upload"
    :action="$api.commonApi.uploadUrl"
    :before-upload="beforeUpload"
    :on-success="handleUploadSuccess"
    :on-error="handleUploadError"
    :on-remove="handleUploadRemove"
    :on-preview="downloadFile"
    :on-progress="handleUploadProgress"
    :data="formData"
    :multiple="multiple"
    :limit="limit"
    :file-list="files"
    :accept="accept"
    size="small"
    :disabled="disabled || !uploadEnabled"
    :headers="getJwtHeaders()"
  >
    <template #default>
      <div class="flex">
        <div v-if="uploadEnabled" class="">
          <el-button
            ref="btnUpload"
            type="primary"
            size="small"
            :disabled="disabled || !uploadEnabled"
            @click="onUploadButtonClick"
          >
            <el-icon style="margin-left: -5px"><Upload /></el-icon>
            <span class="ml5">{{ buttonName }}</span>
          </el-button>
        </div>
        <div
          v-if="fileTip"
          class="upload-tip flex1"
          :style="fileExplain === '' ? 'margin-top:5px;' : 'margin-top: -3px;'"
        >
          <span class="el-upload__tip">{{ fileTip }}</span>
          <template v-if="showRequiredTip">
            <span v-if="required" style="color: red">（必传）</span>
            <span v-else>（非必传）</span>
          </template>
          <p v-if="fileExplain !== ''">{{ fileExplain }}</p>
        </div>
      </div>
    </template>
    <template #file="{ file }">
      <div class="flex">
        <a class="file-item-name flex1" :class="deletable ? 'full-handle' : ''" style="cursor: default">
          <div class="file-name" :title="file.name">
            <el-icon class="name-icon"><Document /></el-icon>
            <span>{{ file.name }}</span>
          </div>
        </a>
        <div class="handle">
          <el-icon v-if="deletable" class="handle-icon fl" @click="handleRemoveFile(file)"><Close /></el-icon>
          <span class="ml5 mr5 fl">(</span>
          <el-link class="handle-txt fl vt" type="primary" @click="downloadFile(file)">下载</el-link>
          <el-link
            v-if="showPreview(file)"
            class="handle-txt ml10 fl vt"
            type="primary"
            target="_blank"
            :href="getPreviewUrl(file)"
          >
            预览
          </el-link>
          <span class="ml5 fl">)</span>
        </div>
      </div>
      <el-progress
        v-if="$utils.isEmpty(file.id)"
        style="top: 35px"
        :text-inside="false"
        :stroke-width="10"
        :percentage="percentage"
        :show-text="false"
        status="success"
      >
        <span>{{ file.name }}</span>
      </el-progress>
    </template>
  </el-upload>
</template>
<script lang="ts">
export default {
  name: 'MultiUpload',
}
</script>
<script setup lang="ts">
import { getToken } from '@/utils/auth'

interface IFile {
  id: string
  fileName: string
  name: string
  fileType: string
}

const emit = defineEmits(['before-upload', 'upload-success', 'upload-remove-success', 'upload-error'])

const props = defineProps({
  formData: {
    type: Object,
    default: () => ({
      bizId: '',
      bizType: '',
    }),
  },
  fileList: {
    type: Array,
    default: () => [],
  },
  accept: {
    type: String,
    default: '',
  },
  fileTip: {
    type: [String, Boolean],
    default: '',
  },
  fileExplain: {
    type: String,
    default: '',
  },
  buttonName: {
    type: String,
    default: '点击上传',
  },
  showUploadButton: {
    type: Boolean,
    default: true,
  },
  autoFetch: {
    type: Boolean,
    default: false,
  },
  multiple: {
    type: Boolean,
    default: true,
  },
  showRequiredTip: {
    type: Boolean,
    default: false,
  },
  required: {
    type: Boolean,
    default: false,
  },
  limit: {
    type: Number,
    default: 999,
  },
  deletable: {
    type: Boolean,
    default: true,
  },
  disabled: {
    type: Boolean,
    default: false,
  },
  fileListStyle: {
    type: Object,
    default: () => ({}),
  },
})

const { formData, fileList } = toRefs(props)

const files = ref([])
const uploadRef = ref(null)
const loading = ref(false)
const percentage = ref(0)

const uploadEnabled = computed(() => props.showUploadButton && props.limit > files.value.length)

watchEffect(() => {
  files.value = _.map(fileList.value, (file: IFile) => {
    return {
      id: file.id,
      name: $utils.isEmpty(file.name) ? file.fileName : file.name,
      url: `${$api.commonApi.downloadUrl}?id=${file.id}`,
      fileType: file.fileType,
    }
  })
})

watch(
  () => formData.value.bizId,
  () => {
    if (props.autoFetch && $utils.isNotEmpty(formData.value.bizId) && files.value.length === 0) {
      loadFileList()
    }
  },
  { immediate: true },
)

function showPreview(file) {
  if (file.raw !== undefined) {
    console.log('file.raw', file.raw)
    return _.includes(['image/jpeg', 'image/png', 'application/pdf'], file.raw.type)
  }
  return _.includes(['JPG', 'JPEG', 'PNG', 'PDF'], file.fileType)
}
async function loadFileList() {
  const list = await $api.file.fileApi.findFileList(formData.value)
  files.value = _.map(list, (file) => {
    return {
      id: file.id,
      name: file.fileName,
    }
  })
  console.log('files.value', files.value)
}

async function handleRemoveFile(file) {
  await $utils.messageUtils.confirm('确定删除该文件吗?')
  const res = await $api.commonApi.removeFile(file.id)
  await $utils.messageUtils.showResponseMessage(res)
  await uploadRef.value.handleRemove(file, null)
}

function beforeUpload() {
  emit('before-upload')
  loading.value = true
  return true
}

async function handleUploadSuccess(res, file, uploadFiles) {
  try {
    await $utils.messageUtils.showResponseMessage(res).catch((e) => {
      throw e
    })
    if (res.success) {
      _.find(uploadFiles, { uid: file.uid }).id = res.info.id
      emit('upload-success', { file, uploadFiles, formData })
    }
  } catch (e) {
    await uploadRef.value.handleRemove(file, null)
    console.error(e)
  } finally {
    loading.value = false
    percentage.value = 0
  }
}

async function handleUploadError(error) {
  loading.value = false
  await $utils.messageUtils.showResponseErrorMessage(`上传失败！${JSON.parse(error.message).message}`)
  emit('upload-error')
}

function handleUploadRemove(file, uploadFiles) {
  emit('upload-remove-success', { file, uploadFiles, formData })
}

function handleUploadProgress(e) {
  percentage.value = e.percent
}

async function downloadFile(file) {
  await $api.commonApi.downloadFile(file.id)
}
function getPreviewUrl(file) {
  return $utils.getApiUrl() + '/file/preview.json?id=' + file.id
}
async function onUploadButtonClick() {
  if (_.isEmpty(formData.value.bizId)) {
    /* const res = await this.baseForm.save();
    if (res && res.success) {
      this.$nextTick(() => {
        this.$refs.upload.$refs['upload-inner'].handleClick();
      });
    }*/
  }
}

/**
 * 额外的jwt headers参数
 */
const getJwtHeaders = () => {
  const headers = {
    'Global-Device-UUID': $utils.auth.getFpId(),
    'Global-Device': 'web',
    'Global-Version': '1',
  }
  const token = getToken()
  if (token) {
    Object.assign(headers, { Authorization: token })
  }
  return headers
}
defineExpose({ loadFileList, uploadFiles: files })
</script>
<style rel="stylesheet/scss" lang="scss" scoped>
:deep(.el-upload) {
  text-align: left;
  .el-upload__tip {
    display: inline-block;
    margin-top: 0;
    line-height: 20px;
    font-size: 12px;
    color: #999;
  }
  .upload-tip {
    margin-left: 10px;
    line-height: 20px;
    font-size: 12px;
    color: #999;
  }
}
:deep(.file-item-name) {
  padding-left: 5px;
  max-width: calc(100% - 90px);
  &.full-handle {
    max-width: calc(100% - 105px);
  }
  .el-icon {
    color: var(--el-text-color-secondary);
  }
  span {
    margin-left: 5px;
    //color: var(--el-color-primary);
  }
}
.upload-list {
  li {
    .handle-icon {
      display: inline-block;
      padding: 0 0 0 3px;
      cursor: pointer;
      vertical-align: -2px;
    }
    .handle {
      font-size: 12px;
    }
    .handle-txt {
      display: inline-block;
      cursor: pointer;
      font-size: 12px;
      color: #409eff;
    }
    .name-icon {
      vertical-align: -2px;
    }
  }
}
.multi-upload {
  :deep(.el-upload-list) {
    margin-top: 0;
  }
  :deep(.el-upload-list__item) {
    margin-top: 10px;
    margin-bottom: 0;
    line-height: 18px;
    transition: none;
    .el-icon {
      vertical-align: -2px;
      &.handle-icon {
        margin-top: 3px;
        cursor: pointer;
      }
    }
  }
  .file-name {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
  :deep(.el-upload--text) {
    display: block;
    line-height: 1;
  }
  .el-link {
    vertical-align: top;
  }
}
td.el-table__cell {
  .multi-upload {
    :deep(.el-upload-list__item) {
      margin-top: 5px;
    }
  }
}
</style>
