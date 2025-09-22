package com.rest.api.testDataUtil;

import com.rest.api.mvc.model.dto.user.MetaDto;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.dto.auth.LoginDto;
import com.rest.api.mvc.model.entity.user.MetaEntity;
import com.rest.api.mvc.model.entity.user.UserEntity;

public class TestUsers {
    public static String validToken;
    public static int validUID;

    public static UserDto successPostCreate() {
        MetaDto meta = new MetaDto();
        meta.setLID(1);
        meta.setVisible("none");

        UserDto user = new UserDto();
        user.setUsername("testUser");
        user.setEmail("testUser@example.com");
        user.setPassword("testPassword");
        user.setImg("imgUrl");
        user.setMeta(meta);

        return user;
    }

    public static UserEntity failurePostCreateExistingUsername() {
        MetaEntity meta = new MetaEntity();
        meta.setLID(1);
        meta.setVisible("all");

        UserEntity user = new UserEntity();
        user.setUsername("marv.esb");
        user.setEmail("testUserB@example.com");
        user.setPassword("testPassword");
        user.setImg("imgUrl");
        user.setMeta(meta);

        meta.setUser(user);

        return user;
    }

    public static UserEntity failurePostCreateExistingEmail() {
        MetaEntity meta = new MetaEntity();
        meta.setLID(1);
        meta.setVisible("all");

        UserEntity user = new UserEntity();
        user.setUsername("testUserB");
        user.setEmail("eschenbach.esc@gmail.com");
        user.setPassword("testPassword");
        user.setImg("imgUrl");
        user.setMeta(meta);

        meta.setUser(user);

        return user;
    }

    public static UserEntity failurePostCreateRoleChange() {
        MetaEntity meta = new MetaEntity();
        meta.setLID(1);
        meta.setVisible("all");
        meta.setRole("admin");

        UserEntity user = new UserEntity();
        user.setUsername("testUserB123");
        user.setEmail("eschenbach.e123sc@gmail.com");
        user.setPassword("testPassword");
        user.setImg("imgUrl");
        user.setMeta(meta);

        meta.setUser(user);

        return user;
    }

    public static UserEntity failurePostCreateWrongVisibility() {
        MetaEntity meta = new MetaEntity();
        meta.setLID(1);
        meta.setVisible("alle");

        UserEntity user = new UserEntity();
        user.setUsername("testUserC");
        user.setEmail("eschenbach.c@gmail.com");
        user.setPassword("testPassword");
        user.setImg("imgUrl");
        user.setMeta(meta);

        meta.setUser(user);

        return user;
    }

    public static LoginDto successPostLogin() {
        LoginDto loginDto = new LoginDto();
        loginDto.setUsername("testUser");
        loginDto.setPassword("testPassword");

        return loginDto;
    }

    public static LoginDto failurePostLogin() {
        LoginDto loginDto = new LoginDto();
        loginDto.setUsername("testUserFailure");
        loginDto.setPassword("testPassword");

        return loginDto;
    }

    public static UserDto successPut() {
        MetaDto meta = new MetaDto();
        meta.setLID(1);
        meta.setVisible("all");

        UserDto user = new UserDto();
        user.setUsername("testUserUpdate");
        user.setEmail("testUserUpdate@example.com");
        user.setPassword("testPasswordUpdate");
        user.setImg("imgUrlUpdate");
        user.setMeta(meta);

        return user;
    }
}
