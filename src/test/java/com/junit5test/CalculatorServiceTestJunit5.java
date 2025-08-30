package com.junit5test;

import com.junit5test.Services.CalculatorService;
import org.junit.jupiter.api.*;

public class CalculatorServiceTestJunit5 {

    @BeforeAll
    public static void init() {
        System.out.println("This is single time logic");
    }

    @BeforeEach
    public void beforeEach() {
        System.out.println("Before each test case");
    }

    @Test
    @DisplayName("Test case of addition")
    public void addTwoNumbersTest() {
        System.out.println("First test case");
        int actualResult = CalculatorService.addTwoNumbers(11, 22);
        int expectedResult = 33;

        Assertions.assertEquals(actualResult, expectedResult, "test failed!!");
    }

    @Test
    @Disabled
    public void addAnyNumbers() {
        System.out.println("Second test case");
        int actualResult = CalculatorService.addAnyNumbers(11, 22, 33, 44);
        int expectedResult = 110;

        Assertions.assertEquals(actualResult, expectedResult, "test failed!!");
    }

    @AfterEach
    public void AfterEach() {
        System.out.println("After each test case");
    }

    @AfterAll
    public static void cleanup() {
        System.out.println("After all test case logic");
    }
}
