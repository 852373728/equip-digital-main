package com.jiujie.equip.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class JsonAuthenticationFailureHandler implements AuthenticationFailureHandler {
    private static final Log logger = LogFactory.getLog(JsonAuthenticationFailureHandler.class);


    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException {


        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        logger.info(exception.getMessage());
        ObjectMapper objectMapper = new ObjectMapper();

        PrintWriter out = response.getWriter();

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        out.write(objectMapper.writeValueAsString(new ResponseResult(false,"",exception.getMessage())));
        out.flush();
        out.close();
    }
}
