package com.learnify.payment.global.handler;


import com.learnify.payment.global.exception.CustomException;
import com.learnify.payment.global.exception.ExceptionCode;
import com.learnify.payment.global.response.ResponseFormat;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@Slf4j
public class GlobalRestExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ResponseFormat<?>> handleCustomException(CustomException ex) {
        ExceptionCode exceptionCode = ex.getExceptionCode();
        log.info("ErrorMessage={}", exceptionCode.getMessage());
        ResponseFormat<Object> response = ResponseFormat.fail(exceptionCode.getHttpStatus().value(), exceptionCode.getMessage());
        return ResponseEntity.status(exceptionCode.getHttpStatus()).body(response);
    }
}
