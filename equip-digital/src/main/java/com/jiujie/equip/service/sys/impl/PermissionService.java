package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.jiujie.equip.entity.BaseEntity;
import com.jiujie.equip.entity.PermissionEntity;
import com.jiujie.equip.mapper.PermissionMapper;
import com.jiujie.equip.service.sys.IPermissionService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.PermissionVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author xiezm
 */
@Service
@Transactional
public class PermissionService extends ServiceImpl<PermissionMapper, PermissionEntity> implements IPermissionService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.PermissionMapper";

//    @Autowired
//    IRolePermissionService rolePermissionService;
//
    @Override
    public List<String> findPermissionCodeListByRoleIds(List<String> roleIds) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("roleIds", roleIds);
        return baseMapper.findPermissionCodeListByRoleIds(params);
    }


    @Override
    public List<PermissionVO> findByMenuId(String menuId) {
        LambdaQueryWrapper<PermissionEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PermissionEntity::getMenuId, menuId);
        List<PermissionEntity> entityList = baseMapper.selectList(queryWrapper);
        return BeanCopy.createNewList(entityList, PermissionVO.class);
    }

//    @Override
//    public ResponseResult delete(String id) {
//        if (rolePermissionService.countByPermissionId(id) > 0) {
//            return new ResponseResult(false, null, "删除失败！权限已经分配使用中，无法修改！");
//        }
//
//        PermissionEntityCondition condition = new PermissionEntityCondition();
//        condition.createCriteria().andIdEqualTo(id);
//        if (this.deleteByCondition(condition) > 0) {
//            return new ResponseResult("删除成功！");
//        }
//        return new ResponseResult(false, null, "删除失败！");
//    }
//
    @Override
    public int deleteByMenuId(String menuId) {
        new LambdaUpdateChainWrapper<>(PermissionEntity.class).eq(PermissionEntity::getMenuId, menuId).remove();
        return 1;
    }

    @Override
    public Set<String> findIdsByMenuId(String menuId) {
        return new LambdaQueryChainWrapper<>(PermissionEntity.class)
                .eq(PermissionEntity::getMenuId, menuId)
                .select(PermissionEntity::getId)
                .list()
                .stream()
                .map(BaseEntity::getId)
                .collect(Collectors.toSet());
    }

    @Override
    public ResponseResult saveList(String menuId, List<PermissionVO> permissions) {
        List<PermissionVO> addVOList = permissions.stream().filter(item -> StringUtils.isEmpty(item.getId())).collect(Collectors.toList());
        List<PermissionVO> modifyVOList = Lists.newArrayList(permissions);
        modifyVOList.removeAll(addVOList);
        //新增
        for (PermissionVO addEntity : addVOList) {
            addEntity.setMenuId(menuId);
        }
        baseMapper.insert(BeanCopy.createNewList(addVOList, PermissionEntity.class));
        //修改
        baseMapper.updateById(BeanCopy.createNewList(modifyVOList, PermissionEntity.class));
        //删除
        return new ResponseResult(true);
    }

    @Override
    public ResponseResult countByPermissionIds(Set<String> permissionIds) {
        StringBuilder existBuilder = new StringBuilder();

        Map<String, Object> parameterMap = new HashMap<>();
        parameterMap.put("permissionIds", permissionIds);
        List<PermissionEntity> list = baseMapper.findPermissionJoinRolePermission(parameterMap);
        for (PermissionEntity entity : list) {
            if (entity != null) {
                existBuilder.append(entity.getCode());
                existBuilder.append(',');
            }
        }

        if (StringUtils.isNotEmpty(existBuilder)) {
            existBuilder.append(" 已经配置使用中");
            return new ResponseResult(existBuilder.toString(), false);
        } else {
            return new ResponseResult(true);
        }
    }

}
