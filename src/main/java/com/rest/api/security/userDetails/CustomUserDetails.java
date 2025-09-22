package com.rest.api.security.userDetails;

import com.rest.api.mvc.model.entity.unit.UnitEntity;
import com.rest.api.mvc.repository.UnitRepository;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

/**
 * Custom UserDetails implementation that extends Spring Security's User class.
 */
@Getter
public class CustomUserDetails extends User {

    private UnitRepository repository;
    private final int uid;
    private static UnitEntity unit;

    /**
     * Constructor for CustomUserDetails with additional parameters.
     *
     * @param uid          The unique identifier of the user.
     * @param username     The username used for authentication.
     * @param password     The password used for authentication.
     * @param authorities  The authorities granted to the user.
     * @param repository   The repository used for additional user-related operations.
     */
    public CustomUserDetails(int uid, String username, String password, Collection<? extends GrantedAuthority> authorities, UnitRepository repository) {
        super(username, password, authorities);
        this.uid = uid;
        this.repository = repository;
    }

    /**
     * Constructor for CustomUserDetails with additional parameters.
     *
     * @param uid                   The unique identifier of the user.
     * @param username              The username used for authentication.
     * @param password              The password used for authentication.
     * @param enabled               Whether the user account is enabled.
     * @param accountNonExpired     Whether the user account is non-expired.
     * @param credentialsNonExpired Whether the user credentials are non-expired.
     * @param accountNonLocked      Whether the user account is non-locked.
     * @param authorities           The authorities granted to the user.
     */
    public CustomUserDetails(int uid, String username, String password, boolean enabled, boolean accountNonExpired,
                             boolean credentialsNonExpired, boolean accountNonLocked, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
        this.uid = uid;
    }

    /**
     * Checks if the current user is the owner of a specific unit.
     *
     * @param unid The unique identifier of the unit to check ownership.
     * @return true if the current user is the owner of the unit, false otherwise.
     */
    public boolean isOwner(int unid) {
        UnitEntity unit = repository.findById(unid).orElse(null);
        CustomUserDetails.unit = unit;

        if (unit == null) return true; // If unit does not exist, assume no ownership constraint

        return unit.getUser().getUID() == uid; // Check if current user is owner of the unit
    }

    public static UnitEntity getUnit() {
        return CustomUserDetails.unit;
    }
}
