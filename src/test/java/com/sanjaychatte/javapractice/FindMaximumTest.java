package com.sanjaychatte.javapractice;

import com.sanjaychatte.javapractice.arrays.FindMaximum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FindMaximumTest {

    @Test
    void shouldFindMaximumInPositiveNumbers() {
        int[] numbers = {12, 45, 7, 89, 23};

        assertEquals(89, FindMaximum.findMax(numbers));
    }

    @Test
    void shouldFindMaximumWithNegativeNumbers() {
        int[] numbers = {-10, -5, -20, -2};

        assertEquals(-2, FindMaximum.findMax(numbers));
    }

    @Test
    void shouldHandleSingleElementArray() {
        int[] numbers = {42};

        assertEquals(42, FindMaximum.findMax(numbers));
    }

    @Test
    void shouldThrowExceptionForNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> FindMaximum.findMax(null));
    }

    @Test
    void shouldThrowExceptionForEmptyArray() {
        int[] numbers = {};

        assertThrows(IllegalArgumentException.class,
                () -> FindMaximum.findMax(numbers));
    }
}