package com.example.my_project.handler;

import com.example.my_project.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class RestHandleException {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Object> handleBusinessException(BusinessException e) {
        ApiError data = new ApiError();
        data.setCode(e.getCode());
        data.setMessage(e.getMessage());
        return new ResponseEntity<>(data, HttpStatus.OK);
    }
}
