package com.learnify.payment.global.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ResponseFormat<T> (
        int code,
        String message,
        T data,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime timestamp
) {

    public static <T> ResponseFormat<T> of(String message, T data) {
        return new ResponseFormat<>(200, message, data, LocalDateTime.now());
    }

    public static <T> ResponseFormat<T> of(String message) {
        return new ResponseFormat<>(200, message, null, LocalDateTime.now());
    }

    public static <T> ResponseFormat<T> fail(Integer code, String message) {
        return new ResponseFormat<>(code, message, null, LocalDateTime.now());
    }

    public static <T> ResponseFormat<T> fail(Integer code, String message, T data) {
        return new ResponseFormat<>(code, message, data, LocalDateTime.now());
    }
}
