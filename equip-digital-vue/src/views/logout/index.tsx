import { defineComponent, onBeforeMount } from 'vue'
import { useRouter } from 'vue-router'

export default defineComponent({
  setup() {
    const router = useRouter()
    const userStore = useUserStore()
    onBeforeMount(() => {
      userStore.logout().then(async () => {
        console.log('退出登录成功')
        $utils.messageUtils.message.success('退出登录成功')
        await router.push({ path: '/login' })
      })
    })
    return () => <div> </div>
  },
})
