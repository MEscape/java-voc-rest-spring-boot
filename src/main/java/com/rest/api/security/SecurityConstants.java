package com.rest.api.security;

import com.rest.api.security.userDetails.CustomUserDetails;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.crypto.SecretKey;

/**
 * Constants and utility methods related to security and authentication.
 */
public class SecurityConstants {

    /** JWT token expiration time (in milliseconds). */
    public static final long JWT_EXPIRATION = 70_000_000;

    /** JWT secret key for signing and verifying tokens. */
    public static final SecretKey JWT_SECRET = Keys.hmacShaKeyFor("7p*970c-(^dlv$g6a+afdsDtt5#7#jw74§#ovfx#s(+dsafsfDSF".getBytes());

    /**
     * Check if the current authenticated user has the 'admin' role.
     *
     * @return true if the user is an admin, false otherwise.
     */
    public static boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities().stream().anyMatch(role -> role.getAuthority().equals("admin"));
    }

    /**
     * Check if the current authenticated user matches the specified user UID.
     *
     * @param userUid The user UID to compare against.
     * @return true if the current user matches the specified UID, false otherwise.
     */
    public static boolean isCurrentUser(int userUid) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication != null && authentication.getPrincipal() instanceof CustomUserDetails userDetails) {
            return userDetails.getUid() == userUid;
        }
        return false;
    }

    /**
     * Retrieve the UID of the current authenticated user.
     *
     * @return The UID of the current user, or -1 if not authenticated or UID is not available.
     */
    public static int getUID() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication != null && authentication.getPrincipal() instanceof CustomUserDetails userDetails) {
            return userDetails.getUid();
        }
        return -1;
    }

    /**
     * Check if the current authenticated user has the 'teacher' role.
     *
     * @return true if the user is a teacher, false otherwise.
     */
    public static boolean isTeacher() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities().stream().anyMatch(role -> role.getAuthority().equals("teacher"));
    }

    /**
     * Check if the current authenticated user has the 'normal' role.
     *
     * @return true if the user has the 'normal' role, false otherwise.
     */
    public static boolean isNormal() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities().stream().anyMatch(role -> role.getAuthority().equals("normal"));
    }

    /**
     * Check if the current authenticated user has the 'pupil' role.
     *
     * @return true if the user has the 'pupil' role, false otherwise.
     */
    public static boolean isPupil() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities().stream().anyMatch(role -> role.getAuthority().equals("pupil"));
    }
}
