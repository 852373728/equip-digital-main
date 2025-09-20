package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serial;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

/**
 * @date 2024/5/23
 */
@Data
@TableName("t_jj_sys_user")
public class UserEntity extends BaseEntity implements UserDetails {

    @Serial
    private static final long serialVersionUID = -9016520177936125223L;



    private String username;
    private String password;

    private boolean enabled=true;

    /** 真实姓名 */
    
    private String realName;


    /** 是否激活  0-失效 1-激活 */
    
    private String active;

    /** 手机号 */
    
    private String phone;

    /** 邮箱 */
    
    private String email;

    /** 组织机构id */
    
    private String organizationId;

    /** 头像id */
    
    private String photoId;

    /** 参加工作年月 */
    
    private String workTime;

    /** 学历  1：博士、2：硕士、3：本科、4：大专及以下 */
    
    private String education;

    /** 职称 */
    
    private String title;

    /** 出生年月 */
    
    private String birthday;

    /** 工号 */
    
    private String jobNo;

    private String corpId;



    /** 用户类型 1:超级管理员 2：项目负责人 3：精益办成员 4：专家 */
    
    private String userType;

    /** 部门id */
    
    private String departmentId;

    /** 职位 1：一线员工、2：中层干部、3：单位领导 */
    
    private String positionType;

    /** 联系方式，手机、固定电话、邮箱等等 */
    
    private String contact;

    /**  */
    
    private String oldUserType;

    /** 是否党员 0：否、1：是 */
    
    private String isParty;

    /** 职务名称 */
    
    private String positionName;

    /** 删除标志 0：未删除、1：已删除 */
    
    private String delFlag;

    /** 删除时间 */
    
    private Date delTs;

    /** 删除者 */
    
    private String delUserId;

    /** 最后登录时间 */
    
    private Date lastLoginTs;

    /** 最后登录IP */
    
    private String lastLoginIp;

    /** 是否默认密码 0：否、1：是 */
    
    private String isDefaultPwd;

    /** 微信号 */
    
    private String wx;

    /** 工厂id */
    
    private String factoryId;

    /** 系统访问权限 */
    
    private String systemSource;


    @TableField(exist = false)
    private Set<? extends GrantedAuthority> authorities=Collections.emptySet();

    @TableField(exist = false)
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

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof UserEntity) {
            return this.username.equals(((UserEntity) obj).username);
        }
        return false;
    }

    /**
     * Returns the hashcode of the {@code username}.
     */
    @Override
    public int hashCode() {
        return this.username.hashCode();
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setAuthorities(Set<? extends GrantedAuthority> authorities) {
        this.authorities = authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }



    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
