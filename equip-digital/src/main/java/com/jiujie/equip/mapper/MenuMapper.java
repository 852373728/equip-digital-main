package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.MenuEntity;
import com.jiujie.equip.vo.sys.MenuVOExt;

import java.util.List;
import java.util.Map;

public interface MenuMapper extends BaseMapper<MenuEntity> {
    List<MenuVOExt> findAll(Map<String, Object> params);

    List<MenuVOExt> findMenuListWithPermission(Map<String, Object> params);
}
