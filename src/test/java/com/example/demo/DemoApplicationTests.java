package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demo.service.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GreetingService greetingService;

    @Test
    void contextLoads() {
    }

    @Test
    void greetingServiceReturnsExpectedMessages() {
        assertEquals("Hello, World!", greetingService.greet(null));
        assertEquals("Hello, World!", greetingService.greet("   "));
        assertEquals("Hello, Spring!", greetingService.greet("Spring"));
    }

    @Test
    void greetEndpointReturnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/api/greets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, World!"));
    }

    @Test
    void greetEndpointReturnsPersonalizedGreeting() throws Exception {
        mockMvc.perform(get("/api/greets").param("username", "Alice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, Alice!"));
    }
}
