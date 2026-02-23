package com.wit.calculator.exception;

public class InvalidOperationException extends RuntimeException {
    public InvalidOperationException(String message, String operation) {
        super(message + ": " + operation);
    }
}
