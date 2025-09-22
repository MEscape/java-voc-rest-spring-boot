package com.rest.api.exception.custom;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class VocabularyException extends RuntimeException {
    private final HttpStatus httpStatus;

    public VocabularyException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}
