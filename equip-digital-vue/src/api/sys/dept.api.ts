import request from '@/utils/request'

const deptApi = {
  getDeptById(id:string) {
    return request({
      method: 'get',
      params: {
        id,
      },
      url: '/sys/department/find.json',
    })
  },

  /**
   * 保存部门
   * */
  saveDept: (data:any) => $api.commonApi.save('/sys/department/save.json', data),

  getDeptTree: ()=> $api.commonApi.get('/sys/department/tree-list.json'),




  /**
   * 删除
   * */
  remove(deptId) {
    return request({
      url: '/sys/dept/deleteDepartmentById.json',
      method: 'post',
      params: {
        deptId,
      },
    })
  },
}

export default deptApi
