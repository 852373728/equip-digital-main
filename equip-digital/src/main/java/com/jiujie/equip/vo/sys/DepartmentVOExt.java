package com.jiujie.equip.vo.sys;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author cjq
 * created on  2020/09/01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DepartmentVOExt extends DepartmentVO {

    @Schema(description = "父级部门名称")
    private String parentName;

    @Schema(description = "部门负责人名称")
    private String managerName;

    @Schema(description = "操作人名称")
    private String updateUsername;

    @Schema(description = "子部门列表")
    private List<DepartmentVOExt> children = new ArrayList<>();


    public void addChild(DepartmentVOExt child) {
        if (children == null) {
            children = new ArrayList<>();
        }
        children.add(child);
    }

}