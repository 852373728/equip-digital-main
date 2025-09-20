import useAppStore from './modules/app.module'
import useCodeStore from './modules/code.module'
import useCustomStore from './modules/custom.module'
import useMenuStore from './modules/menu.module'
import useTagsViewStore from './modules/tagsView.module'
import useUserStore from './modules/user.module'

const useStore = () => ({
  app: useAppStore(),
  user: useUserStore(),
  menu: useMenuStore(),
  code: useCodeStore(),
  tagsView: useTagsViewStore(),
  custom: useCustomStore(),
})

export default useStore
