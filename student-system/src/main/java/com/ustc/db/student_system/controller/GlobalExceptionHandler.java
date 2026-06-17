package com.ustc.db.student_system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        // 一层层剥开 Spring Boot 复杂的报错外衣，找到底层 MySQL 的真实报错
        Throwable rootCause = e;
        while (rootCause.getCause() != null) {
            rootCause = rootCause.getCause();
        }
        // 打包成 400 状态码返回给前端
        return ResponseEntity.status(400).body(rootCause.getMessage());
    }
}