package com.example.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @ParameterizedTest
    @CsvSource({
        "hello, olleh",
        "Java, avaJ",
        "'', ''",
        "a, a",
        "racecar, racecar"
    })
    void testReverse(String input, String expected) {
        assertEquals(expected, StringUtils.reverse(input));
    }

    @Test
    void testReverseNull() {
        assertNull(StringUtils.reverse(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"racecar", "A man a plan a canal Panama", "12321", "madam", ""})
    void testIsPalindromeTrue(String input) {
        assertTrue(StringUtils.isPalindrome(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", "Java", "not a palindrome", "abc"})
    void testIsPalindromeFalse(String input) {
        assertFalse(StringUtils.isPalindrome(input));
    }

    @Test
    void testIsPalindromeNull() {
        assertFalse(StringUtils.isPalindrome(null));
    }

    @Test
    void testGenerateRandomString() {
        for (int length : new int[]{1, 5, 10, 20}) {
            String random = StringUtils.generateRandomString(length);
            assertNotNull(random);
            assertEquals(length, random.length());
            assertTrue(random.matches("[A-Za-z0-9]+"));
        }
    }

    @Test
    void testGenerateRandomStringZeroOrNegative() {
        assertEquals("", StringUtils.generateRandomString(0));
        assertEquals("", StringUtils.generateRandomString(-5));
    }
}