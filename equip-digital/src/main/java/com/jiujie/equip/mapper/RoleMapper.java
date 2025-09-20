package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.RoleEntity;
import com.jiujie.equip.vo.sys.RoleVOExt;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface RoleMapper extends BaseMapper<RoleEntity> {
    List<RoleVOExt> findRoleList(Map<String, Object> params);

    List<RoleVOExt> findRoleSelectList(Map<String, Object> params);

    List<RoleVOExt> findListByUserIdList(@Param("userIdList") List<String> userIdList);
}
