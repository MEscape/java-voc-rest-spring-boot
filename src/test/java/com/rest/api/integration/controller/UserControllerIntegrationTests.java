package com.rest.api.integration.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.testDataUtil.TestUsers;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserControllerIntegrationTests {
    private final MockMvc mockMvc;
    private final ObjectMapper objectMapper;
    private static String validUIDNormal;
    private static String validUIDAdmin;
    private static String validJwtNormal;
    private static String validJwtAdmin;
    private static String validUIDNormalBackUp;
    private static String validJwtNormalBackUp;

    @Autowired
    public UserControllerIntegrationTests(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
    }

    @BeforeAll
    public static void setUpVariables() {
        //max
        validJwtNormal = "eyJhbGciOiJIUzM4NCJ9.eyJzdWIiOiJtYXgiLCJpYXQiOjE3MTk5ODk2NTksImV4cCI6MTcyMDA1OTY1OX0.Lprl4ZyNQ1yC_icD_vHqyjE3gwI_ozWfDcuHWmXE33mJ2smozZ4SbgNMAHck0H6J";
        validUIDNormal = "39";

        //testUser -> AuthTest
        validJwtNormalBackUp = "eyJhbGciOiJIUzM4NCJ9.eyJzdWIiOiJ0ZXN0VXNlciIsImlhdCI6MTcyMDAwMzU5MiwiZXhwIjoxNzIwMDczNTkyfQ.IFmluXRQxv9q5Z-3clnhmX3J7mZtyfeT8kkv2a6BmU-Zhu4C7vTyC_dD5xgW6eRq";
        validUIDNormalBackUp = "38";

        //mesc
        validJwtAdmin = "eyJhbGciOiJIUzM4NCJ9.eyJzdWIiOiJtZXNjIiwiaWF0IjoxNzIwMDAzODI0LCJleHAiOjE3MjAwNzM4MjR9.SD83bIeHAbjLro1SWLHGV4n-89sI1wNAcxV0V-ELf3oeem1yAxz1w_0djIVsbFr0";
        validUIDAdmin = "16";
    }

    private void assertCommonUserJsonPathsAdmin(ResultActions resultActions, String prefix) throws Exception {
        resultActions
                .andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".uid").isNumber()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".username").isString()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".password").isString()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".email").isString()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".meta.lid").isNumber()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".meta.visible").value(
                                anyOf(
                                        equalTo("all"), equalTo("none"),
                                        equalTo("pupil"), equalTo("teacher"),
                                        equalTo("friend")
                                )
                        )
                );
    }

    private void assertCommonUserJsonPathsNormal(ResultActions resultActions, String prefix) throws Exception {
        resultActions
                .andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".uid").isNumber()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".username").isString()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".meta.lid").isNumber()
                ).andExpect(
                        MockMvcResultMatchers.jsonPath(prefix + ".meta.visible").value(
                                anyOf(
                                        equalTo("all"), equalTo("none"),
                                        equalTo("pupil"), equalTo("teacher"),
                                        equalTo("friend")
                                )
                        )
                );
    }

    @Test
    @Order(1)
    public void testUsersGetSuccessNormal() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users?pageNumber=0&pageSize=10")
                        .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsNormal(resultActions, "$.[0]");
    }

    @Test
    @Order(2)
    public void testUsersGetSuccessAdmin() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users?pageNumber=0&pageSize=10")
                        .header("Authorization", "Bearer " + validJwtAdmin)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsAdmin(resultActions, "$.[0]");
    }

    @Test
    @Order(3)
    public void testUsersGetFailurePageSizeNumber() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users")
                        .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isBadRequest()
        );
    }

    @Test
    @Order(4)
    public void testUserByKeywordGetSuccessNormal() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/username/mes")
                        .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsNormal(resultActions, "$.[0]");
    }

    @Test
    @Order(5)
    public void testUserByKeywordGetSuccessAdmin() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/username/mes")
                        .header("Authorization", "Bearer " + validJwtAdmin)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsAdmin(resultActions, "$.[0]");
    }

    @Test
    @Order(6)
    public void testUserByIdGetSuccessNormal() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/" + validUIDNormal)
                    .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsNormal(resultActions, "$");
    }

    @Test
    @Order(7)
    public void testUserByIdGetSuccessAdminVisibility() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/" + validUIDNormal)
                        .header("Authorization", "Bearer " + validJwtAdmin)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsNormal(resultActions, "$");
    }

    @Test
    @Order(8)
    public void testUserByIdGetFailureExisting() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/" + -1)
                        .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isBadRequest()
        );
    }

    @Test
    @Order(9)
    public void testUserByIdGetFailureVisibility() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/1")
                        .header("Authorization", "Bearer " + validJwtNormal)
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    @Order(10)
    public void testUserByIdGetSuccessAdmin() throws Exception {
        ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get("/v1/users/" + validUIDNormal)
                        .header("Authorization", "Bearer " + validJwtAdmin)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );

        assertCommonUserJsonPathsAdmin(resultActions, "$");
    }

    @Test
    @Order(11)
    public void testUserPutSuccess() throws Exception {
        UserDto userDto = TestUsers.successPut();
        String userJson = objectMapper.writeValueAsString(userDto);

        mockMvc.perform(
                MockMvcRequestBuilders.put("/v1/users/" + validUIDNormal)
                        .header("Authorization", "Bearer " + validJwtNormal)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    @Order(12)
    public void testUserPutFailureExisting() throws Exception {
        UserDto userDto = TestUsers.successPut();
        String userJson = objectMapper.writeValueAsString(userDto);

        mockMvc.perform(
                MockMvcRequestBuilders.put("/v1/users/" + -1)
                        .header("Authorization", "Bearer " + validJwtAdmin)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
        ).andExpect(
                MockMvcResultMatchers.status().isBadRequest()
        );
    }

    @Test
    @Order(13)
    public void testUserPutFailureAuthorization() throws Exception {
        UserDto userDto = TestUsers.successPut();
        String userJson = objectMapper.writeValueAsString(userDto);

        mockMvc.perform(
                MockMvcRequestBuilders.put("/v1/users/" + validUIDAdmin)
                        .header("Authorization", "Bearer " + validJwtNormalBackUp)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    @Order(14)
    public void testUserDeleteFailureExisting() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.delete("/v1/users/" + -1)
                        .header("Authorization", "Bearer " + validJwtAdmin)
        ).andExpect(
                MockMvcResultMatchers.status().isBadRequest()
        );
    }

    @Test
    @Order(15)
    public void testUserDeleteFailureAuthorization() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.delete("/v1/users/" + validUIDAdmin)
                        .header("Authorization", "Bearer " + validJwtNormalBackUp)
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    @Order(16)
    public void testUserDeleteSuccess() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.delete("/v1/users/" + validUIDNormalBackUp)
                        .header("Authorization", "Bearer " + validJwtNormalBackUp)
        ).andExpect(
                MockMvcResultMatchers.status().isNoContent()
        );
    }
}
