package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {
    private final CalculatorService calculator = new CalculatorService();

    @Test
    void testAdd() {
        assertEquals(15, calculator.add(10, 5));
        assertEquals(0, calculator.add(-5, 5));
        assertEquals(100, calculator.add(25, 25, 25, 25));
        assertEquals(0, calculator.add());
    }

    @ParameterizedTest
    @CsvSource({
        "10, 20, 30, 20.0",
        "5, 5, 5, 5.0",
        "1, 2, 3, 2.0",
        "100, 200, 300, 200.0"
    })
    void testAverage(int a, int b, int c, double expected) {
        assertEquals(expected, calculator.average(a, b, c), 0.001);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5})
    void testFactorial(int n) {
        long[] expectedResults = {1, 1, 2, 6, 24, 120};
        assertEquals(expectedResults[n], calculator.factorial(n));
    }

    @Test
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    @Test
    void testParallelSum() {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int result = calculator.parallelSum(numbers);
        assertEquals(55, result); // 1+2+3+...+10 = 55
    }
}