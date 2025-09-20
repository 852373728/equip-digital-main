<template>
  <div id="appWrapper" :class="classObj" class="layout-wrapper app-wrapper">
    <!--left side-->
    <Sidebar v-if="settings.showLeftMenu" class="sidebar-container" />
    <!--right container-->
    <div class="main-container">
      <div id="main-header" :class="{ 'fixed-header': settings.fixedHeader }">
        <Navbar v-if="settings.showTopNavbar" />
        <TagsView v-if="settings.showTagsView" />
      </div>
      <AppMain />
      <div id="other-container"></div>
    </div>
    <ResetPwd v-model:visible="showResetPasswordDialog" />
  </div>
</template>
<!--原理vue2.0-->
<script>
/* 可以设置默认的名字*/
export default {
  name: 'Layout',
}
</script>

<script setup>
import { registerMicroApps, start } from 'qiankun'
import { computed, ref } from 'vue'

import { AppMain, Navbar, Sidebar, TagsView } from './components'
import ResetPwd from './components/ResetPwd/index.vue'
// import ResizeHook to  listen  page size that  open or close
import ResizeHook from './hook/useResizeHandler'

const store = useStore()
const showResetPasswordDialog = ref(false)
const opened = computed(() => {
  return store.app.sidebar.opened
})
const settings = computed(() => {
  return store.app.settings
})
const classObj = computed(() => {
  return {
    closeSidebar: !opened.value,
    hideSidebar: !settings.value.showLeftMenu,
  }
})

onMounted(async () => {
  if (store.user.userInfo.isDefaultPwd === Constants.YES) {
    showResetPasswordDialog.value = true
  }
  start()
})

ResizeHook()

registerMicroApps([
  {
    activeRule: '/yourActiveRule2',
    container: '#other-container',
    entry: { scripts: ['//localhost:7100/main.js'] },
    name: 'vue app',
  },
])
</script>

<style lang="scss" scoped>
.main-container {
  position: relative;
  margin-left: $sideBarWidth;
  min-height: 100%;
  transition: margin-left 0.28s;
}
.sidebar-container {
  overflow: hidden;
  position: fixed;
  left: 0;
  top: 0;
  bottom: 0;
  z-index: 1001;
  width: $sideBarWidth !important;
  height: 100%;
  background-color: $menuBg;
  font-size: 0;
  transition: width 0.28s;
}
.hideSidebar {
  .sidebar-container {
    width: 0 !important;
  }
  .main-container {
    margin-left: 0;
  }
}
.fullscreen {
  .sidebar-container {
    width: 0 !important;
  }
  #main-header {
    height: 0 !important;
  }
  .main-container {
    margin-left: 0 !important;
  }
}
</style>

<style lang="scss">
.closeSidebar.app-wrapper {
  .main-container {
    margin-left: 60px !important;
  }
  .sidebar-container {
    width: 60px !important;
    .svg-icon {
      margin-right: 0 !important;
    }
    .logo {
      padding: 0 0 40px;
      height: 60px;
      .logo-info {
        height: 60px;
        line-height: 60px;
        .logo-img {
          width: 100%;
          height: 60px;
          background-color: #a52323;
        }
      }
    }
    .el-menu-tooltip__trigger {
      padding: 0 12px !important;
    }
    .el-tooltip__trigger {
      padding: 0 12px !important;
    }
  }
}
</style>
