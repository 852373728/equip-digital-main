<template>
  <el-select v-model="currentSystem" @change="handleSelectChange">
    <el-option v-for="(item, itemIndex) in selectList" :key="itemIndex" :label="item.name" :value="item.code">
      <template #default>
        <svg-icon :icon-class="item.code"></svg-icon>
        <span class="ml10">{{ item.name }}</span>
      </template>
    </el-option>
  </el-select>
</template>
<script lang="ts" setup>
const appStore = useAppStore()
const userStore = useUserStore()

const currentSystem = ref(appStore.settings.title)

const selectList = computed(() => _.map(userStore.userInfo.systemSourceList, (item) => JSON.parse(item)))

function handleSelectChange(val) {
  const url = `${Constants.SYSTEM_URL[val]}?token=${$utils.auth.getToken()}&fpId=${$utils.auth.getFpId()}`
  window.open(url, val)
  currentSystem.value = appStore.settings.title
}
</script>
<style lang="scss" scoped></style>
