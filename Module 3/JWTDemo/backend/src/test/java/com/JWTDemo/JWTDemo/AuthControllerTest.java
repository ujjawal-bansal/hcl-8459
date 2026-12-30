package com.JWTDemo.JWTDemo;

import com.JWTDemo.JWTDemo.repository.UserRepository;
import com.JWTDemo.JWTDemo.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AuthControllerTest {
    @Test
    void registrationAndLoginKeepTheSameContract(@Autowired MockMvc mvc, @Autowired UserRepository users,
            @Autowired PasswordEncoder encoder, @Autowired JwtService jwt) throws Exception {
        String body = """
                {"username":"alice","password":"sample-password"}
                """;
        String register = "/api/v1/auth/register";
        String login = "/api/v1/auth/login";
        mvc.perform(post(register).contentType("application/json").content(body))
                .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("alice"))
                .andExpect(jsonPath("$.token").isNotEmpty());
        assertTrue(encoder.matches("sample-password", users.findByUsername("alice").orElseThrow().getPassword()));
        mvc.perform(post(register).contentType("application/json").content(body))
                .andExpect(status().isConflict()).andExpect(jsonPath("$.error").value("username is already in use"));
        mvc.perform(post(login).contentType("application/json").content(body.replace("sample-password", "wrong")))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.error").value("invalid username or password"));
        var result = mvc.perform(post(login).contentType("application/json").content(body))
                .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("alice")).andReturn();
        String token = new tools.jackson.databind.json.JsonMapper()
                .readTree(result.getResponse().getContentAsString()).get("token").asString();
        assertEquals("alice", jwt.verifyAndGetUsername(token));
        mvc.perform(get("/api/v1/auth/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("alice"));
    }
}
