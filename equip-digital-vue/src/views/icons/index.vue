<template>
  <div v-if="showIframe" style="position:absolute;width: 100%;height: 100%;left: 0;top:0;">
    <iframe ref="iframeRef"  :src="flowSrc" style="height:100%; width:100%;margin:0;border:0;"> </iframe>
  </div>
</template>
<script setup>
const flowSrc = ref('')
const route = useRoute()
const showIframe = ref(false)

onMounted(()=>{
  showIframe.value = false
  const url = route.fullPath.replace('/mlhsale', '')
  console.log("fullPath",route.fullPath)
  const path  = import.meta.env.VITE_SALE_SYSTEM_URL + '/#/'+url+'?routeType=iframe';
  flowSrc.value = path.replace('//#', '/#').replace('#//', '#/')
  console.log("src2",flowSrc.value)
  flowSrc.value = 'http://test.mlhsale.jiujiezixun.com/#/salePolicy'
  console.log("src3",flowSrc.value)
  nextTick(()=>{
    setTimeout(() => {
      showIframe.value = true
    }, 5000)
  })
})
</script>

