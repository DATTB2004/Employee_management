package com.example.my_project.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusinessException extends RuntimeException {
    // Use RuntimeException's message field via super(message) to avoid shadowing
    private Integer code;

    public BusinessException(String message, Integer code) {
        super(message);
        this.code = code;
    }
}
