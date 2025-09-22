package com.rest.api.mvc.service.auth;

import com.rest.api.exception.custom.AuthorizeException;
import com.rest.api.mvc.model.dto.auth.LoginDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.repository.UserRepository;
import com.rest.api.security.jwt.JwtGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service class implementing AuthService to handle authentication-related operations.
 */
@Service
public class AuthServiceImpl implements AuthService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceImpl.class);
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtGenerator jwtGenerator;
    private final AuthenticationManager authenticationManager;

    /**
     * Constructor to initialize AuthServiceImpl with necessary dependencies.
     *
     * @param repository            The UserRepository for database operations.
     * @param passwordEncoder       The PasswordEncoder for encoding user passwords.
     * @param jwtGenerator          The JwtGenerator for generating JWT tokens.
     * @param authenticationManager The AuthenticationManager for authenticating users.
     */
    @Autowired
    public AuthServiceImpl(final UserRepository repository, final PasswordEncoder passwordEncoder,
                           JwtGenerator jwtGenerator, AuthenticationManager authenticationManager) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtGenerator = jwtGenerator;
        this.authenticationManager = authenticationManager;
    }

    /**
     * Method to register a new user.
     *
     * @param userEntity The UserEntity containing user details to be registered.
     * @param email      The email address associated with the user.
     * @return The registered UserEntity.
     * @throws AuthorizeException If a user with the same username or email already exists.
     */
    @Override
    @Transactional
    public UserEntity postUser(final UserEntity userEntity, final String email) {
        LOGGER.debug("Creating {}", userEntity);

        // Check if username or email already exists
        UserEntity existingUsername = repository.findByUsername(userEntity.getUsername());
        UserEntity existingEmail = repository.findByEmail(email);

        if (existingUsername != null) {
            throw new AuthorizeException("User with username " + userEntity.getUsername() + " already exists", HttpStatus.BAD_REQUEST);
        }

        if (existingEmail != null) {
            throw new AuthorizeException("User with email " + email + " already exists", HttpStatus.BAD_REQUEST);
        }

        // Encode password and save user entity
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword(true)));
        userEntity.getMeta().setUser(userEntity);

        return repository.save(userEntity);
    }

    /**
     * Method to authenticate user and generate JWT token.
     *
     * @param loginDto The LoginDto containing username and password for login.
     * @return JWT token string.
     */
    @Override
    @Transactional(readOnly = true)
    public String getToken(final LoginDto loginDto) {
        LOGGER.debug("Getting token for user {}", loginDto);

        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
        );

        // Set authentication in SecurityContextHolder
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Generate and return JWT token
        return jwtGenerator.generateToken(authentication);
    }
}
