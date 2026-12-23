package org.example;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    // === Tests ===

    @Test
    void testAdd() {
        assertEquals(9, App.add(4, 5));
    }

    @Test
    void testIsPrimeTrue() {
        assertTrue(App.isPrime(17));
    }

    @Test
    void testIsPrimeFalse() {
        assertFalse(App.isPrime(1)); // 1 is not prime
    }

    // 

    @Test
    void testFactorial() {
        assertEquals(120, App.factorial(5));
    }

    @Test
    void testFactorialNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> App.factorial(-1));
    }

    @Test
    void testIsPalindrome() {
        assertTrue(App.isPalindrome("level"));
    }

    // 

    @Test
    void testCharFrequency() {
        Map<Character, Integer> expected = new HashMap<>();
        expected.put('a', 2);
        expected.put('b', 1);
        expected.put('c', 1);
        assertEquals(expected, App.charFrequency("abac"));
    }

    @Test
    void testIsAnagram() {
        assertTrue(App.isAnagram("listen", "silent"));
    }

    @Test
    void testFibonacciUpTo() {
        List<Integer> expected = Arrays.asList(0, 1, 1, 2, 3, 5, 8);
        assertEquals(expected, App.fibonacciUpTo(10));
    }

    
}


