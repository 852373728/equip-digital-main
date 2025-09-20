package com.jiujie.equip.vo.sys;


import com.jiujie.equip.vo.BaseVO;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Date;

/** 自动生成的VO,请不要修改 */
public class DepartmentVO extends BaseVO implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description =  "主键")
    private String id;

    @Schema(description =  "部门名称")
    private String departmentName;

    @Schema(description =  "父部门ID")
    private String parentId;

    @Schema(description =  "排序")
    private Integer sort;

    @Schema(description =  "删除标记 0=未删除 1=已删除")
    private String delFlag;

    @Schema(description =  "")
    private Date createTs;

    @Schema(description =  "")
    private String createUserId;

    @Schema(description =  "")
    private Date updateTs;

    @Schema(description =  "")
    private String updateUserId;

    @Schema(description =  "部门负责人ID")
    private String managerId;



    /**
     * 主键
     */
    public String getId() {
        return id;
    }

    /**
     * 主键
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 部门名称
     */
    public String getDepartmentName() {
        return departmentName;
    }

    /**
     * 部门名称
     */
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    /**
     * 父部门ID
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * 父部门ID
     */
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    /**
     * 排序
     */
    public Integer getSort() {
        return sort;
    }

    /**
     * 排序
     */
    public void setSort(Integer sort) {
        this.sort = sort;
    }

    /**
     * 删除标记 0=未删除 1=已删除
     */
    public String getDelFlag() {
        return delFlag;
    }

    /**
     * 删除标记 0=未删除 1=已删除
     */
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    /**
     * 
     */
    public Date getCreateTs() {
        return createTs;
    }

    /**
     * 
     */
    public void setCreateTs(Date createTs) {
        this.createTs = createTs;
    }

    /**
     * 
     */
    public String getCreateUserId() {
        return createUserId;
    }

    /**
     * 
     */
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    /**
     * 
     */
    public Date getUpdateTs() {
        return updateTs;
    }

    /**
     * 
     */
    public void setUpdateTs(Date updateTs) {
        this.updateTs = updateTs;
    }

    /**
     * 
     */
    public String getUpdateUserId() {
        return updateUserId;
    }

    /**
     * 
     */
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }

    /**
     * 部门负责人ID
     */
    public String getManagerId() {
        return managerId;
    }

    /**
     * 部门负责人ID
     */
    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

}