package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.entity.MenuEntity;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.MenuVOExt;
import com.jiujie.equip.vo.sys.RouterMenu;

import java.util.List;

/**
 * @author xiezm
 */
public interface IMenuService extends IService<MenuEntity> {

    /**
     * 获取单位页面信息
     *
     * @param page 页面信息
     * @return 页面信息
     */
    PageCondition<MenuVOExt, MenuVOExt> getMenuPage(PageCondition<MenuVOExt, MenuVOExt> page);

    /**
     * @return 获取菜单列表
     */
    List<MenuVOExt> getMenuList();

    /**
     * 菜单树
     *
     * @return 列表
     */
    List<MenuVOExt> getMenuTree();

    /**
     * 根据ID获取菜单对象
     *
     * @param id 主键
     * @return 对象
     */
    MenuVOExt getMenuById(String id);

    /**
     * 菜单列表包含权限
     *
     * @return 列表
     */
    List<MenuVOExt> findMenuListWithPermission(String userId);

    /**
     * 首页左侧菜单栏
     *
     * @param userEntity 当前用户
     * @return 菜单树
     */
    List<RouterMenu> findSideMenuList(UserEntity userEntity);

    /**
     * 保存菜单
     *
     * @param menu 菜单
     * @return 响应结果
     */
    ResponseResult save(MenuVOExt menu) throws MyBusinessException;

    ResponseResult deleteMenu(String id);

//    /**
//     * 获取当前用户PDA菜单
//     * @param userId
//     * @return
//     */
//    List<MenuVO> getCurPdaMenuList(String userId);
}
