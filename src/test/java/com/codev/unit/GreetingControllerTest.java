package com.codev.unit;

import com.codev.controller.GreetingController;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * This is a sample unit test to show the expected output format for the agent.
 * The agent will generate similar tests using Mockito for dependencies.
 */
public class GreetingControllerTest {

    private final GreetingController greetingController = new GreetingController();

    @Test
    void greet_withDefaultName_returnsHelloWorld() {
        // Arrange
        String expected = "Hello, World!";
        
        // Act
        String actual = greetingController.greet("World");
        
        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void greet_withCustomName_returnsHelloCustomName() {
        // Arrange
        String name = "Manus";
        String expected = "Hello, Manus!";
        
        // Act
        String actual = greetingController.greet(name);
        
        // Assert
        assertEquals(expected, actual);
    }
}
