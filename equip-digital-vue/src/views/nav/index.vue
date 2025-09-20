<template>
  <el-container class="nav-page">
    <el-header class="nav-header">
      <h1 class="title">
        <span>
          {{ appStore.settings.title }}
        </span>
      </h1>
      <h2 class="welcome-tip">欢迎使用！平台快捷入口</h2>
      <el-dropdown class="avatar-container right-menu-item" size="default" trigger="click">
        <div class="avatar-wrapper">
          <!--suppress TypeScriptUnresolvedReference -->
          <span>{{ userStore.userInfo.realName }}</span>
          <el-icon :size="16" color="#666">
            <caretBottom></caretBottom>
          </el-icon>
          <i class="el-icon-caret-bottom" />
        </div>
        <template #dropdown>
          <el-dropdown-menu class="right-menu-drop">
            <el-dropdown-item divided>
              <span style="display: block" @click="logout">退出登录</span>
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </el-header>
    <el-main class="nav-main">
      <div class="system-box">
        <div v-for="(item, key) in SYSTEM_LIST" :key="key" class="system-item">
          <div
            class="system-button"
            :class="'system-button-' + getSystemEnabledTag(item.name)"
            @click="handleSystemClick(item)"
          >
            <div class="system-label-wrapper">
              <div class="system-label">{{ item.label }}</div>
            </div>
            <div class="system-img-wrapper">
              <i class="img-bottom" :class="'img-' + getSystemEnabledTag(item.name)"></i>
              <img class="system-img" :class="'system-img-' + key" :src="getSystemImageUrl(item)" />
            </div>
          </div>
        </div>
      </div>
    </el-main>
  </el-container>
  <ResetPwd v-model:visible="showResetPasswordDialog" />
</template>
<script setup lang="ts">
import { ref } from 'vue'

import ResetPwd from '@/layout/components/ResetPwd/index.vue'

const appStore = useAppStore()
const userStore = useUserStore()
const router = useRouter()

const showResetPasswordDialog = ref(false)
const SYSTEM_LIST = [
  {
    label: '公共基础系统',
    name: Code.SYSTEM_SOURCE.BASE,
    path: Constants.SYSTEM_URL.BASE,
  },
  {
    label: '采购系统',
    name: Code.SYSTEM_SOURCE.PURCHASE,
    path: Constants.SYSTEM_URL.PURCHASE,
  },
  {
    label: '仓储系统',
    name: Code.SYSTEM_SOURCE.WMS,
    path: Constants.SYSTEM_URL.WMS,
  },
  {
    label: '生产系统',
    name: Code.SYSTEM_SOURCE.PRODUCTION,
    path: Constants.SYSTEM_URL.PRODUCTION,
  },
  {
    label: '销售系统',
    name: Code.SYSTEM_SOURCE.SALE,
    path: Constants.SYSTEM_URL.SALE,
  },
  {
    label: '商城后台',
    name: Code.SYSTEM_SOURCE.SHOP,
    path: Constants.SYSTEM_URL.SHOP,
  },
  {
    label: '供应链计划平台',
    name: Code.SYSTEM_SOURCE.SUPPLYCHAIN,
    path: Constants.SYSTEM_URL.SUPPLYCHAIN,
  },
  {
    label: '预算管理系统',
    name: Code.SYSTEM_SOURCE.BUDGET,
    path: Constants.SYSTEM_URL.BUDGET,
  },
]
if (process.env.VITE_APP_BASE_API === 'dev-api' || process.env.VITE_APP_BASE_API === 'test-api') {
  SYSTEM_LIST.unshift({
    label: '报销管理系统',
    name: Code.SYSTEM_SOURCE.REIMBURSE,
    path: Constants.SYSTEM_URL.REIMBURSE,
  })
}
if (process.env.VITE_APP_BASE_API === 'dev-api' || process.env.VITE_APP_BASE_API === 'test-api') {
  SYSTEM_LIST.unshift({
    label: '营销管理系统',
    name: Code.SYSTEM_SOURCE.MARKETING,
    path: Constants.SYSTEM_URL.MARKETING,
  })
}

onMounted(() => {
  if (userStore.userInfo.isDefaultPwd === TRUE) {
    showResetPasswordDialog.value = true
  }
})

function handleSystemClick(item) {
  if (!isSystemEnabled(item.name)) {
    return
  }
  if (item.name === Code.SYSTEM_SOURCE.BASE) {
    const url = '/#/home'
    window.open(url, Code.SYSTEM_SOURCE.BASE)
  }
  const url = `${item.path}?token=${$utils.auth.getToken()}&fpId=${$utils.auth.getFpId()}`
  window.open(url, item.name)
}

const getSystemImageUrl = (item) =>
  new URL(`../../assets/img/nav/${_.lowerCase(item.name)}-${getSystemEnabledTag(item.name)}.png`, import.meta.url).href

const isSystemEnabled = (name) => _.includes((userStore.userInfo.systemSource || '').split(','), name)

function getSystemEnabledTag(name) {
  return isSystemEnabled(name) ? 'enabled' : 'disabled'
}

