package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.jiujie.equip.entity.PermissionEntity;
import com.jiujie.equip.entity.RoleEntity;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.entity.UserRoleEntity;
import com.jiujie.equip.mapper.PermissionMapper;
import com.jiujie.equip.mapper.LoginUserMapper;
import com.jiujie.equip.vo.RegistrationUser;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.HashSet;
import java.util.List;

/**
 * @date 2024/5/23
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class LoginUserService implements UserDetailsService {

    @Resource
    private LoginUserMapper loginUserMapper;

    @Resource
    private PermissionMapper permissionMapper;

    @Resource
    private PasswordEncoder passwordEncoder;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails user = getUserByLogin(username.toLowerCase());
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        return user;
    }


    public UserEntity getUserByLogin(String username) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);
        UserEntity userEntity = loginUserMapper.selectOne(queryWrapper);
        if (userEntity !=null){
            String id = userEntity.getId();

            List<UserRoleEntity> userRoleList =new LambdaQueryChainWrapper<>(UserRoleEntity.class).eq(UserRoleEntity::getUserId, id).list();
            if (!CollectionUtils.isEmpty(userRoleList)){
                userEntity.setRoleIds(userRoleList.stream().map(UserRoleEntity::getRoleId).toList());
                userEntity.setRoleTypes(new LambdaQueryChainWrapper<>(RoleEntity.class).in(RoleEntity::getId, userEntity.getRoleIds()).list().stream().map(RoleEntity::getRoleType).toList());
                List<PermissionEntity> authorities = permissionMapper.findAuthoritiesByRoleIds(userEntity.getRoleIds());
                HashSet<PermissionEntity> authoritiesSet = new HashSet<>(authorities);
                userEntity.setAuthorities(authoritiesSet);
            }
        }
        return userEntity;
    }



    public void registration(RegistrationUser registrationUser) {
        registrationUser.setPassword(passwordEncoder.encode(registrationUser.getPassword()));
        UserEntity u = new UserEntity();
        BeanUtils.copyProperties(registrationUser,u);
        u.setEnabled(true);
        loginUserMapper.insert(u);
    }



}
