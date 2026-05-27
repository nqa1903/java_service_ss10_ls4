package com.rikkeiedu.ss10_ls4.exception;

import com.rikkeiedu.ss10_ls4.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

@Slf4j

public class GlobalExceptionHandler {

    @ExceptionHandler(
            BusinessException.class
    )

    public ResponseEntity<ErrorResponse>

    handleBusinessException(

            BusinessException ex

    ){

        log.warn(
                ex.getMessage()
        );

        ErrorResponse response =
                new ErrorResponse(

                        400,

                        "PROMO_INVALID",

                        ex.getMessage()

                );

        return ResponseEntity
                .badRequest()
                .body(response);

    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )

    public ResponseEntity<ErrorResponse>

    handleValidation(

            MethodArgumentNotValidException ex

    ){

        log.warn(
                "Validation failed"
        );

        ErrorResponse response =
                new ErrorResponse(

                        400,

                        "PROMO_INVALID",

                        "discountPercent phải từ 1 đến 100"

                );

        return ResponseEntity
                .badRequest()
                .body(response);

    }

    @ExceptionHandler(
            Exception.class
    )

    public ResponseEntity<ErrorResponse>

    handleSystemException(

            Exception ex

    ){

        log.error(
                "System error",
                ex
        );

        ErrorResponse response =
                new ErrorResponse(

                        500,

                        null,

                        "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"

                );

        return ResponseEntity
                .internalServerError()
                .body(response);

    }

}