package com.jiujie.equip.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * @date 2024/6/20
 */
@Slf4j
public class JsonRequestAwareAuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        clearAuthenticationAttributes(request);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        log.info("登录成功：{}",authentication);

        UsernamePasswordAuthenticationToken token = (UsernamePasswordAuthenticationToken) authentication;
        UserEntity principal = (UserEntity) token.getPrincipal();
        principal.setPassword("");

        ObjectMapper objectMapper = new ObjectMapper();
        PrintWriter out = response.getWriter();

        response.setStatus(HttpStatus.OK.value());
        out.write(objectMapper.writeValueAsString(new ResponseResult(true,"","登录成功",authentication)));
        out.flush();
        out.close();

    }
}
