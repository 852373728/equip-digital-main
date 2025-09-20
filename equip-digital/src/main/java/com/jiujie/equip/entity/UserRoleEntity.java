package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 */
@Data
@TableName("t_jj_sys_user_role")
public class UserRoleEntity extends BaseEntity implements Serializable {


    /** 角色Id */
    
    private String roleId;

    /** 用户Id */
    
    private String userId;





}