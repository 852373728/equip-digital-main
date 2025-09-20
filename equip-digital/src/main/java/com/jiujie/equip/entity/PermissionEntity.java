package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.security.core.GrantedAuthority;

import java.io.Serializable;

/**
 * 
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_jj_sys_permission")
public class PermissionEntity extends BaseEntity implements Serializable, GrantedAuthority {

    /** 名称 */
    
    private String name;

    /** 菜单Id */
    
    private String menuId;

    /** 描述 */
    
    private String description;

    /**  */
    
    private String code;

    @TableField(exist = false)
    private String authority;

    @Override
    public String getAuthority() {
        return this.authority;
    }


}