package com.jiujie.equip.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @date 2024/7/5
 */
@EqualsAndHashCode(callSuper = true)
@TableName("t_jj_sys_persistent_logins")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersistentLoginsEntity extends BaseEntity{



    private String series;
    private String username;
    private String token;
    private Date lastUsed;


}
