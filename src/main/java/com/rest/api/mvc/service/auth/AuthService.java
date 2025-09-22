package com.rest.api.mvc.service.auth;

import com.rest.api.mvc.model.dto.auth.LoginDto;
import com.rest.api.mvc.model.entity.user.UserEntity;

public interface AuthService {
    //POST
    UserEntity postUser(final UserEntity userEntity, final String email);
    //GET
    String getToken(final LoginDto loginDto);
}
