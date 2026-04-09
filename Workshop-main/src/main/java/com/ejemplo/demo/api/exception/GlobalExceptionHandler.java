package com.ejemplo.demo.api.exception;

import com.ejemplo.demo.api.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice(basePackages = "com.ejemplo.demo.api.controller")
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> detalles = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            detalles.put(error.getField(), error.getDefaultMessage());
        }

        ErrorResponse body = new ErrorResponse(
                "VALIDATION_ERROR",
                "Uno o mas campos son invalidos",
                Instant.now(),
                detalles
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

   
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> manejarReglaDeNegocio(IllegalArgumentException ex) {
        ErrorResponse body = new ErrorResponse(
                "BUSINESS_RULE_ERROR",
                ex.getMessage(),       
                Instant.now(),
                Map.of()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> manejarGenerica(Exception ex) throws Exception {
        if (ex.getClass().getName().contains("org.springdoc") || 
            ex.getMessage() != null && ex.getMessage().contains("springdoc")) {
            throw ex;
        }

        ErrorResponse body = new ErrorResponse(
                "INTERNAL_ERROR",
                "Ocurrio un error interno",
                Instant.now(),
                Map.of()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
    
}