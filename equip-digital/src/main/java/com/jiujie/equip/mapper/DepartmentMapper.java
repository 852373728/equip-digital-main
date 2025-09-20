package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.DepartmentEntity;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.vo.sys.DepartmentVOExt;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface DepartmentMapper extends BaseMapper<DepartmentEntity> {

    PageCondition<DepartmentVOExt, DepartmentVOExt> getDepartmentTree(PageCondition<DepartmentVOExt, DepartmentVOExt> page);

    DepartmentVOExt findDepartmentById(@Param("id") String id);

    List<String> countByTreeId(@Param("id") String id);

    Long getDepartmentTreeCount(Map<String, Object> params);
}
