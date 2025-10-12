package com.omega.mini_casino.exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.omega.mini_casino.base.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleAllExceptions(Exception ex) {
        HttpStatus status = mapExceptionToStatus(ex);

        ApiResponse<Void> response = ApiResponse.<Void>builder().success(false)
                .message(ex.getMessage() != null ? ex.getMessage() : "Unexpected error").data(null)
                .httpStatus(status.value()).build();

        return ResponseEntity.status(status).body(response);
    }

    /**
     * Map common Spring Security and JWT exceptions to HTTP status codes.
     */
    private HttpStatus mapExceptionToStatus(Exception ex) {
        // Authentication exceptions
        if (ex instanceof BadCredentialsException)
            return HttpStatus.UNAUTHORIZED;
        if (ex instanceof AccountExpiredException)
            return HttpStatus.UNAUTHORIZED;
        if (ex instanceof LockedException)
            return HttpStatus.UNAUTHORIZED;
        if (ex instanceof DisabledException)
            return HttpStatus.UNAUTHORIZED;
        if (ex instanceof CredentialsExpiredException)
            return HttpStatus.UNAUTHORIZED;

        // Authorization exception
        if (ex instanceof AccessDeniedException)
            return HttpStatus.FORBIDDEN;

        // JWT exceptions
        if (ex instanceof SignatureException)
            return HttpStatus.UNAUTHORIZED;
        if (ex instanceof ExpiredJwtException)
            return HttpStatus.UNAUTHORIZED;

        // Default mapping
        if (ex instanceof IllegalArgumentException)
            return HttpStatus.BAD_REQUEST;
        if (ex instanceof IllegalStateException)
            return HttpStatus.CONFLICT;

        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
