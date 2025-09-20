package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.entity.UserRoleEntity;
import com.jiujie.equip.vo.sys.UserRoleVO;

import java.util.List;

/**
 * @author xiezm
 */
public interface IUserRoleService extends IService<UserRoleEntity> {

    /**
     * 根据userId，找到已分配的角色
     *
     * @param userId 用户ID
     * @return 列表
     */
    List<UserRoleVO> findListByUserId(String userId);

    long countByRoleId(String roleId);

    int deleteByUserId(String userId);

    void add(UserRoleVO userRole);

    int batchAdd(List<String> roleIds, String userId);

}
