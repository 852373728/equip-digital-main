package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Maps;
import com.jiujie.equip.entity.DepartmentEntity;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.mapper.DepartmentMapper;
import com.jiujie.equip.mapper.LoginUserMapper;
import com.jiujie.equip.mapper.UserMapper;
import com.jiujie.equip.service.sys.IPermissionService;
import com.jiujie.equip.service.sys.IRoleService;
import com.jiujie.equip.service.sys.IUserRoleService;
import com.jiujie.equip.service.sys.IUserService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.util.Constant;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.RoleVOExt;
import com.jiujie.equip.vo.sys.UserVO;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author cjq
 * created on  2021/03/11
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class UserService extends ServiceImpl<UserMapper, UserVO> implements IUserService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.UserMapper";


    @Autowired
    private IUserRoleService userRoleService;
    @Autowired
    private IRoleService roleService;
    @Autowired
    private IPermissionService permissionService;

    @Resource
    private LoginUserMapper loginUserMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private DepartmentMapper departmentMapper;

    @Value("${app.defaultPassword}")
    private String defaultPassword;

    @Override
    public String getDefaultPassword() {
        return defaultPassword;
    }

    @Override
    public UserVO getLoginUser(String username) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("username", username);
        UserVO user = baseMapper.getLoginUser(params);
        if (null == user) {
            return null;
        }
        findUserInfo(user);
        return user;
    }

    private void findUserInfo(UserVO userVO) {
        List<RoleVOExt> roleList = roleService.findListByUserId(userVO.getId());
        userVO.setRoleIds(roleList.stream().map(RoleVOExt::getId).collect(Collectors.toList()));
        userVO.setRoleNames(roleList.stream().map(RoleVOExt::getName).collect(Collectors.toList()));
        userVO.setRoleTypes(roleList.stream().map(RoleVOExt::getRoleType).collect(Collectors.toList()));
        if (userVO.getRoleIds() != null && !userVO.getRoleIds().isEmpty()) {
            List<String> permissionCodes = permissionService.findPermissionCodeListByRoleIds(userVO.getRoleIds());
            userVO.setPermissions(permissionCodes);
        }


        if (StringUtils.isNotBlank(userVO.getDepartmentId())){

            DepartmentEntity departmentEntity = new LambdaQueryChainWrapper<>(DepartmentEntity.class).eq(DepartmentEntity::getId, userVO.getDepartmentId()).eq(DepartmentEntity::getDelFlag, Constant.NO).one();
            if (null != departmentEntity) {
                userVO.setDeptName(departmentEntity.getDepartmentName());
            }else {
                userVO.setDeptName(null);
            }
        }
    }

    @Override
    public UserVO getUserInfoById(String id) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("id", id);
        UserVO user = baseMapper.getUserById(params);
        findUserInfo(user);
        return user;
    }

    @Override
    public PageCondition<UserVO, UserVO> getPage(PageCondition<UserVO, UserVO> page) {

        page = baseMapper.findUserList(page);

        List<UserVO> records = page.getRecords();
        List<RoleVOExt> roleVOExtList = roleService.findListByUserIdList(records.stream().map(UserVO::getId).collect(Collectors.toList()));
        for (UserVO record : records) {
            List<RoleVOExt> listByUserId = roleVOExtList.stream().filter(roleVOExt -> roleVOExt.getUserId().equals(record.getId())).toList();
            List<String> idList = listByUserId.stream().map(RoleVOExt::getId).collect(Collectors.toList());
            List<String> nameList = listByUserId.stream().map(RoleVOExt::getName).collect(Collectors.toList());
            record.setRoleIds(idList);
            record.setRoleNames(nameList);
        }

        return page;
    }

    @Override
    public PageCondition<UserVO, UserVO> getProductionUserPage(PageCondition<UserVO, UserVO> page) {

//        Map<String, Object> params = Maps.newHashMap();
//        params.put("condition", page.getCondition());
//        params.put("page", page);
//
//        long totalRecord = this.getMyBatisDao().selectOneBySql(MAPPER_NAMESPACE + ".countProductionUser", params);
//        if (totalRecord > 0) {
//            List<UserVO> records = this.getMyBatisDao().selectListBySql(MAPPER_NAMESPACE + ".findProductionUser", params);
//            page.setRecords(records);
//        }
//        page.setTotalRecord(totalRecord);
        return page;
    }

    @Override
    public ResponseResult save(UserVO userVO, String userId) throws MyBusinessException {
        UserEntity userEntity;
        if (StringUtils.isEmpty(userVO.getJobNo())) {
            userVO.setJobNo(null);
        }
        if (StringUtils.isEmpty(userVO.getId())) {
            userVO.setId(null);
        }
        validate(userVO);
        userEntity = doSave(userVO, userId);
        return new ResponseResult(null, "保存成功", userEntity.getId());
    }

    @Override
    public void validate(UserVO userVO) {
        if (StringUtils.isNotEmpty(userVO.getUsername()) && this.countByUserName(userVO.getId(), userVO.getUsername()) > 0) {
            throw new MyBusinessException("保存失败，用户名：" + userVO.getUsername() + " 已经存在");
        }
        if (StringUtils.isNotEmpty(userVO.getJobNo()) && this.countByJobNo(userVO.getId(), userVO.getJobNo()) > 0) {
            throw new MyBusinessException("保存失败，工号：" + userVO.getJobNo() + " 已经存在");
        }
        if (StringUtils.isNotEmpty(userVO.getPhone()) && this.countByPhone(userVO.getId(), userVO.getPhone()) > 0) {
            throw new MyBusinessException("保存失败，手机号：" + userVO.getPhone() + " 已经存在");
        }
    }

    private UserEntity doSave(UserVO userVO, String userId) {
        UserEntity userEntity = new UserEntity();
        BeanCopy.copyProperties(userVO, userEntity);
        if (StringUtils.isEmpty(userVO.getId())) {
            //加密密码，加盐
            //保存


            // userVO.id是空字符串
            userEntity.setId(null);
            userEntity.setDepartmentId(userVO.getDepartmentId());
            userEntity.setIsDefaultPwd(Constant.YES);
            userEntity.setDelFlag(Constant.NO);
            userEntity.setPassword(passwordEncoder.encode(defaultPassword));
            loginUserMapper.insert(userEntity);
        } else {
            loginUserMapper.updateById(userEntity);
        }
        userRoleService.deleteByUserId(userEntity.getId());
        if (null != userVO.getRoleIds() && !userVO.getRoleIds().isEmpty()) {
            userRoleService.batchAdd(userVO.getRoleIds(), userEntity.getId());
        }

        return userEntity;
    }

    @Override
    public ResponseResult save(List<UserVO> userList, String userId) {
        userList.forEach(user -> save(user, userId));
        return new ResponseResult("保存成功");
    }

    private long countByUserName(String id, String userName) {
        return new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getUsername, userName)
                .ne(StringUtils.isNotBlank(id),UserEntity::getId, id)
                .eq(UserEntity::getDelFlag, Constant.NO)
                .count();
    }

    private long countByJobNo(String id, String jobNo) {
        return new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getJobNo, jobNo)
                .ne(StringUtils.isNotBlank(id),UserEntity::getId, id)
                .eq(UserEntity::getDelFlag, Constant.NO)
                .count();
    }

    private long countByPhone(String id, String phone) {
        return new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getPhone, phone)
                .ne(StringUtils.isNotBlank(id),UserEntity::getId, id)
                .eq(UserEntity::getDelFlag, Constant.NO)
                .count();
    }

    @Override
    public ResponseResult resetPassword(String userId) {
        UserEntity entity = loginUserMapper.selectById(userId);
        if (entity == null) {
            return new ResponseResult(false, null, "密码修改失败，该用户不存在！");
        }
        //加密密码，加盐
        entity.setPassword(passwordEncoder.encode(defaultPassword));
        entity.setIsDefaultPwd(Constant.YES);
        loginUserMapper.updateById(entity);

        return new ResponseResult("密码修改成功");
    }

    @Override
    public ResponseResult deleteUserById(String userId, String currentUserId) throws MyBusinessException {
        if (Constant.ADMIN_USER_ID.equals(userId)) {
            throw new MyBusinessException("超级管理员不能删除");
        }
        userRoleService.deleteByUserId(userId);
        new LambdaUpdateChainWrapper<>(UserVO.class)
                .eq(UserVO::getId, userId)
                .set(UserVO::getDelFlag, Constant.YES)
                .set(UserVO::getDelTs, new Date())
                        .set(UserVO::getDelUserId, currentUserId).update();
        return new ResponseResult("删除成功");
    }

    @Override
    public List<UserVO> getUserByRoleLevelAndRole(String roleLevel, String role) throws MyBusinessException {
        Map<String, Object> params = new HashMap<>();
        params.put("roleLevel", roleLevel);
        params.put("role", role);
        return baseMapper.getUserByRoleLevelAndRole(params);
    }

    @Override
    public UserVO getUserById(String id) throws MyBusinessException {
        if (StringUtils.isEmpty(id)) {
            throw new MyBusinessException("id不能为空！");
        }
        return BeanCopy.copyToNewBean(loginUserMapper.selectById(id), UserVO.class);
    }

    @Override
    public ResponseResult updatePassword(String userId, String oldPassword, String newPassword, String confirmNewPassword) {
        UserEntity entity = loginUserMapper.selectById(userId);
        if (entity == null) {
            throw new MyBusinessException("密码修改失败，该用户不存在");
        }
        if (!passwordEncoder.matches(oldPassword,entity.getPassword())) {
            throw new MyBusinessException("密码修改失败，旧密码错误！");
        }
        if (!newPassword.equals(confirmNewPassword)) {
            throw new MyBusinessException("两次新密码输入不一致");
        }
        //
        //加密密码，加盐
        entity.setPassword(passwordEncoder.encode(newPassword));
        entity.setIsDefaultPwd(Constant.NO);
        loginUserMapper.updateById(entity);
        return new ResponseResult("密码修改成功");
    }

    @Override
    public ResponseResult updateDefaultPassword(String userId, String newPassword, String confirmNewPassword) {
        UserEntity entity = loginUserMapper.selectById(userId);
        if (!newPassword.equals(confirmNewPassword)) {
            throw new MyBusinessException("两次新密码输入不一致");
        }
        //
        //加密密码，加盐
        entity.setPassword(passwordEncoder.encode(newPassword));
        entity.setIsDefaultPwd(Constant.NO);
        loginUserMapper.updateById(entity);
        return new ResponseResult("密码修改成功");
    }

    @Override
    public List<UserVO> getUserByRealName(String realName, String corpId) throws MyBusinessException {
        if (StringUtils.isEmpty(realName)) {
            throw new MyBusinessException("realName不能为空！");
        }
        List<UserEntity> list = new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getCorpId, corpId)
                .eq(UserEntity::getRealName, realName)
                .list();
        return BeanCopy.createNewList(list, UserVO.class);
    }

    @Override
    public List<UserVO> getListByCorpId(String corpId) throws MyBusinessException {
        if (StringUtils.isEmpty(corpId)) {
            throw new MyBusinessException("corpId不能为空！");
        }
        List<UserEntity> list = new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getCorpId, corpId)
                .list();
        return BeanCopy.createNewList(list, UserVO.class);
    }

    @Override
    public void updateLoginData(String id, String ipAddress) {
        UserEntity entity = loginUserMapper.selectById(id);
        if (StringUtils.isNotEmpty(ipAddress)) {
            entity.setLastLoginIp(ipAddress);
            entity.setLastLoginTs(new Date());
        }
        loginUserMapper.updateById(entity);
    }

    @Override
    public UserVO loginCheck(String phone, String password, String deviceuuid) throws MyBusinessException {
        UserVO userVOExt = getLoginUser(phone);

        if (Constant.NO.equals(userVOExt.getActive())) {
            throw new MyBusinessException("用户被锁定，请联系客服！");
        }

        return userVOExt;
    }



    @Override
    public ResponseResult changeFactory(String newFactoryId, String userId) throws MyBusinessException {

        return new ResponseResult(null, "切换成功");
    }

    @Override
    public List<UserVO> getUserByIds(List<String> userIds) throws MyBusinessException {
        List<UserEntity> userList = new LambdaQueryChainWrapper<>(UserEntity.class).in(UserEntity::getId, userIds).list();
        return BeanCopy.createNewList(userList, UserVO.class);
    }

    @Override
    public ResponseResult changeActive(String id, String active, String userId) {
        UserEntity entity = new UserEntity();
        entity.setActive(active);
        entity.setId( id);
        loginUserMapper.updateById(entity);
        return new ResponseResult("操作成功！");
    }

    @Override
    public long checkPhone(String id, String phone) {
        return new LambdaQueryChainWrapper<>(UserEntity.class)
                .eq(UserEntity::getPhone, phone)
                .eq(UserEntity::getDelFlag, Constant.NO)
                .ne(StringUtils.isNotBlank(id),UserEntity::getId, id)
                .count();
    }

    @Override
    public ResponseResult importSave(List<UserVO> insertList, List<UserVO> updateList, String userId) throws MyBusinessException {
        List<Map<String, Object>> idUserNameList = new ArrayList<>();
        List<Map<String, Object>> idJobNoList = new ArrayList<>();
        List<Map<String, Object>> idPhoneList = new ArrayList<>();
        List<Map<String, Object>> phoneIdList = new ArrayList<>();
        List<UserEntity> insertEntityList = new ArrayList<>();
        List<UserEntity> updateEntityList = new ArrayList<>();
        if (!insertList.isEmpty()) {
            for (UserVO userVO : insertList) {
                Map<String, Object> map = new HashMap<>();
                if (StringUtils.isNotEmpty(userVO.getUsername())) {
                    map.put("userName", userVO.getUsername());
                    idUserNameList.add(map);
                }
                if (StringUtils.isNotEmpty(userVO.getJobNo())) {
                    map.put("jobNo", userVO.getJobNo());
                    idJobNoList.add(map);
                }
                if (StringUtils.isNotEmpty(userVO.getPhone())) {
                    map.put("phone", userVO.getPhone());
                    idPhoneList.add(map);
                }
                // 加密密码，加盐
                userVO.setPassword(passwordEncoder.encode(defaultPassword));
                //保存
                UserEntity entity = BeanCopy.copyToNewBean(userVO, UserEntity.class);
                // userVO.id是空字符串
                entity.setIsDefaultPwd(Constant.YES);
                entity.setDelFlag(Constant.NO);
                insertEntityList.add(entity);
                Map<String, Object> phoneIdMap = new HashMap<>();
                phoneIdMap.put("id", entity.getId());
                phoneIdMap.put("phone", entity.getPhone());
                phoneIdList.add(phoneIdMap);
            }
        }
        if (!updateList.isEmpty()) {
            for (UserVO userVO : updateList) {
                Map<String, Object> map = new HashMap<>();
                if (StringUtils.isNotEmpty(userVO.getUsername())) {
                    map.put("id", userVO.getId());
                    map.put("userName", userVO.getUsername());
                    idUserNameList.add(map);
                }
                if (StringUtils.isNotEmpty(userVO.getJobNo())) {
                    map.put("id", userVO.getId());
                    map.put("jobNo", userVO.getJobNo());
                    idJobNoList.add(map);
                }
                if (StringUtils.isNotEmpty(userVO.getPhone())) {
                    map.put("id", userVO.getId());
                    map.put("phone", userVO.getPhone());
                    idPhoneList.add(map);
                }
                UserEntity entity = BeanCopy.copyToNewBean(userVO, UserEntity.class);


                updateEntityList.add(entity);
                Map<String, Object> phoneIdMap = new HashMap<>();
                phoneIdMap.put("id", entity.getId());
                phoneIdMap.put("phone", entity.getPhone());
                phoneIdList.add(phoneIdMap);
            }
        }
        Map<String, Object> params = new HashMap<>();
        if (!idUserNameList.isEmpty()) {
            params.put("list", idUserNameList);
            List<UserVO> checkList = baseMapper.checkUserName(params);
            if (null != checkList && !checkList.isEmpty()) {
                throw new MyBusinessException("用户名重复：" + StringUtils.join(
                        checkList.stream().map(UserVO::getUsername).collect(Collectors.toList()), "、"));
            }
        }
        if (!idJobNoList.isEmpty()) {
            params.put("list", idJobNoList);
            List<UserVO> checkList = baseMapper.checkJobNo(params);
            if (null != checkList && !checkList.isEmpty()) {
                throw new MyBusinessException("工号重复：" + StringUtils.join(
                        checkList.stream().map(UserVO::getJobNo).collect(Collectors.toList()), "、"));
            }
        }
        if (!idPhoneList.isEmpty()) {
            params.put("list", idPhoneList);
            List<UserVO> checkList = baseMapper.checkPhone( params);
            if (null != checkList && !checkList.isEmpty()) {
                throw new MyBusinessException("手机号重复：" + StringUtils.join(
                        checkList.stream().map(UserVO::getPhone).collect(Collectors.toList()), "、"));
            }
        }
        if (!insertEntityList.isEmpty()) {
            loginUserMapper.insert(insertEntityList);
        }
        if (!updateEntityList.isEmpty()) {
            loginUserMapper.updateById(updateEntityList);
        }
        return new ResponseResult(phoneIdList);
    }
}
