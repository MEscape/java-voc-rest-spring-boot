package com.rest.api.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;

/**
 * Custom access denied handler for handling access denied situations.
 */
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
    /**
     * Handles access denied situation by setting the HTTP response status to 403 Forbidden.
     *
     * @param request               The HTTP servlet request that resulted in access denied exception.
     * @param response              The HTTP servlet response to which the access denied response should be written.
     * @param accessDeniedException The exception that caused the access denied situation.
     * @throws IOException      If an input or output exception occurs.
     * @throws ServletException If a servlet exception occurs.
     */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN); // Set HTTP status code to 403 Forbidden
    }
}
