package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 */
@TableName("t_jj_sys_menu")
@Data
public class MenuEntity extends BaseEntity implements Serializable {


    /** 描述 */
    
    private String description;

    /** 名称 */
    
    private String name;

    /** 优先级 */
    
    private Integer priority;

    /** 链接 */
    
    private String url;

    /** 父Id */
    
    private String parentId;

    /** 权限前缀码 */
    
    private String permissionPrefixCode;



    /** 菜单类型：1-网站，2-PDA */
    
    private String menuType;

    /** 菜单系统来源 */
    
    private String systemSource;

   
}