package com.rest.api.mvc.service.user;

import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.entity.user.UserEntity;

import java.util.List;

public interface UserService {
    //GET
    List<UserEntity> getUsers(final int pageNumber, final int pageSize);
    List<UserEntity> getUsersByKeyword(final String keyword);
    UserEntity getUser(final int UID);

    //PUT
    UserEntity updateUser(final UserEntity userEntity, final UserDto userDto, final int UID);

    //DELETE
    void deleteUser(final int UID);
}
