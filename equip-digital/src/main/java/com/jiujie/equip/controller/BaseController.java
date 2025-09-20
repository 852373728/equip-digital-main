package com.jiujie.equip.controller;

import com.jiujie.equip.entity.UserEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;


/**
 * 基类控制器
 *
 * @author zmxie
 */
@Component
public class BaseController {


    /**
     * 获取当前用户对象
     *
     * @return 用户
     */
    protected UserEntity getCurrentUser() {
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        UserEntity principal = (UserEntity) authentication.getPrincipal();
        return principal;
    }

    protected String getCurrentUserId() {
        return getCurrentUser().getId();
    }



}
