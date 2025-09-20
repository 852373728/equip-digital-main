<template>
  <div class="browser-hint">
    <div class="w50 fl">
      <h1>本系统不支持使用微信内置的浏览器</h1>
      <h2>推荐使用Google Chrome浏览器</h2>
      <div class="button-wrap">
        <a href="https://www.google.cn/chrome/" class="btn" target="_blank">下载Chrome</a>
      </div>
    </div>
    <div class="w50 fl"><img src="/compatibility/tip.png" style="width: 100%" alt="" /></div>
  </div>
</template>
<script lang="ts" setup></script>
<style scoped lang="scss">
/* 浏览器提示 */
.browser-hint {
  overflow: hidden;
  position: absolute;
  left: 50%;
  top: 50%;
  margin-left: -500px;
  margin-top: -200px;
  width: 1000px;
}
.browser-hint .w50 {
  width: 50%;
}
.browser-hint h1 {
  margin-top: 80px;
  margin-bottom: 50px;
  font-weight: normal;
  font-size: 30px;
  color: #222;
}
.browser-hint h2 {
  font-weight: normal;
  font-size: 20px;
}
.button-wrap {
  margin-top: 30px;
}
.browser-hint .button-wrap a {
  display: inline-block;
  padding: 0 15px;
  height: 50px;
  line-height: 50px;
}
.browser-hint .button-wrap .btn {
  border-radius: 5px;
  background: #1a73e8;
  font-size: 24px;
  color: #fff;
}
.browser-hint .button-wrap {
  text-decoration: underline;
  font-size: 18px;
  color: #666;
}
</style>
