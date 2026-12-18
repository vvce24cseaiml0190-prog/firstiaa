package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    App obj = new App();

    @Test
    public void testAverageOfTwoNumbers() {
        assertEquals(15.0,
                obj.averageTwoNumbers(10, 20), 0.001);
    }

    @Test
    public void testAverageOfThreeNumbers() {
        assertEquals(20.0,
                obj.averageThreeNumbers(10, 20, 30), 0.001);
    }
}