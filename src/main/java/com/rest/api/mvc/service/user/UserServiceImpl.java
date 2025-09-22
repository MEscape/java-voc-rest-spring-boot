package com.rest.api.mvc.service.user;

import com.rest.api.exception.custom.UserException;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.repository.UserRepository;
import com.rest.api.security.SecurityConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;

/**
 * Implementation of the UserService interface that provides methods to perform CRUD operations on UserEntity objects.
 */
@Service
public class UserServiceImpl implements UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(final UserRepository repository, final PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Retrieves a paginated list of all users.
     *
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return List of UserEntity objects.
     */
    @Override
    @Transactional(readOnly = true)
    public List<UserEntity> getUsers(final int pageNumber, final int pageSize) {
        LOGGER.debug("Retrieving the list of all users from page {} of {}", pageNumber, pageSize);
        Pageable pages = PageRequest.of(pageNumber, pageSize);

        if (SecurityConstants.isAdmin()) {
            return repository.findAll(pages).getContent();
        } else {
            return repository.findByMetaVisible("all", pages);
        }
    }

    /**
     * Retrieves a paginated list of users by a keyword in usernames.
     *
     * @param keyword The keyword to search for in usernames.
     * @return List of UserEntity objects.
     */
    @Override
    @Transactional(readOnly = true)
    public List<UserEntity> getUsersByKeyword(final String keyword) {
        LOGGER.debug("Retrieving the list of all users by keyword {}", keyword);
        Pageable pages = PageRequest.of(0, 20);

        if (SecurityConstants.isAdmin()) {
            return repository.findByUsernameContaining(keyword, pages);
        } else {
            return repository.findByMetaVisibleAndUsernameContaining("all", keyword, pages);
        }
    }

    /**
     * Retrieves a specific user by UID.
     *
     * @param UID The unique identifier of the user to retrieve.
     * @return The UserEntity object.
     * @throws UserException if the user is not found or not visible to the current user.
     */
    @Override
    @Transactional(readOnly = true)
    public UserEntity getUser(final int UID) {
        LOGGER.debug("Retrieving the user with UID {}", UID);
        UserEntity userEntity = repository.findById(UID).orElse(null);
        if (userEntity == null)
            throw new UserException("User with UID " + UID + " not found", HttpStatus.BAD_REQUEST);

        if (!Objects.equals(userEntity.getMeta().getVisible(), "all") && !(SecurityConstants.isCurrentUser(UID) || SecurityConstants.isAdmin()))
            throw new UserException("User with UID " + UID + " is not visible", HttpStatus.FORBIDDEN);

        return userEntity;
    }

    /**
     * Updates an existing user.
     *
     * @param userEntity The UserEntity object representing the updated user information.
     * @param userDto    The UserDto object containing the updated user data.
     * @param UID        The unique identifier of the user to update.
     * @return The updated UserEntity object.
     * @throws UserException if the user to update is not found or if username or email already exists.
     */
    @Override
    @Transactional
    public UserEntity updateUser(final UserEntity userEntity, final UserDto userDto, final int UID) {
        LOGGER.debug("Updating user: {}", userEntity);
        userEntity.setUID(UID);

        UserEntity existingUsername = repository.findByUsername(userDto.getUsername());
        UserEntity existingEmail = repository.findByEmail(userDto.getEmail());
        UserEntity existingUID = repository.findById(UID).orElse(null);

        if (existingUID == null)
            throw new UserException("User with UID " + UID + " not found", HttpStatus.BAD_REQUEST);

        if (existingUsername != null && !Objects.equals(existingUID.getUsername(), existingUsername.getUsername()))
            throw new UserException("User with username " + userDto.getUsername() + " already exists", HttpStatus.BAD_REQUEST);

        if(existingEmail != null && !Objects.equals(existingUID.getEmail(), existingEmail.getEmail()))
            throw new UserException("User with email " + userDto.getEmail() + " already exists", HttpStatus.BAD_REQUEST);

        setNewValuesUser(userEntity, userDto);

        return repository.save(userEntity);
    }

    /**
     * Sets new values for the UserEntity object based on the UserDto object.
     *
     * @param userEntity The UserEntity object to update.
     * @param userDto    The UserDto object containing new values.
     */
    private void setNewValuesUser(final UserEntity userEntity, final UserDto userDto) {
        userEntity.setUsername(userDto.getUsername());
        userEntity.setEmail(userDto.getEmail());
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));

        if(userDto.getImg() != null)
            userEntity.setImg(userDto.getImg());

        userEntity.getMeta().setLID(userDto.getMeta().getLID());

        if(userDto.getMeta().getVisible() != null)
            userEntity.getMeta().setVisible(userDto.getMeta().getVisible());

        if(userDto.getMeta().getRole() != null)
            userEntity.getMeta().setRole(userDto.getMeta().getRole());

        userEntity.getMeta().setUser(userEntity);
    }

    /**
     * Deletes a user by UID.
     *
     * @param UID The unique identifier of the user to delete.
     * @throws UserException if the user to delete is not found.
     */
    @Override
    @Transactional
    public void deleteUser(final int UID) {
        LOGGER.debug("Deleting the user with UID {}", UID);
        UserEntity userEntity = repository.findById(UID).orElse(null);
        if (userEntity == null)
            throw new UserException("User with UID " + UID + " not found", HttpStatus.BAD_REQUEST);

        repository.delete(userEntity);
    }
}
