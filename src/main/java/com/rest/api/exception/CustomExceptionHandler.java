package com.rest.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for handling custom exceptions and generating error responses.
 */
public class CustomExceptionHandler {
    /**
     * Handles a custom exception and constructs an error response with timestamp, status code, and error message.
     *
     * @param exception The exception message or description.
     * @param status    The HTTP status code to be returned in the response.
     * @return ResponseEntity containing a JSON body with timestamp, status, and errors.
     */
    public static ResponseEntity<Object> handleException(String exception, HttpStatus status) {
        // Create a LinkedHashMap to store the response body
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", System.currentTimeMillis()); // Current timestamp
        body.put("status", status.value()); // HTTP status code

        // Create a list containing the exception message
        List<String> errors = Collections.singletonList(exception);

        // Add errors to the response body
        body.put("errors", errors);

        // Return a ResponseEntity with the constructed body and HTTP status
        return new ResponseEntity<>(body, status);
    }
}
