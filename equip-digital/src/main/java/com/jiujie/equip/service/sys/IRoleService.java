package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.entity.RoleEntity;
import com.jiujie.equip.entity.RolePermissionEntity;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.RoleVO;
import com.jiujie.equip.vo.sys.RoleVOExt;

import java.util.List;

/**
 * @author xiezm
 */
public interface IRoleService extends IService<RoleEntity> {

    /**
     * 角色页面
     *
     * @param page      页面对象
     * @return 页面对象
     */
    PageCondition<RoleVOExt, RoleVOExt> getRolePage(PageCondition<RoleVOExt, RoleVOExt> page);

    /**
     * 获取列表
     *
     * @param condition 查询字段
     * @return 列表
     */
    List<RoleVOExt> findList(RoleVOExt condition);

    /**
     * 获取下拉列表
     *
     * @param inputValue 查询字段
     * @param roleTypes 角色类型集合
     * @return 下拉列表
     */
    List<RoleVOExt> findSelectList(String inputValue, List<String> roleTypes);

    /**
     * 保存
     *
     * @param roleVO 角色对象
     * @param userId 相当用户
     * @return 响应结果
     */
    ResponseResult save(RoleVOExt roleVO, String userId);

    ResponseResult delete(String id);

    List<RoleVOExt> findByCorpId(String corpId);

    RoleVO getRoleById(String roleId);

    /**
     * 根据用户ID获取角色列表
     *
     * @param userId 用户ID
     * @return 列表
     */
    List<RoleVOExt> findListByUserId(String userId);

    /**
     * 根据角色类型获取角色
     *
     * @param roleType 角色类型
     * @return 角色对象
     */
    RoleVOExt getRoleByType(String roleType);

    List<RoleVOExt> findListByUserIdList(List<String> userIdList);
}
