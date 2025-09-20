package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jiujie.equip.entity.DepartmentEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.mapper.DepartmentMapper;
import com.jiujie.equip.mapper.UserMapper;
import com.jiujie.equip.service.sys.IDepartmentService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.util.Constant;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.DepartmentVOExt;
import com.jiujie.equip.vo.sys.UserVO;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author hornyun
 */
@Service
@Transactional
public class DepartmentService extends ServiceImpl<DepartmentMapper, DepartmentEntity> implements IDepartmentService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.DepartmentMapper";

    @Resource
    private UserMapper userMapper;

    @Resource
    private DepartmentMapper departmentMapper;

    @Override
    public ResponseResult saveDepartment(DepartmentVOExt vo, String userId) throws MyBusinessException {


        String parentId = vo.getParentId();

        if (StringUtils.isNotEmpty(vo.getId()) && StringUtils.isNotEmpty(parentId)) {
            if (vo.getId().equals(parentId)) {
                return new ResponseResult(false, "", "部门上级单位不能选择自己！", null);
            }
            List<String> subIds = baseMapper.countByTreeId(vo.getId());

            if (!CollectionUtils.isEmpty(subIds) && subIds.contains(parentId)) {
                return new ResponseResult(false, "", "部门上级单位不能选择自己及其子单位！", null);
            }
        }

        LambdaQueryWrapper<DepartmentEntity> condition = new LambdaQueryWrapper<>();

        if (StringUtils.isNotEmpty(vo.getId())) {
            if (StringUtils.isEmpty(parentId)) {
                condition.ne(DepartmentEntity::getId, vo.getId())
                        .eq(DepartmentEntity::getDepartmentName, vo.getDepartmentName())
                        .eq(DepartmentEntity::getDelFlag, Constant.NO)
                        .isNull(DepartmentEntity::getParentId);
            } else {
                condition.ne(DepartmentEntity::getId, vo.getId())
                        .eq(DepartmentEntity::getDepartmentName, vo.getDepartmentName())
                        .eq(DepartmentEntity::getDelFlag, Constant.NO)
                        .eq(DepartmentEntity::getParentId, parentId);
            }

            long count = baseMapper.selectCount( condition);
            if (count > 0) {
                return new ResponseResult(false, "", "部门名称已存在！", null);
            }
        } else {
            if (StringUtils.isEmpty(parentId)) {
                condition.eq(DepartmentEntity::getDepartmentName, vo.getDepartmentName())
                        .eq(DepartmentEntity::getDelFlag, Constant.NO)
                        .isNull(DepartmentEntity::getParentId);
            } else {
                condition.eq(DepartmentEntity::getDepartmentName, vo.getDepartmentName())
                        .eq(DepartmentEntity::getDelFlag, Constant.NO)
                        .eq(DepartmentEntity::getParentId, parentId);
            }

            long count = baseMapper.selectCount(condition);
            if (count > 0) {
                return new ResponseResult(false, "", "部门名称已存在！", null);
            }
        }


        DepartmentEntity entity = BeanCopy.copyToNewBean(vo, DepartmentEntity.class);
        if (StringUtils.isEmpty(entity.getId())) {
            baseMapper.insert(entity);
        } else {
            baseMapper.updateById(entity);
        }
        return new ResponseResult(true, "", "保存成功！", entity.getId());
    }


    @Override
    public ResponseResult deleteDepartmentById(String id, String currentUserId) throws MyBusinessException {
        LambdaQueryWrapper<UserVO> userVOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userVOLambdaQueryWrapper.eq(UserVO::getDepartmentId, id).eq(UserVO::getDelFlag, Constant.NO);
        Long count = userMapper.selectCount(userVOLambdaQueryWrapper);
        if (count > 0) {
            throw new MyBusinessException("该部门底下存在人员，不允许删除！");
        }
        DepartmentEntity departmentEntity = baseMapper.selectById( id);
        if (departmentEntity != null) {
            long checkCount = new LambdaQueryChainWrapper<>(DepartmentEntity.class).eq(DepartmentEntity::getParentId, id).eq(DepartmentEntity::getDelFlag, Constant.NO).count();

            if (checkCount > 0) {
                return new ResponseResult(false, "", "该部门下存在子部门，不允许删除！", null);
            }

            departmentEntity.setDelFlag(Constant.YES);
            baseMapper.updateById(departmentEntity);
            return new ResponseResult(true, "", "删除成功！", null);
        } else {
            return new ResponseResult(false, "", "部门不存在！", null);
        }
    }



    @Override
    public PageCondition<DepartmentVOExt, DepartmentVOExt> getDepartmentTree(PageCondition<DepartmentVOExt, DepartmentVOExt> page) {
        page = departmentMapper.getDepartmentTree(page);
        return page;
    }


    @Override
    public DepartmentVOExt findDepartmentById(String id) {

        return departmentMapper.findDepartmentById(id);
    }

    @Override
    public List<DepartmentVOExt> getDepartmentTreeList() {
        PageCondition<DepartmentVOExt, DepartmentVOExt> departmentTree = getDepartmentTree(PageCondition.noPage());
        if (departmentTree != null) {
            return departmentTree.getRecords();
        }
        return null;
    }
}
