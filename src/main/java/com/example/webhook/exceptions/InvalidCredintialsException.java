package com.example.webhook.exceptions;

public class InvalidCredintialsException extends RuntimeException {
    public InvalidCredintialsException(String message) {
        super(message);
    }
}
