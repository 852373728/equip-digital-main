package com.jiujie.equip.vo.sys;


import com.jiujie.equip.vo.BaseVO;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Date;

/** 自动生成的VO,请不要修改 */
public class MenuVO extends BaseVO implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "")
    private String id;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "优先级")
    private Integer priority;

    @Schema(description = "链接")
    private String url;

    @Schema(description = "父Id")
    private String parentId;

    @Schema(description = "权限前缀码")
    private String permissionPrefixCode;

    @Schema(description = "创建人")
    private String createUserId;

    @Schema(description = "创建时间")
    private Date createTs;

    @Schema(description = "更新人")
    private String updateUserId;

    @Schema(description = "更新时间")
    private Date updateTs;

    @Schema(description = "菜单类型：1-网站，2-PDA")
    private String menuType;

    @Schema(description = "菜单系统来源")
    private String systemSource;



    /**
     * 
     */
    public String getId() {
        return id;
    }

    /**
     * 
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 描述
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * 名称
     */
    public String getName() {
        return name;
    }

    /**
     * 名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 优先级
     */
    public Integer getPriority() {
        return priority;
    }

    /**
     * 优先级
     */
    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    /**
     * 链接
     */
    public String getUrl() {
        return url;
    }

    /**
     * 链接
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * 父Id
     */
    public String getParentId() {
        return parentId;
    }

    /**
     * 父Id
     */
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    /**
     * 权限前缀码
     */
    public String getPermissionPrefixCode() {
        return permissionPrefixCode;
    }

    /**
     * 权限前缀码
     */
    public void setPermissionPrefixCode(String permissionPrefixCode) {
        this.permissionPrefixCode = permissionPrefixCode;
    }

    /**
     * 创建人
     */
    public String getCreateUserId() {
        return createUserId;
    }

    /**
     * 创建人
     */
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    /**
     * 创建时间
     */
    public Date getCreateTs() {
        return createTs;
    }

    /**
     * 创建时间
     */
    public void setCreateTs(Date createTs) {
        this.createTs = createTs;
    }

    /**
     * 更新人
     */
    public String getUpdateUserId() {
        return updateUserId;
    }

    /**
     * 更新人
     */
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }

    /**
     * 更新时间
     */
    public Date getUpdateTs() {
        return updateTs;
    }

    /**
     * 更新时间
     */
    public void setUpdateTs(Date updateTs) {
        this.updateTs = updateTs;
    }

    /**
     * 菜单类型：1-网站，2-PDA
     */
    public String getMenuType() {
        return menuType;
    }

    /**
     * 菜单类型：1-网站，2-PDA
     */
    public void setMenuType(String menuType) {
        this.menuType = menuType;
    }

    /**
     * 菜单系统来源
     */
    public String getSystemSource() {
        return systemSource;
    }

    /**
     * 菜单系统来源
     */
    public void setSystemSource(String systemSource) {
        this.systemSource = systemSource;
    }

}