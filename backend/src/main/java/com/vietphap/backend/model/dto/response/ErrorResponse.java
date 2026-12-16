package com.vietphap.backend.model.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.vietphap.backend.exception.ErrorCode;
import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        int status,
        String code,
        String message,
        Map<String, String> errors,
        Instant timestamp
) {

    public static ErrorResponse of(ErrorCode errorCode) {
        return of(errorCode, errorCode.getDefaultMessage());
    }

    public static ErrorResponse of(ErrorCode errorCode, String message) {
        return new ErrorResponse(errorCode.getStatus().value(), errorCode.name(), message, null, Instant.now());
    }

    public static ErrorResponse validation(Map<String, String> errors) {
        return new ErrorResponse(
                ErrorCode.VALIDATION_ERROR.getStatus().value(),
                ErrorCode.VALIDATION_ERROR.name(),
                ErrorCode.VALIDATION_ERROR.getDefaultMessage(),
                errors,
                Instant.now()
        );
    }
}
