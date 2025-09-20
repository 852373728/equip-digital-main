package com.jiujie.equip.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.csrf.CsrfToken;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class JsonAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private static final Log logger = LogFactory.getLog(JsonAuthenticationEntryPoint.class);

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        CsrfToken token = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        if (token!=null){
            response.setHeader(token.getHeaderName(),token.getToken());
        }
        logger.info("未登录返回json类型的消息");
        ObjectMapper objectMapper = new ObjectMapper();

        PrintWriter out = response.getWriter();

        response.setStatus(HttpStatus.OK.value());
        out.write(objectMapper.writeValueAsString(new ResponseResult(false,"1001","请先登录")));
        out.flush();
        out.close();
    }
}
