package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.PermissionEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface PermissionMapper extends BaseMapper<PermissionEntity> {

    List<PermissionEntity> findAuthoritiesByRoleIds(@Param("roleIds") List<String> roleIds);

    List<PermissionEntity> findPermissionJoinRolePermission(Map<String, Object> parameterMap);

    List<String> findPermissionCodeListByRoleIds(Map<String, Object> params);
}
