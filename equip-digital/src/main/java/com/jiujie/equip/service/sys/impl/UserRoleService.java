package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jiujie.equip.entity.UserRoleEntity;
import com.jiujie.equip.mapper.UserRoleMapper;
import com.jiujie.equip.service.sys.IUserRoleService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.vo.sys.UserRoleVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @author xiezm
 */
@Service
@Transactional
public class UserRoleService extends ServiceImpl<UserRoleMapper, UserRoleEntity> implements IUserRoleService {

    @Override
    public List<UserRoleVO> findListByUserId(String userId) {
        // 先查询用户的所有 角色ID集合

        List<UserRoleEntity> list = new LambdaQueryChainWrapper<>(UserRoleEntity.class).eq(UserRoleEntity::getUserId, userId).list();
        return BeanCopy.createNewList(list, UserRoleVO.class);
    }

    @Override
    public long countByRoleId(String roleId) {
        //先查询用户的所有 角色ID集合
        return new LambdaQueryChainWrapper<>(UserRoleEntity.class).eq(UserRoleEntity::getRoleId, roleId).count();
    }

    @Override
    public int deleteByUserId(String userId) {
        new LambdaUpdateChainWrapper<>(UserRoleEntity.class).eq(UserRoleEntity::getUserId, userId).remove();
        return 1;
    }

    @Override
    public void add(UserRoleVO userRole) {
        baseMapper.insert(toEntity(userRole));
    }

    private UserRoleEntity toEntity(UserRoleVO userRole) {
        UserRoleEntity entity = new UserRoleEntity();
        BeanCopy.copyProperties(userRole, entity);
        return entity;
    }

    @Override
    public int batchAdd(List<String> roleIds, String userId) {
        List<UserRoleEntity> userRoleEntities = new ArrayList<>();
        for (String roleId : roleIds) {
            UserRoleEntity userRoleEntity = new UserRoleEntity();
            userRoleEntity.setUserId(userId);
            userRoleEntity.setRoleId(roleId);
            userRoleEntities.add(userRoleEntity);
        }
        return baseMapper.insert(userRoleEntities).size();
    }
}
