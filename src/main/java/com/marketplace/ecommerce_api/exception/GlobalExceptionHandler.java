package com.marketplace.ecommerce_api.exception;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        Locale locale = LocaleContextHolder.getLocale();

        String translatedMessage = messageSource.getMessage(
                "product.notfound",
                new Object[]{ex.getMessage()},
                ex.getMessage(),
                locale
        );

        return buildResponse(HttpStatus.NOT_FOUND, translatedMessage, "NOT_FOUND", locale);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        Locale locale = LocaleContextHolder.getLocale();
        String translatedMessage = messageSource.getMessage("validation.failed", null, "Validation failed", locale);

        return buildResponse(HttpStatus.BAD_REQUEST, translatedMessage, "PARAMS_NOT_VALID", locale);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
        Locale locale = LocaleContextHolder.getLocale();
        String translatedMessage = messageSource.getMessage("error.internal", null, "Internal server error", locale);

        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, translatedMessage, "INTERNAL_SERVER_ERROR", locale);
    }


    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String message, String errorCode, Locale locale) {
        Map<String, Object> body = new HashMap<>();


        String datePattern = messageSource.getMessage("date.format.full", null, "yyyy-MM-dd HH:mm:ss", locale);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(datePattern);

        body.put("timestamp", LocalDateTime.now().format(formatter));
        body.put("message", message);
        body.put("errorCode", errorCode);

        return ResponseEntity.status(status).body(body);
    }
}