package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jiujie.equip.entity.RolePermissionEntity;
import com.jiujie.equip.mapper.RolePermissionMapper;
import com.jiujie.equip.service.sys.IRolePermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author xiezm
 */
@Service
@Transactional
public class RolePermissionService extends ServiceImpl<RolePermissionMapper, RolePermissionEntity> implements IRolePermissionService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.RolePermissionMapper";

    @Override
    public List<String> findPermissionIdsByRoleId(String roleId) {
        List<RolePermissionEntity> list = new LambdaQueryChainWrapper<>(RolePermissionEntity.class).eq(RolePermissionEntity::getRoleId, roleId).list();
        return list.stream().map(RolePermissionEntity::getPermissionId).collect(Collectors.toList());
    }

    @Override
    public int deleteByPermissionIds(List<String> permissionIds) {
        if (!permissionIds.isEmpty()) {
            new LambdaUpdateChainWrapper<>(RolePermissionEntity.class).in(RolePermissionEntity::getPermissionId, permissionIds).remove();
            return 1;
        } else {
            return 0;
        }
    }

    @Override
    public int deleteByRoleId(String roleId) {
        new LambdaUpdateChainWrapper<>(RolePermissionEntity.class).eq(RolePermissionEntity::getRoleId, roleId).remove();
        return 1;
    }

    @Override
    public int batchAdd(List<String> permissionIds, String roleId) {
        //批量新增
        if (!permissionIds.isEmpty()) {
            List<RolePermissionEntity> permissionEntities = new ArrayList<>();
            for (String permission : permissionIds) {
                RolePermissionEntity permissionEntity = new RolePermissionEntity();
                permissionEntity.setPermissionId(permission);
                permissionEntity.setRoleId(roleId);
                permissionEntities.add(permissionEntity);
            }
            return baseMapper.insert(permissionEntities).size();
        } else {
            return 0;
        }
    }

    @Override
    public long countByPermissionId(String permissionId) {
        return new LambdaQueryChainWrapper<>(RolePermissionEntity.class).eq(RolePermissionEntity::getPermissionId, permissionId).count();
    }

}
