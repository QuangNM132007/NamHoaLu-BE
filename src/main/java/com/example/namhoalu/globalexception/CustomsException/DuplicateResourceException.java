package com.example.namhoalu.globalexception.CustomsException;

// Dùng để check xem khóa chính hoặc mã gì đó có bị trùng hay không.

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
