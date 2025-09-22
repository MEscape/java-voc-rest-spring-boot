package com.rest.api.exception.custom;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class AuthorizeException extends RuntimeException {
    private final HttpStatus httpStatus;

    public AuthorizeException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}
