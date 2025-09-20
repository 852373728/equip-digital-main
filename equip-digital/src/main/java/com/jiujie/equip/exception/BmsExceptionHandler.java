package com.jiujie.equip.exception;

import com.jiujie.equip.util.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;


@RestControllerAdvice
public class BmsExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    public final static String ERROR_MESSAGE = "服务器出现异常，请联系管理员！";


    @ExceptionHandler({MyBusinessException.class})
    public ResponseResult businessHandler(HttpServletResponse response, MyBusinessException e) throws IOException {
        logger.error("biz error-->e={}", e.getMessage(), e);
        return new ResponseResult(false, "0", e.getMessage());
    }


    @ExceptionHandler({MissingServletRequestParameterException.class})
    public ResponseResult MissingServletRequestParameterException(HttpServletResponse response, MissingServletRequestParameterException e) throws IOException {
        logger.error("biz error-->e={}", e.getMessage(), e);
        return new ResponseResult(false, "0", e.getMessage());
    }





    @ExceptionHandler(value = Exception.class)
    public ResponseResult exception(HttpServletRequest request, Exception e) throws IOException {
        logger.error("error-->e={}", e.getMessage(), e);
        return new ResponseResult(false, "0", ERROR_MESSAGE);
    }

}
