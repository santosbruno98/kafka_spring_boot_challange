package com.wit.rest.exception;

import com.wit.kafka.model.dto.CalculationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;


@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<CalculationResponse> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException e) {
        String message = String.format(
            "Invalid  type(value) '%s('%s'): Expected a numeric value.",
            e.getClass().getSimpleName(), e.getValue()
            );
        return ResponseEntity.badRequest()
            .body(new CalculationResponse(null, null, message));
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<CalculationResponse> handleInvalidInputException(
            InvalidInputException e) {
        String message = String.format(
            "Invalid input(value) '%s('%s'): Expected a numeric value.",
            e.getClass().getSimpleName(), e.getMessage()
            );
        return ResponseEntity.badRequest()
            .body(new CalculationResponse(null, null, message));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CalculationResponse> handleAllExceptions(Exception e) {
        return ResponseEntity.internalServerError()
            .body(new CalculationResponse(null, null, e.getMessage()));
    }

}
