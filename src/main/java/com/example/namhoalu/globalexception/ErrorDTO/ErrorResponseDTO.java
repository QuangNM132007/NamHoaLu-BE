package com.example.namhoalu.globalexception.ErrorDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponseDTO {
    private String status;
    private String message;
    private LocalDateTime timeStamp;
}
