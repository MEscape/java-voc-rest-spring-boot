package com.rest.api.mvc.controller;

import com.rest.api.exception.custom.AuthorizeException;
import com.rest.api.exception.CustomExceptionHandler;
import com.rest.api.config.mapper.Mapper;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.dto.auth.AuthResponse;
import com.rest.api.mvc.model.dto.auth.LoginDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.service.auth.AuthService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller class handling authentication related endpoints.
 */
@RestController
@RequestMapping("/v1/auth")
public class AuthControllerV1 {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthControllerV1.class);

    private final AuthService service;
    private final Mapper<UserEntity, UserDto> userMapper;

    /**
     * Constructor to initialize the controller with AuthService and Mapper dependencies.
     *
     * @param service   The AuthService to handle authentication operations.
     * @param userMapper The Mapper for converting UserEntity to UserDto and vice versa.
     */
    @Autowired
    public AuthControllerV1(final AuthService service, Mapper<UserEntity, UserDto> userMapper) {
        this.service = service;
        this.userMapper = userMapper;
    }

    /**
     * Endpoint to register a new user.
     *
     * @param userDto The UserDto object containing user registration details.
     * @return ResponseEntity with UserDto of the created user and HTTP status 201 Created.
     */
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public ResponseEntity<UserDto> register(@Valid @RequestBody UserDto userDto) {
        LOGGER.debug("Received request to create the user {}", userDto);

        UserEntity userEntity = userMapper.mapFrom(userDto);
        UserEntity createdUserEntity = service.postUser(userEntity, userDto.getEmail());

        return new ResponseEntity<>(userMapper.mapTo(createdUserEntity), HttpStatus.CREATED);
    }

    /**
     * Endpoint to authenticate and login a user.
     *
     * @param loginDto The LoginDto object containing user login credentials.
     * @return ResponseEntity with AuthResponse containing JWT token and HTTP status 200 OK.
     */
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginDto loginDto) {
        LOGGER.debug("Received request to login the user {}", loginDto);
        final String token = service.getToken(loginDto);

        return new ResponseEntity<>(new AuthResponse(token), HttpStatus.OK);
    }

    /**
     * Exception handler method to handle AuthorizeException and return a customized error response.
     *
     * @param e The AuthorizeException that occurred.
     * @return ResponseEntity with customized error response and HTTP status 409 Conflict.
     */
    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<Object> handleUserException(AuthorizeException e) {
        return CustomExceptionHandler.handleException(
                e.getMessage(), e.getHttpStatus()
        );
    }
}
