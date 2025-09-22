package com.rest.api.security.userDetails;

import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.repository.UnitRepository;
import com.rest.api.mvc.repository.UserRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

/**
 * Custom implementation of UserDetailsService to load user details from the database.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final UnitRepository unitRepository;

    @Getter
    private UserEntity userEntity;

    /**
     * Constructor to initialize CustomUserDetailsService with UserRepository and UnitRepository.
     *
     * @param userRepository The repository for accessing user data.
     * @param unitRepository The repository for accessing unit data.
     */
    @Autowired
    public CustomUserDetailsService(UserRepository userRepository, UnitRepository unitRepository) {
        this.userRepository = userRepository;
        this.unitRepository = unitRepository;
    }

    /**
     * Load user details by username from the database.
     *
     * @param username The username to load user details for.
     * @return UserDetails object containing user details.
     * @throws UsernameNotFoundException If the username is not found in the database.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        this.userEntity = userRepository.findByUsername(username);

        if (userEntity == null)
            throw new UsernameNotFoundException("Username not found");

        return new CustomUserDetails(
                userEntity.getUID(),
                userEntity.getUsername(),
                userEntity.getPassword(true),
                this.mapRoleToAuthority(userEntity.getMeta().getRole()),
                unitRepository
        );
    }

    /**
     * Map user role to Spring Security GrantedAuthority.
     *
     * @param role The role of the user.
     * @return Collection of GrantedAuthority representing the user's role.
     */
    private Collection<GrantedAuthority> mapRoleToAuthority(String role) {
        return Collections.singletonList(new SimpleGrantedAuthority(role));
    }
}
