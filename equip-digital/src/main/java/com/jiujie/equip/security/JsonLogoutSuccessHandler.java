package com.jiujie.equip.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * @date 2024/6/20
 */
@Slf4j
public class JsonLogoutSuccessHandler implements LogoutSuccessHandler {
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        log.info("退出成功：{}",authentication);
        ObjectMapper objectMapper = new ObjectMapper();

        PrintWriter out = response.getWriter();

        response.setStatus(HttpStatus.OK.value());
        out.write(objectMapper.writeValueAsString(new ResponseResult("退出成功")));
        out.flush();
        out.close();
    }
}