const logout = () => {
  userStore.logout().then(async () => {
    $utils.messageUtils.message.success('退出登录成功')
    router.push({ path: '/login' })
  })
}
</script>
<style scoped lang="scss">
.nav-page {
  width: 100%;
  min-width: 1200px;
  height: 100%;
  background-image: url('@/assets/img/nav/bg.png');
  background-repeat: round;
  .nav-header {
    position: relative;
    padding: 0;
    width: 100%;
    height: 184px;
    background-image: url('@/assets/img/nav/top-nav-bg.png');
    background-repeat: no-repeat;
    background-position: center center;
    background-size: auto 100%;
    .title {
      text-align: center;
      span {
        display: block;
        margin: 0 auto;
        padding: 20px;
        width: 941px;
        height: 100px;
        line-height: 78px;
        font-family: MicrosoftYaHei-Bold, MicrosoftYaHei, sans-serif;
        font-weight: bold;
        font-size: 50px;
        color: #303748;
      }
    }
    .welcome-tip {
      position: absolute;
      top: 130px;
      width: 100%;
      text-align: center;
      font-family: SourceHanSansCN-Medium, SourceHanSansCN, sans-serif;
      font-weight: 500;
      font-size: 26px;
      color: #002e64;
    }
    :deep(.el-dropdown) {
      position: absolute;
      right: 25px;
      top: 25px;
      cursor: pointer;
    }
  }
  .nav-main {
    --el-main-padding: 0 !important;
    display: flex;
    overflow: hidden;
    justify-content: center;
    align-items: center;
    padding: 0 !important;
    overflow-y: scroll;
    .system-box {
      display: flex;
      flex-wrap: wrap;
      justify-content: center;
      width: 100%;
      max-width: 98%;
      height: 600px;
      .system-item {
        position: relative;
        flex: 1;
        width: 200px;
        max-width: 200px;
        height: 280px;
        text-align: center;
        &:nth-child(even) {
          top: 50px;
        }
        &:not(:last-child)::after {
          position: absolute;
          content: url('@/assets/img/nav/arrow.png');
        }
        &:nth-child(even)::after {
          left: 275px;
          top: 210px;
        }
        &:nth-child(odd)::after {
          left: 275px;
          top: 0;
        }
      }
      .system-button {
        display: flex;
        position: relative;
        flex-direction: column;
        justify-content: center;
        align-items: center;
        width: 200px;
        height: 300px;
        .system-label-wrapper {
          justify-content: center;
          width: 160px;
          height: 45px;
          background: linear-gradient(360deg, #dfe6f3 0%, #fafbfd 100%);
          box-shadow: 0 9px 28px 8px rgba(0, 0, 0, 0.05), 0 6px 16px 0 rgba(0, 0, 0, 0.08),
            0 3px 6px -4px rgba(0, 0, 0, 0.12);
          .system-label {
            position: relative;
            width: 100%;
            height: 100%;
            line-height: 45px;
            text-align: center;
            font-family: SourceHanSansCN-Regular, SourceHanSansCN, sans-serif;
            font-weight: 400;
            font-size: 19px;
            color: #000;
            &::before,
            &::after {
              position: absolute;
              left: 50%;
              bottom: -9px;
              z-index: 2;
              border-left: 10px solid transparent;
              border-right: 10px solid transparent;
              border-top: 10px solid #e0e7f3;
              width: 0;
              height: 0;
              content: '';
              transform: translate(-50%, 0);
            }
            &::after {
              bottom: -10px;
              z-index: 1;
              border-top-color: rgba(0, 0, 0, 0.1);
            }
          }
        }
        .system-img-wrapper {
          position: relative;
          width: 175px;
          height: 165px;
          .system-img {
            position: absolute;
            left: 50%;
            bottom: 20px;
            z-index: 2;
            width: 165px;
            transform: translate(-50%, 0);
            &.system-img-PURCHASE {
              bottom: 10px;
            }
            &.system-img-PRODUCTION {
              bottom: 0;
            }
          }
          .img-bottom {
            position: absolute;
            left: 50%;
            bottom: -40px;
            width: 200px;
            height: 170px;
            background-repeat: no-repeat;
            background-position: center;
            background-size: 100% 100%;
            transform: translate(-50%, 0);
            &.img-disabled {
              background-image: url('@/assets/img/nav/bottom-disabled.png');
            }
            &.img-enabled {
              background-image: url('@/assets/img/nav/bottom-enabled.png');
            }
          }
        }
        &.system-button-enabled {
          cursor: pointer;
          .system-img-wrapper {
            &::before {
              position: absolute;
              left: 50%;
              bottom: -40px;
              z-index: 3;
              width: 220px;
              height: 0;
              background-image: url('@/assets/img/nav/selected.png');
              background-repeat: no-repeat;
              background-position: bottom center;
              background-size: 100% auto;
              text-align: center;
              content: '';
              transform: translate(-50%, 0);
              transition: height 0.3s;
            }
            &:hover::before {
              height: 350px;
            }
          }
        }
        &.system-button-disabled {
          .system-label-wrapper {
            border-radius: 5px;
            background: linear-gradient(360deg, #f5f5f5 0%, #fafbfd 100%);
            box-shadow: 0 9px 28px 8px rgba(0, 0, 0, 0.05), 0 6px 16px 0 rgba(0, 0, 0, 0.08),
              0 3px 6px -4px rgba(0, 0, 0, 0.12);
          }
          .system-label {
            color: #c9c9c9;
            &::before {
              border-top: 10px solid #f5f5f5;
            }
          }
          .system-img-wrapper {
            opacity: 0.5;
          }
        }
      }
    }
  }
}
</style>
