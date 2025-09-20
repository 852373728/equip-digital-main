<template>
  <div class="errPage-container">
    <el-button class="pan-back-btn" @click="back">返回首页</el-button>
    <el-row>
      <el-col :span="12">
        <h1 class="text-jumbo text-ginormous mt20">Oops!</h1>
        <h2 class="mt20">您没有访问该页面的权限</h2>
        <h2 class="mt20">请检查浏览器地址是否正确或者联系管理员</h2>
      </el-col>
      <el-col :span="12">
        <img :src="errGif" width="313" height="428" alt="Girl has dropped her ice cream." />
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import errGif from '@/assets/401_images/401.gif'

const route = useRoute()
const router = useRouter()

const back = () => {
  if (route.query.noGoBack) {
    router.push({ path: '/home' })
  } else {
    router.go(-1)
  }
}
</script>

<style lang="scss" scoped>
.errPage-container {
  margin: 100px auto;
  width: 800px;
  max-width: 100%;
  .pan-back-btn {
    border: none !important;
    background: #008489;
    color: #fff;
  }
  .pan-gif {
    display: block;
    margin: 0 auto;
  }
  .pan-img {
    display: block;
    margin: 0 auto;
    width: 100%;
  }
  .text-jumbo {
    font-weight: 700;
    font-size: 60px;
    color: #484848;
  }
  .list-unstyled {
    font-size: 14px;
    li {
      padding-bottom: 5px;
    }
    a {
      text-decoration: none;
      color: #008489;
      &:hover {
        text-decoration: underline;
      }
    }
  }
}
</style>
