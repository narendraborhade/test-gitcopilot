package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    void testSum() {

        Calculator calculator = new Calculator();
        Assertions.assertEquals(30, calculator.sum(calculator.numbers));
        Assertions.assertNotNull(calculator.numbers);
    }

}
