<template>
  <d2-container>
    <div class="tabs-box pr">
      <el-tabs v-model="activeTab" style="padding: 10px 20px 0">
        <el-tab-pane v-for="tab in tabs" :key="tab.type" :label="tab.name" :name="tab.type" />
      </el-tabs>
    </div>

    <div style="padding: 0 20px">
      <ListPage1 v-if="activeTab === tabs.list1Page.type" ref="listPage1Ref" :title="activeTabName" />
      <ListPage2 v-if="activeTab === tabs.list2Page.type" ref="listPage2Ref" :title="activeTabName" />
    </div>
  </d2-container>
</template>
<script>
export default {
  name: 'PrintTemp',
}
</script>
<script setup>
import ListPage1 from './listPage1/index.vue'
import ListPage2 from './listPage2/index.vue'

const tabs = reactive({
  list1Page: { name: '打印模版列表', title: '打印模版', type: '1' },
  list2Page: { name: 'SQL列表', title: 'SQL', type: '2' },
})

const activeTab = ref(tabs.list1Page.type)
const activeTabName = computed(() => _(tabs).values().find({ type: activeTab.value }).title)
onMounted(() => {})
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
