package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 
 */
@EqualsAndHashCode(callSuper = true)
@TableName("t_jj_sys_role_permission")
@Data
public class RolePermissionEntity extends BaseEntity implements Serializable {
    /** 角色Id */
    
    private String roleId;

    /** 权限Id */
    
    private String permissionId;


}