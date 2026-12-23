package com.itheima.exception;

import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常捕获器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    public Result handleException(Exception e){
        log.error("程序出错了",e);
        return Result.error("出现错误，请联系管理人员");
    }

}
