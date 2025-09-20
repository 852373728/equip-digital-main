package com.jiujie.equip.service.sys.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.jiujie.equip.entity.MenuEntity;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.mapper.MenuMapper;
import com.jiujie.equip.service.sys.IMenuService;
import com.jiujie.equip.service.sys.IPermissionService;
import com.jiujie.equip.service.sys.IRolePermissionService;
import com.jiujie.equip.util.*;
import com.jiujie.equip.vo.sys.MenuMeta;
import com.jiujie.equip.vo.sys.MenuVOExt;
import com.jiujie.equip.vo.sys.RouterMenu;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * @author cjq
 */
@Service
@Transactional
@Slf4j
public class MenuService extends ServiceImpl<MenuMapper, MenuEntity> implements IMenuService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.base.sys.sqlmapper.MenuMapper";
    private static final String MENU_ROOT_ID = "1";
    private static final String FIRST_LEVEL_MENU = "layout";
    private static final String VUE_SUFFIX = ".vue";
    private static final String PARENT_URL = "/#";

    @Resource
    IRolePermissionService rolePermissionService;

    @Resource
    IPermissionService permissionService;

    private List findMenuList(MenuVOExt condition) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("condition", condition);
        List<MenuVOExt> list = baseMapper.findAll(params);

        if (Constant.YES.equals(condition.getHasPermission())) {
            for (MenuVOExt vo : list) {
                vo.setPermissions(permissionService.findByMenuId(vo.getId()));
            }
        }

        if (Constant.YES.equals(condition.getIsSideMenu())) {
            return transferRouteMenu(list);
        }

        return list;
    }


    @Override
    public PageCondition<MenuVOExt, MenuVOExt> getMenuPage(PageCondition<MenuVOExt, MenuVOExt> page) {
        List<MenuVOExt> records = findMenuList(page.getCondition());
        page.setTotal(records.size());
        page.setRecords(records);
        return page;
    }

    @Override
    public List<MenuVOExt> getMenuList() {
        MenuVOExt condition = new MenuVOExt();
        condition.setHasRoot(Constant.YES);
        return findMenuList(condition);
    }

    @Override
    public List<MenuVOExt> getMenuTree() {
        MenuVOExt condition = new MenuVOExt();
        condition.setHasRoot(Constant.YES);
        return findMenuTree(condition);
    }

    @Override
    public MenuVOExt getMenuById(String id) {
        MenuEntity menuEntity = baseMapper.selectById(id);
        MenuVOExt menuVO = new MenuVOExt();
        BeanUtils.copyProperties(menuEntity, menuVO);
        menuVO.setPermissions(permissionService.findByMenuId(menuVO.getId()));
        return menuVO;
    }

    @Override
    public List<MenuVOExt> findMenuListWithPermission(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);

        return baseMapper.findMenuListWithPermission(params);
    }

    @Override
    public List<RouterMenu> findSideMenuList(UserEntity userEntity) {
        if (userEntity.getRoleIds() != null && !userEntity.getRoleIds().isEmpty()) {
            MenuVOExt condition = new MenuVOExt();
            condition.setIsSideMenu(Constant.YES);
            condition.setRoleIds(userEntity.getRoleIds());
            return findMenuTree(condition);
        } else {
            return null;
        }
    }

    private <MenuNode> List<MenuNode> findMenuTree(MenuVOExt condition) {
        List<MenuNode> list = (List<MenuNode>) findMenuList(condition);
        List<MenuNode> result = generateTree(list);
        for (MenuNode menuNode : result) {
            List<MenuNode> children = (List<MenuNode>) BeanPropertyUtil.getBeanProperty(menuNode, "children");
            if (!children.isEmpty()) {
                sortTree(children);
                for (MenuNode menuChildNode : children) {
                    List<MenuNode> grandchildren = (List<MenuNode>) BeanPropertyUtil.getBeanProperty(menuChildNode, "children");
                    if (!grandchildren.isEmpty()) {
                        sortTree(grandchildren);
                    }
                }
            }
        }
        sortTree(result);
        return result;
    }


    private <MenuNode> void sortTree(List<MenuNode> list) {
        list.sort(Comparator.comparingInt(menuNode -> (int) BeanPropertyUtil.getBeanProperty(menuNode, "priority")));
    }

    private List<RouterMenu> transferRouteMenu(List<MenuVOExt> menus) {
        List<RouterMenu> routerMenus = new ArrayList<>();
        try {
            for (MenuVOExt menuVO : menus) {
                RouterMenu menu = new RouterMenu();
                menu.setId(menuVO.getId());
                menu.setPath(menuVO.getUrl().replace(VUE_SUFFIX, ""));
                menu.setName(menuVO.getPermissionPrefixCode());
                MenuMeta meta = new MenuMeta();
                meta.setIcon(menuVO.getPermissionPrefixCode());
                //如果使用前端vue-i18n对菜单进行国际化，则title設置为code，且code需要与国际化资源文件中的key值一致
                meta.setTitle(menuVO.getName());
                menu.setPriority(menuVO.getPriority());
                menu.setParentId(menuVO.getParentId());
                menu.setComponent(getComponentByPath(menuVO.getUrl(), isParent(menuVO)));
                menu.setMeta(meta);
                menu.setHidden(false);
                routerMenus.add(menu);

            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return routerMenus;
    }


    private boolean isParent(MenuVOExt menuVO) {
        return menuVO.getUrl().contains(PARENT_URL);
    }

    private String getComponentByPath(String path, boolean isParent) {
        if (isParent) {
            return FIRST_LEVEL_MENU;
        }
        return "views" + path;
    }

    @SuppressWarnings("unchecked")
    private <MenuNode> List<MenuNode> generateTree(List<MenuNode> list) {
        List<MenuNode> result = Lists.newArrayList();
        Map<String, MenuNode> map = ListUtils.toMap(list, "id");
        for (Map.Entry<String, MenuNode> entry : map.entrySet()) {
            MenuNode menuNode = entry.getValue();
            String parentId = Optional.ofNullable(BeanPropertyUtil.getBeanProperty(menuNode, "parentId")).orElse("").toString();
            if (!parentId.equals(MENU_ROOT_ID)) {
                MenuNode parentNode = map.get(parentId);
                if (parentNode != null) {
                    List<MenuNode> children = (List<MenuNode>) BeanPropertyUtil.getBeanProperty(parentNode, "children");
                    children.add(menuNode);
                }
            } else {
                result.add(menuNode);
            }
        }
        return result;
    }

    @Override
    public ResponseResult save(MenuVOExt menu) {
        MenuEntity saveEntity=new MenuEntity();
        if (StringUtils.isEmpty(menu.getParentId())) {
            throw new MyBusinessException("保存失败，上级菜单不能为空！");
        }
        if (countByPermissionPrefixCode(menu.getId(), menu.getPermissionPrefixCode()) > 0) {
            throw new MyBusinessException("保存失败，权限码" + menu.getPermissionPrefixCode() + " 已经存在！");
        }
        BeanUtils.copyProperties(menu, saveEntity);
        if (menu.getId() == null) {
            baseMapper.insert(saveEntity);
        } else {
            if (menu.getId().equals(menu.getParentId())) {
                throw new MyBusinessException("保存失败，当前菜单的上级不能是自己");
            }
            //保存
            baseMapper.updateById(saveEntity);
        }

        //保存(新增、修改、删除)权限
        if (menu.getPermissions() != null && !menu.getPermissions().isEmpty()) {
            permissionService.saveList(saveEntity.getId(), menu.getPermissions());
        }

        return new ResponseResult("保存成功！");
    }

    @Override
    public ResponseResult deleteMenu(String id) {
        //判断子
        if (countChildrenByParentId(id) > 0) {
            throw new MyBusinessException("删除失败，存在子菜单关联，不允许删除！");
        }
        //查询菜单权限Id集合
        Set<String> permissionIds = permissionService.findIdsByMenuId(id);
        if (!CollectionUtils.isEmpty(permissionIds)){
            //判断角色权限表是否关联
            ResponseResult responseResult = permissionService.countByPermissionIds(permissionIds);
            if (!responseResult.isSuccess()) {
                throw new MyBusinessException(responseResult.getMessage() + "，不允许删除！");
            }
        }

        //删除菜单权限
        permissionService.deleteByMenuId(id);
        List<String> permissionIdList = new ArrayList<>(permissionIds);
        //删除已配置的菜单权限的角色
        rolePermissionService.deleteByPermissionIds(permissionIdList);
        baseMapper.deleteById( id);
        return new ResponseResult("删除成功");
    }

//    @Override
//    public List<MenuVO> getCurPdaMenuList(String userId) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("userId", userId);
//        return this.getMyBatisDao().selectListBySql(MAPPER_NAMESPACE + ".getCurPdaMenuList", params);
//    }
//
    private long countByPermissionPrefixCode(String id, String permissionPrefixCode) {
        return new LambdaQueryChainWrapper<>(MenuEntity.class)
                .eq(MenuEntity::getPermissionPrefixCode, permissionPrefixCode)
                .ne(StringUtils.isNotBlank(id),MenuEntity::getId, id).count();
    }

    private long countChildrenByParentId(String parentId) {
        return new LambdaQueryChainWrapper<>(MenuEntity.class)
                .eq(MenuEntity::getParentId, parentId)
                .count();
    }

}
