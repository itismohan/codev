package com.codev.component;

import com.codev.AgenticTestGeneratorApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * This is a sample component/integration test to show the expected output format for the agent.
 * The agent will generate similar tests using MockMvc.
 */
@SpringBootTest(classes = AgenticTestGeneratorApplication.class)
@AutoConfigureMockMvc
public class GreetingControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void greet_withNoParam_returnsHelloWorld() throws Exception {
        mockMvc.perform(get("/greet"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, World!"));
    }

    @Test
    void greet_withCustomParam_returnsHelloCustomName() throws Exception {
        mockMvc.perform(get("/greet").param("name", "ComponentTest"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, ComponentTest!"));
    }
}
