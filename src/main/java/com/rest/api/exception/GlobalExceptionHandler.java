package com.rest.api.exception;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Global exception handler to handle MethodArgumentNotValidException and return custom error response.
 */
@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    /**
     * Handle MethodArgumentNotValidException and construct an error response with timestamp, status code, and validation errors.
     *
     * @param ex      The MethodArgumentNotValidException instance thrown during method argument validation.
     * @param headers The HTTP headers for the response.
     * @param status  The HTTP status code to be returned in the response.
     * @param request The current web request.
     * @return ResponseEntity containing a JSON body with timestamp, status, and validation errors.
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        // Create a LinkedHashMap to store the response body
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", System.currentTimeMillis()); // Current timestamp
        body.put("status", status.value()); // HTTP status code

        // Extract validation errors from MethodArgumentNotValidException
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage) // Get the default error message
                .toList();

        body.put("errors", errors); // Add validation errors to the response body

        // Return a ResponseEntity with the constructed body and HTTP status
        return new ResponseEntity<>(body, status);
    }
}
