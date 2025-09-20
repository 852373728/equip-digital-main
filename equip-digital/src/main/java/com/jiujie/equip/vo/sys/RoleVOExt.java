package com.jiujie.equip.vo.sys;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleVOExt extends RoleVO {

    private List<String> permissionIds;

    private String userId;
}