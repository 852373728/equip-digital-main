package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 */
@Data
@TableName("t_jj_sys_role")
public class RoleEntity extends BaseEntity implements Serializable {
    /** 名称 */
    
    private String name;

    /** 创建日期 */
    
    private Date createTs;

    /** 创建人id */
    
    private String createUserId;

    /** 更新日期 */
    
    private Date updateTs;

    /** 更新人id */
    
    private String updateUserId;

    /** 角色类型 01:超级管理员 02：普通管理员 09：普通用户 */
    
    private String roleType;

    /** 企业id */
    
    private String corpId;

    /** 是否需要仓库关联：1-是，0-否 */
    
    private String needWh;


}