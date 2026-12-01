package com.zkxproject.springtemplate.exception;

import org.springframework.http.HttpStatus;

/*
* 继承RuntimeException
* 统一封装Exception
* 传入的是HttpStatus+Message
* 需要搭配全局异常处理器GlobalExceptionHandle统一处理
*
* */


public class BusinessException extends RuntimeException {

    private final HttpStatus httpStatus;
    public BusinessException(HttpStatus httpStatus,String message) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return this.httpStatus;
    }

    public HttpStatus getStatus() {
        return this.httpStatus;
    }
}
