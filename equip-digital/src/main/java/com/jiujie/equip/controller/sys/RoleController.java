package com.jiujie.equip.controller.sys;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSort;
import com.jiujie.equip.controller.BaseController;
import com.jiujie.equip.service.sys.IRolePermissionService;
import com.jiujie.equip.service.sys.IRoleService;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.RoleVO;
import com.jiujie.equip.vo.sys.RoleVOExt;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sys/role")
@Tag(name = "角色相关")
@ApiSort(30)
public class RoleController extends BaseController {

    @Autowired
    private IRoleService roleService;
    @Autowired
    private IRolePermissionService rolePermissionService;

    /**
     * 列表
     *
     * @param page      页面参数
     * @return 页面信息
     */
    @RequestMapping(value = "/getRolePage.json", method = RequestMethod.POST)
    @ResponseBody
    @Operation(summary = "角色分页")
    @ApiOperationSupport(order = 1)
    public PageCondition<RoleVOExt, RoleVOExt> getRolePage(@RequestBody PageCondition<RoleVOExt, RoleVOExt> page) {
        return roleService.getRolePage(page);
    }

    /**
     * 下拉列表
     *
     * @param inputValue 查询条件
     * @return 页面信息
     */
    @RequestMapping(value = "/findRoleSelectList.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "角色下拉列表")
    @ApiOperationSupport(order = 2)
    public List<RoleVOExt> findSelectList(@RequestParam(value = "inputValue", required = false) String inputValue) {
        return roleService.findSelectList(inputValue, getCurrentUser().getRoleTypes());
    }

    @GetMapping(value = "/findPermissionIdsByRoleId.json")
    @ResponseBody
    @Operation(summary = "角色权限列表")
    @ApiOperationSupport(order = 3)
    public List<String> findPermissionIdsByRoleId(@RequestParam("roleId") String roleId) {
        return rolePermissionService.findPermissionIdsByRoleId(roleId);
    }

    @RequestMapping(value = "/getRoleById.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "角色详情")
    @ApiOperationSupport(order = 4)
    public RoleVO getRoleById(@RequestParam("roleId") String roleId) {
        return roleService.getRoleById(roleId);
    }

    @RequestMapping(value = "/save.json", method = RequestMethod.POST)
    @ResponseBody
    @Operation(summary = "保存角色")
    @ApiOperationSupport(order = 5)
    public ResponseResult save(@RequestBody RoleVOExt vo) {
        return roleService.save(vo, getCurrentUser().getId());
    }

    @RequestMapping(value = "/deleteRole.json", method = RequestMethod.POST)
    @ResponseBody
    @Operation(summary = "删除角色")
    @ApiOperationSupport(order = 6)
    public ResponseResult delete(String id) {
        return roleService.delete(id);
    }

}
