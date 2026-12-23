package org.example.math;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of {@link MathOperations}.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Single Responsibility (SRP):</b> this class is responsible only for
 *       mathematical operations. String and collection logic live in their own
 *       classes.</li>
 * </ul>
 */
public class BasicMathOperations implements MathOperations {

    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative number");
        }
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    @Override
    public List<Integer> fibonacciUpTo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative input");
        }
        List<Integer> result = new ArrayList<>();
        int a = 0;
        int b = 1;
        while (a <= n) {
            result.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        return result;
    }

    @Override
    public double average(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Empty array");
        }
        double sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum / arr.length;
    }
}
