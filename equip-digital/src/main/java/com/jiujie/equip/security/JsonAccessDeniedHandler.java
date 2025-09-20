package com.jiujie.equip.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * @date 2024/6/20
 */
@Slf4j
public class JsonAccessDeniedHandler implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        ObjectMapper objectMapper = new ObjectMapper();

        PrintWriter out = response.getWriter();

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        out.write(objectMapper.writeValueAsString(new ResponseResult(false,"","请求失败，权限不足")));
        out.flush();
        out.close();
    }
}
