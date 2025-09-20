package com.jiujie.equip.exception;


/**
 * @date 2023/12/5
 */
public class MyBusinessException extends RuntimeException{

    public MyBusinessException() {
    }


    public MyBusinessException(String message) {
        super(message);
    }

    public MyBusinessException(String message, String code) {
        super(message);
        this.code = code;
    }

    private String code;

    public String getCode() {
        return code;
    }
}
