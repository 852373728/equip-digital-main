package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 */
@Data
@TableName("t_jj_sys_code")
public class CodeEntity extends BaseEntity implements Serializable {


    /** 字典分类代码，如产品类型代码PRODUCT_TYPE */
    
    private String typeCode;

    /** 字典分类名称，如产品类型 */
    
    private String typeName;

    /** 列表的中文值，如贷款 */
    
    private String configName;

    /** 列表值的编码，如LB */
    
    private String configCode;

    /** 列表中显示的顺序号，如1,2,3 */
    
    private Short indexNo;

    /** 描述或备注信息 */
    
    private String remark;

    /** 是否默认（如默认选中、默认展示等）：0-否 1-是 */
    
    private String isDefault;

    /** 父编码 */
    
    private String parentCode;



}