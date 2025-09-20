package com.jiujie.equip.controller.sys;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSort;
import com.google.common.collect.Lists;
import com.jiujie.equip.controller.BaseController;
import com.jiujie.equip.enumerate.RoleTypeEnum;
import com.jiujie.equip.service.sys.IMenuService;
import com.jiujie.equip.util.Constant;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.util.TreeUtils;
import com.jiujie.equip.vo.sys.MenuVOExt;
import com.jiujie.equip.vo.sys.RouterMenu;
import com.jiujie.equip.vo.sys.TreeSelectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/sys/menu")
@Tag(name = "菜单相关")
@ApiSort(20)
public class MenuController extends BaseController {

    @Resource
    private IMenuService menuService;
//    @Autowired
//    private IPermissionService permissionService;

    @RequestMapping(method = RequestMethod.POST, value = "/getMenuPage.json")
    @ResponseBody
    @ApiOperationSupport(order = 1)
    @Operation(summary = "列表")
    public PageCondition<MenuVOExt, MenuVOExt> getMenuPage(@RequestBody PageCondition<MenuVOExt, MenuVOExt> page) {
        return menuService.getMenuPage(page);
    }

    @GetMapping(value = "/findSideMenuList.json")
    @ResponseBody
    public List<RouterMenu> findSideMenuList() {
        return menuService.findSideMenuList(getCurrentUser());
    }

    @GetMapping(value = "/findMenuListWithPermission.json")
    @ResponseBody
    public List<MenuVOExt> findMenuListWithPermission() {
        String userId = null;
        if (!getCurrentUser().getRoleTypes().contains(RoleTypeEnum._01.getCode())) {
            userId = getCurrentUser().getId();
        }
        return menuService.findMenuListWithPermission(userId);
    }

    @GetMapping(value = "/getMenuTree.json")
    @ResponseBody
    public List<TreeSelectNode> getMenuTree() {
        List<TreeSelectNode> tree = TreeUtils.getTreeForSelect(menuService.getMenuTree());
        TreeSelectNode root = new TreeSelectNode();
        root.setId(Constant.MENU_ROOT_ID);
        root.setValue(Constant.MENU_ROOT_ID);
        root.setLabel(Constant.MENU_ROOT_NAME);
        root.setChildren(tree);
        return Lists.newArrayList(root);
    }

    @GetMapping(value = "/getRootMenuList.json")
    @ResponseBody
    public List<MenuVOExt> getMenuListWithRoot() {
        List<MenuVOExt> list = menuService.getMenuList();
        MenuVOExt root = new MenuVOExt();
        root.setId(Constant.MENU_ROOT_ID);
        root.setName(Constant.MENU_ROOT_NAME);
        root.setUrl("/");
        list.add(root);
        return list;
    }

    @RequestMapping(value = "/getMenuById.json", method = RequestMethod.GET)
    @ResponseBody
    public MenuVOExt getMenuById(@RequestParam("id") String id) {
        return menuService.getMenuById(id);
    }

    @RequestMapping(value = "/saveMenu.json", method = RequestMethod.POST)
    @ResponseBody
    public ResponseResult save(@RequestBody MenuVOExt vo) {
        return menuService.save(vo);
    }

    @PostMapping(value = "/deleteMenu.json")
    @ResponseBody
    public ResponseResult deleteMenu(@RequestParam("id") String id) {
        return menuService.deleteMenu(id);
    }
//
//    @PostMapping(value = "/deletePermission.json")
//    @ResponseBody
//    public ResponseResult deletePermission(String id) {
//        return permissionService.delete(id);
//    }

}
