package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Maps;
import com.jiujie.equip.entity.RoleEntity;
import com.jiujie.equip.mapper.RoleMapper;
import com.jiujie.equip.service.sys.IRolePermissionService;
import com.jiujie.equip.service.sys.IRoleService;
import com.jiujie.equip.service.sys.IUserRoleService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.RoleVO;
import com.jiujie.equip.vo.sys.RoleVOExt;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author cjq
 * created on  2021/03/11
 */
@Service
@Transactional
public class RoleService extends ServiceImpl<RoleMapper, RoleEntity> implements IRoleService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.RoleMapper";

    @Autowired
    private IRolePermissionService rolePermissionService;

    @Autowired
    private IUserRoleService userRoleService;

    @Override
    public PageCondition<RoleVOExt, RoleVOExt> getRolePage(PageCondition<RoleVOExt, RoleVOExt> page) {
//        Map<String, Object> params = Maps.newHashMap();
//        params.put("page", page);
//        params.put("condition", page.getCondition() == null ? new RoleVOExt() : page.getCondition());
//        List<RoleVOExt> list = this.getMyBatisDao().selectListBySql(MAPPER_NAMESPACE + ".findRoleList", params);
//        int count = this.getMyBatisDao().selectOneBySql(MAPPER_NAMESPACE + ".countRole", params);
//        page.setTotalRecord(count);
//        page.setRecords(list);
        return page;
    }

    @Override
    public List<RoleVOExt> findList(RoleVOExt condition) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("condition", condition);
        return baseMapper.findRoleList(params);
    }

    @Override
    public List<RoleVOExt> findSelectList(String inputValue, List<String> roleTypes) {
        Map<String, Object> params = Maps.newHashMap();
        // 获取权限最大的角色类型（值越小权限越大）
        String roleType = roleTypes.stream().min(String.CASE_INSENSITIVE_ORDER).orElse(null);
        params.put("inputValue", inputValue);
        params.put("roleType", roleType);
        List<RoleVOExt> list = baseMapper.findRoleSelectList(params);
        // 非【系统管理员】没有【参数配置员】权限
        /*if (!roleTypes.contains(RoleTypeEnum._01.getCode())) {
            list.removeIf(type -> type.getRoleType().equals(RoleTypeEnum._11.getCode()));
        }*/
        return list;
    }

    @Override
    public ResponseResult save(RoleVOExt roleVO, String userId) {
        RoleEntity saveEntity = new RoleEntity();
        if (countByName(roleVO.getId(), roleVO.getCorpId(), roleVO.getName()) > 0) {
            return new ResponseResult(false, "name", roleVO.getName() + " 已经存在");
        }
        BeanCopy.copyProperties(roleVO, saveEntity);
        //新增
        if (StringUtils.isEmpty(roleVO.getId())) {
            //保存

            baseMapper.insert(saveEntity);
            //修改
        } else {

            //保存
            baseMapper.updateById(saveEntity);
            //删除 角色关联权限
            if (StringUtils.isNotEmpty(roleVO.getId())) {
                rolePermissionService.deleteByRoleId(roleVO.getId());
            }

        }
        //批量新增
        rolePermissionService.batchAdd(roleVO.getPermissionIds(), saveEntity.getId());
        return new ResponseResult(true, null, "保存成功", saveEntity.getId());
    }

    @Override
    public ResponseResult delete(String id) {
        if (userRoleService.countByRoleId(id) > 0) {
            return new ResponseResult(false, null, "删除失败，还有用户正在使用，不允许删除");
        }
        //删除 角色关联权限
        rolePermissionService.deleteByRoleId(id);
        //删除角色
        baseMapper.deleteById(id);
        return new ResponseResult("删除成功");
    }

    @Override
    public List<RoleVOExt> findByCorpId(String corpId) {
        List<RoleEntity> list = new LambdaQueryChainWrapper<>(RoleEntity.class).eq(RoleEntity::getCorpId, corpId).list();
        return BeanCopy.createNewList(list, RoleVOExt.class);
    }

    @Override
    public RoleVO getRoleById(String roleId) {
        RoleEntity entity = baseMapper.selectById(roleId);
        return BeanCopy.copyToNewBean(entity, RoleVO.class);
    }

    @Override
    public List<RoleVOExt> findListByUserId(String userId) {
        RoleVOExt condition = new RoleVOExt();
        condition.setUserId(userId);
        return findList(condition);
    }

    @Override
    public RoleVOExt getRoleByType(String roleType) {
        List<RoleEntity> list = new LambdaQueryChainWrapper<>(RoleEntity.class).eq(RoleEntity::getRoleType, roleType).list();
        if (!CollectionUtils.isEmpty(list)){
            BeanCopy.copyToNewBean(list.get(0), RoleVOExt.class);
        }
        return null;
    }

    private long countByName(String id, String corpId, String name) {

        return new LambdaQueryChainWrapper<>(RoleEntity.class)
                .eq(RoleEntity::getName, name)
                .eq(StringUtils.isNotEmpty(id),RoleEntity::getId, id)
                .eq(StringUtils.isNotEmpty(corpId),RoleEntity::getCorpId, corpId)
                .count();
    }

    @Override
    public List<RoleVOExt> findListByUserIdList(List<String> userIdList) {
        return baseMapper.findListByUserIdList(userIdList);
    }
}