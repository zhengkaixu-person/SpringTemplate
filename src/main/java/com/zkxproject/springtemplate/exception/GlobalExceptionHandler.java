package com.zkxproject.springtemplate.exception;

import com.zkxproject.springtemplate.common.Result;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
*
* 统一的全局异常处理器，配合我们的Record.fail()
* 把异常处理成前端需要的格式
*
* */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(BusinessException e) {
        int code =e.getHttpStatus().value();

        return ResponseEntity
                .status(e.getHttpStatus())
                .body(new Result<>(code,e.getMessage(),null));
    }
}
