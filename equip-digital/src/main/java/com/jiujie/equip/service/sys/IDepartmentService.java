package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.entity.DepartmentEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.DepartmentVOExt;

import java.util.List;

/**
 * Created by zhengzheng on 2020/2/19.
 */
public interface IDepartmentService extends IService<DepartmentEntity> {



    /**
     * 保存部门
     *
     * @param vo     实体
     * @param userId 用户ID
     * @return 实体
     */
    ResponseResult saveDepartment(DepartmentVOExt vo, String userId);



    ResponseResult deleteDepartmentById(String id, String currentUserId) throws MyBusinessException;




    /**
     * 获取部门树
     * @param department 部门
     * @return 部门树
     */
    PageCondition<DepartmentVOExt,DepartmentVOExt> getDepartmentTree(PageCondition<DepartmentVOExt, DepartmentVOExt> department);

    /**
     * 根据部门ID获取部门
     *
     * @param id 部门ID
     * @return 部门
     */
    DepartmentVOExt findDepartmentById(String id);

    /**
     * 获取部门树列表
     * @return 部门树列表
     */
    List<DepartmentVOExt> getDepartmentTreeList();


}
