package com.jiujie.equip.vo.sys;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.jiujie.equip.vo.BaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

import java.io.Serializable;
import java.util.*;

@Data
public class UserVO extends BaseVO implements Serializable {



    @Schema(description = "主键")
    private String id;

    @Schema(description = "企业id")
    private String corpId;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "密码加密 盐")
    private String salt;

    @Schema(description = "是否激活  0-失效 1-激活")
    private String active;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "组织机构id")
    private String organizationId;

    @Schema(description = "头像id")
    private String photoId;

    @Schema(description = "参加工作年月")
    private String workTime;

    @Schema(description = "学历  1：博士、2：硕士、3：本科、4：大专及以下")
    private String education;

    @Schema(description = "职称")
    private String title;

    @Schema(description = "出生年月")
    private String birthday;

    @Schema(description = "工号")
    private String jobNo;

    @Schema(description = "创建时间")
    private Date createTs;

    @Schema(description = "创建者")
    private String createUserId;

    @Schema(description = "更新时间")
    private Date updateTs;

    @Schema(description = "更新者")
    private String updateUserId;

    @Schema(description = "用户类型 1:超级管理员 2：项目负责人 3：精益办成员 4：专家")
    private String userType;

    @Schema(description = "部门id")
    private String departmentId;

    @Schema(description = "职位 1：一线员工、2：中层干部、3：单位领导")
    private String positionType;

    @Schema(description = "联系方式，手机、固定电话、邮箱等等")
    private String contact;

    @Schema(description = "")
    private String oldUserType;

    @Schema(description = "是否党员 0：否、1：是")
    private String isParty;

    @Schema(description = "职务名称")
    private String positionName;

    @Schema(description = "删除标志 0：未删除、1：已删除")
    private String delFlag;

    @Schema(description = "删除时间")
    private Date delTs;

    @Schema(description = "删除者")
    private String delUserId;

    @Schema(description = "最后登录时间")
    private Date lastLoginTs;

    @Schema(description = "最后登录IP")
    private String lastLoginIp;

    @Schema(description = "是否默认密码 0：否、1：是")
    private String isDefaultPwd;

    @Schema(description = "微信号")
    private String wx;

    @Schema(description = "工厂id")
    private String factoryId;

    @Schema(description = "系统访问权限")
    private String systemSource;

    private Set<? extends GrantedAuthority> authorities=Collections.emptySet();

    private List<String> permissions = Collections.emptyList();

    private List<String> roleIds = Collections.emptyList();



    /**
     * 角色名称列表
     */
    @TableField(exist = false)
    private List<String> roleNames = Collections.emptyList();

    /**
     * 角色类型列表
     */
    @TableField(exist = false)
    private List<String> roleTypes = Collections.emptyList();

    private String deptName;


}