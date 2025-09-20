package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 */
@Data
@TableName("t_jj_sys_department")
public class DepartmentEntity extends BaseEntity implements Serializable {
    /** 部门名称 */
    
    private String departmentName;

    /** 父部门ID */
    
    private String parentId;

    /** 排序 */
    
    private Integer sort;

    /** 删除标记 0=未删除 1=已删除 */
    
    private String delFlag;

    /**  */
    
    private Date createTs;

    /**  */
    
    private String createUserId;

    /**  */
    
    private Date updateTs;

    /**  */
    
    private String updateUserId;

    /** 部门负责人ID */
    
    private String managerId;

}