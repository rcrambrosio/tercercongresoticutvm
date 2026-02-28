package com.richierichdev.tercercongresoticutvm.exception;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(BusinessException.class)
  public ResponseEntity<ApiError> handleBusiness(BusinessException ex) {
    var body = new ApiError(
        OffsetDateTime.now(),
        HttpStatus.UNPROCESSABLE_ENTITY.value(),
        "BUSINESS_RULE_VIOLATION",
        ex.getMessage(),
        List.of()
    );
    return ResponseEntity.unprocessableEntity().body(body);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
    List<String> details = ex.getBindingResult().getFieldErrors()
        .stream()
        .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
        .toList();

    var body = new ApiError(
        OffsetDateTime.now(),
        HttpStatus.BAD_REQUEST.value(),
        "VALIDATION_ERROR",
        "Solicitud inválida",
        details
    );
    return ResponseEntity.badRequest().body(body);
  }
}