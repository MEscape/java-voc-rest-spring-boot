package com.rest.api.mvc.controller;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.exception.CustomExceptionHandler;
import com.rest.api.exception.custom.UserException;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.service.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller class handling CRUD operations for users.
 */
@RestController
@RequestMapping("/v1/users")
public class UserControllerV1 {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserControllerV1.class);
    private final UserService service;
    private final Mapper<UserEntity, UserDto> userMapper;

    /**
     * Constructor to initialize the controller with UserService and Mapper dependencies.
     *
     * @param service   The UserService to handle user operations.
     * @param userMapper The Mapper for converting UserEntity to UserDto and vice versa.
     */
    @Autowired
    public UserControllerV1(final UserService service, Mapper<UserEntity, UserDto> userMapper) {
        this.service = service;
        this.userMapper = userMapper;
    }

    /**
     * Endpoint to get all users with pagination.
     *
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return ResponseEntity with a list of UserDto and HTTP status 200 OK.
     */
    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<UserDto>> getUsers(@RequestParam int pageNumber, @RequestParam int pageSize) {
        LOGGER.debug("Received request to list all users");

        List<UserEntity> userEntity = service.getUsers(pageNumber, pageSize);

        return new ResponseEntity<>(userMapper.mapListTo(userEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to get all users that contain a specific keyword in their username.
     *
     * @param keyword The keyword to search for in usernames.
     * @return ResponseEntity with a list of UserDto and HTTP status 200 OK.
     */
    @RequestMapping(value = "/username/{keyword}", method = RequestMethod.GET)
    public ResponseEntity<List<UserDto>> getUsersByKeyword(@PathVariable String keyword) {
        LOGGER.debug("Received request to list all users with keyword {}", keyword);

        List<UserEntity> userEntity = service.getUsersByKeyword(keyword);

        return new ResponseEntity<>(userMapper.mapListTo(userEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to get a specific user by their unique identifier (UID).
     *
     * @param UID The unique identifier of the user.
     * @return ResponseEntity with UserDto of the requested user and HTTP status 200 OK.
     */
    @RequestMapping(value = "/{UID}", method = RequestMethod.GET)
    public ResponseEntity<UserDto> getUser(@PathVariable int UID) {
        LOGGER.debug("Received request to get user by id {}", UID);

        UserEntity userEntity = service.getUser(UID);

        return new ResponseEntity<>(userMapper.mapTo(userEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to update an existing user by their unique identifier (UID).
     *
     * @param UID     The unique identifier of the user to be updated.
     * @param userDto The UserDto object containing updated user details.
     * @param request The HttpServletRequest to retrieve the current user entity.
     * @return ResponseEntity with UserDto of the updated user and HTTP status 200 OK.
     */
    @PreAuthorize("hasAuthority('admin') or #UID == authentication.principal.uid")
    @RequestMapping(value = "/{UID}", method = RequestMethod.PUT)
    public ResponseEntity<UserDto> updateAllUser(@PathVariable int UID, @Valid @RequestBody UserDto userDto, HttpServletRequest request) {
        LOGGER.debug("Received request to update the user {} with id {}", userDto, UID);

        UserEntity userEntity = (UserEntity) request.getAttribute("currentUser");
        UserEntity updatedUser = service.updateUser(userEntity, userDto, UID);

        return new ResponseEntity<>(userMapper.mapTo(updatedUser), HttpStatus.OK);
    }

    /**
     * Endpoint to delete an existing user by their unique identifier (UID).
     *
     * @param UID The unique identifier of the user to be deleted.
     * @return ResponseEntity with HTTP status 204 No Content indicating successful deletion.
     */
    @PreAuthorize("hasAuthority('admin') or #UID == authentication.principal.uid")
    @RequestMapping(value = "/{UID}", method = RequestMethod.DELETE)
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable int UID) {
        LOGGER.debug("Received request to delete the user with id {}", UID);

        service.deleteUser(UID);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Exception handler method to handle UserException and return a customized error response.
     *
     * @param e The UserException that occurred.
     * @return ResponseEntity with customized error response and HTTP status 409 Conflict.
     */
    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<Object> handleUserException(UserException e) {
        return CustomExceptionHandler.handleException(
                e.getMessage(), e.getHttpStatus()
        );
    }
}
