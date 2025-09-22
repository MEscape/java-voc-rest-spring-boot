package com.rest.api.integration.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.dto.auth.LoginDto;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.testDataUtil.TestUsers;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Order;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AuthControllerIntegrationTests {
    private final MockMvc mockMvc;
    private final ObjectMapper objectMapper;

    @Autowired
    public AuthControllerIntegrationTests(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
    }

    @Test
    @Order(1)
    public void testCreateUserSuccess() throws Exception {
        UserDto userDto = TestUsers.successPostCreate();
        String userJson = objectMapper.writeValueAsString(userDto);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
        ).andExpect(
                MockMvcResultMatchers.status().isCreated()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.uid").isNumber()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.username").isString()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.meta.lid").isNumber()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.meta.visible").value(
                        anyOf(
                                equalTo("all"), equalTo("none"),
                                equalTo("pupil"), equalTo("teacher"),
                                equalTo("friend")
                        )
                )
        ).andReturn();

        TestUsers.validUID = JsonPath.read(result.getResponse().getContentAsString(), "$.uid");
        System.out.println(TestUsers.validUID);
    }

    @Test
    @Order(2)
    public void testCreateUserFailure() throws Exception {
        UserEntity userEntity = TestUsers.failurePostCreateExistingUsername();
        testRegistrationFailure(userEntity);

        userEntity = TestUsers.failurePostCreateExistingEmail();
        testRegistrationFailure(userEntity);

        userEntity = TestUsers.failurePostCreateWrongVisibility();
        testRegistrationFailure(userEntity);
    }

    private void testRegistrationFailure(UserEntity userEntity) throws Exception {
        String userJson = objectMapper.writeValueAsString(userEntity);

        mockMvc.perform(
                MockMvcRequestBuilders.post("/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
        ).andExpect(
                MockMvcResultMatchers.status().isBadRequest()
        );
    }

    @Test
    @Order(3)
    public void testLoginUserSuccess() throws Exception {
        LoginDto loginDto = TestUsers.successPostLogin();
        String loginJson = objectMapper.writeValueAsString(loginDto);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.token").isString()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.tokenType").value("Bearer ")
        ).andReturn();

        TestUsers.validToken = JsonPath.read(result.getResponse().getContentAsString(), "$.token");
        System.out.println(TestUsers.validToken);
    }

    @Test
    @Order(4)
    public void testLoginUserFailure() throws Exception {
        LoginDto loginDto = TestUsers.failurePostLogin();
        String loginJson = objectMapper.writeValueAsString(loginDto);

        mockMvc.perform(
                MockMvcRequestBuilders.post("/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson)
        ).andExpect(
                MockMvcResultMatchers.status().isUnauthorized()
        );
    }
}
