package com.jiujie.equip.controller.sys;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSort;
import com.jiujie.equip.controller.BaseController;
import com.jiujie.equip.service.sys.IDepartmentService;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.DepartmentVOExt;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author cjq
 * created on  2021/3/10
 */

@RestController
@Tag(name = "部门")
@ApiSort(40)
public class DepartmentController extends BaseController {

    @Resource
    private IDepartmentService departmentService;

    @PostMapping(value = "/sys/department/tree.json")
    @ResponseBody
    @Operation(summary = "部门树")
    @ApiOperationSupport(order = 1)
    public PageCondition<DepartmentVOExt, DepartmentVOExt> getDepartmentTree(@RequestBody PageCondition<DepartmentVOExt, DepartmentVOExt> query) {
        return departmentService.getDepartmentTree(query);
    }

    @GetMapping(value = "/sys/department/find.json")
    @ResponseBody
    @Operation(summary = "根据部门id获取部门")
    @ApiOperationSupport(order = 2)
    public DepartmentVOExt findDepartmentById(@RequestParam("id") String id) {
        return departmentService.findDepartmentById(id);
    }


    @PostMapping("/sys/department/save.json")
    @ResponseBody
    @Operation(summary = "保存部门")
    @ApiOperationSupport(order = 3)
    public ResponseResult saveDepartment(@RequestBody DepartmentVOExt vo) {
        return departmentService.saveDepartment(vo, getCurrentUser().getId());
    }

    @GetMapping(value = "/sys/department/tree-list.json")
    @ResponseBody
    @Operation(summary = "部门树")
    @ApiOperationSupport(order = 4)
    public List<DepartmentVOExt> getDepartmentTreeList() {
        return departmentService.getDepartmentTreeList();
    }


    @PostMapping(value = "/sys/department/delete.json")
    @ResponseBody
    @Operation(summary = "删除")
    @ApiOperationSupport(order = 5)
    public ResponseResult deleteDepartmentById(String id) {
        return departmentService.deleteDepartmentById(id,getCurrentUser().getId());
    }


}
