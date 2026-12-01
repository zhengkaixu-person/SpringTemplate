package com.zkxproject.springtemplate.common;



/*
* 该文件主要是统一封装返回的参数结构
* 入参：
*       int code 状态码 状态统一获取Exception.getHttpStatus().value()
*       message 通过 success()方法统一返回
*       T data 泛型T 根据success()方法统一返回
*
* */





public record Result<T>(
        int code,
        String message,
        T data
) {
    public static <T> Result<T> success(T data) {
        return new Result<>(200,"操作成功",data);
    }

    public static  Result<Void> fail(int code, String message) {
        return new Result<>(code,message,null);
    }
}
