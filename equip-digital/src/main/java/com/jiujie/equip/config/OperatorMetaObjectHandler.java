package com.jiujie.equip.config;


import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.jiujie.equip.entity.UserEntity;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class OperatorMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        this.fillStrategy(metaObject , "createTs", new Date());
        this.fillStrategy(metaObject , "updateTs", new Date());
        try {
            SecurityContext context = SecurityContextHolder.getContext();
            UsernamePasswordAuthenticationToken authentication = (UsernamePasswordAuthenticationToken) context.getAuthentication();
            UserEntity principal = (UserEntity) authentication.getPrincipal();
            if(principal != null) {
                this.fillStrategy(metaObject , "createUserId", principal.getId());
                this.fillStrategy(metaObject , "updateUserId", principal.getId());
            }
        } catch (Exception e) {
            this.fillStrategy(metaObject , "createUserId", "0");
            this.fillStrategy(metaObject , "updateUserId", "0");
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        try {
            SecurityContext context = SecurityContextHolder.getContext();
            UsernamePasswordAuthenticationToken authentication = (UsernamePasswordAuthenticationToken) context.getAuthentication();
            UserEntity principal = (UserEntity) authentication.getPrincipal();
            if(principal != null) {
                this.fillStrategy(metaObject , "updateUserId", principal.getId());
            }
            this.setFieldValByName("updateTs", new Date(), metaObject);
        } catch (Exception e) {
            this.setFieldValByName("updateTs", new Date(), metaObject);
            this.fillStrategy(metaObject , "updateUserId", "0");
        }

    }

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.POSTGRE_SQL)); // 如果配置多个插件, 切记分页最后添加
        // 如果有多数据源可以不配具体类型, 否则都建议配上具体的 DbType
        return interceptor;
    }

}
