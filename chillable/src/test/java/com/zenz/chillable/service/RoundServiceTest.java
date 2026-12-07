package com.zenz.chillable.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RoundServiceTest {
    @Autowired
    private RoundService roundService;

    @Test
    void verifyCorrectGuess() {
        // Arrange: prepare existing database data
        // Act: call roundService.verifyChoice(...)
        // Assert: verify returned response and score
    }
}
