package com.example.namhoalu.globalexception.CustomsException;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
