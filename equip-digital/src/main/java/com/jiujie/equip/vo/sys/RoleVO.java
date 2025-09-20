package com.jiujie.equip.vo.sys;


import com.jiujie.equip.vo.BaseVO;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Date;

/** 自动生成的VO,请不要修改 */
public class RoleVO extends BaseVO implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "")
    private String id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "创建日期")
    private Date createTs;

    @Schema(description = "创建人id")
    private String createUserId;

    @Schema(description = "更新日期")
    private Date updateTs;

    @Schema(description = "更新人id")
    private String updateUserId;

    @Schema(description = "角色类型 01:超级管理员 02：普通管理员 09：普通用户")
    private String roleType;

    @Schema(description = "企业id")
    private String corpId;

    @Schema(description = "是否需要仓库关联：1-是，0-否")
    private String needWh;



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
     * 创建日期
     */
    public Date getCreateTs() {
        return createTs;
    }

    /**
     * 创建日期
     */
    public void setCreateTs(Date createTs) {
        this.createTs = createTs;
    }

    /**
     * 创建人id
     */
    public String getCreateUserId() {
        return createUserId;
    }

    /**
     * 创建人id
     */
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    /**
     * 更新日期
     */
    public Date getUpdateTs() {
        return updateTs;
    }

    /**
     * 更新日期
     */
    public void setUpdateTs(Date updateTs) {
        this.updateTs = updateTs;
    }

    /**
     * 更新人id
     */
    public String getUpdateUserId() {
        return updateUserId;
    }

    /**
     * 更新人id
     */
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }

    /**
     * 角色类型 01:超级管理员 02：普通管理员 09：普通用户
     */
    public String getRoleType() {
        return roleType;
    }

    /**
     * 角色类型 01:超级管理员 02：普通管理员 09：普通用户
     */
    public void setRoleType(String roleType) {
        this.roleType = roleType;
    }

    /**
     * 企业id
     */
    public String getCorpId() {
        return corpId;
    }

    /**
     * 企业id
     */
    public void setCorpId(String corpId) {
        this.corpId = corpId;
    }

    /**
     * 是否需要仓库关联：1-是，0-否
     */
    public String getNeedWh() {
        return needWh;
    }

    /**
     * 是否需要仓库关联：1-是，0-否
     */
    public void setNeedWh(String needWh) {
        this.needWh = needWh;
    }

}