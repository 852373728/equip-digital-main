package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.CodeEntity;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.vo.sys.CodeVO;
import com.jiujie.equip.vo.sys.CodeVOExt;

import java.util.List;
import java.util.Map;

public interface CodeMapper extends BaseMapper<CodeEntity> {
    PageCondition<CodeVOExt, CodeVOExt> findCodeList(PageCondition<CodeVOExt, CodeVOExt> page);
    List<CodeVOExt> findCodeList(Map<String, Object> params);


    List<CodeVOExt> findCodeGroupList(Map<String, Object> params);

    CodeVO findExpRemindDays(Map<String, Object> params);
}
