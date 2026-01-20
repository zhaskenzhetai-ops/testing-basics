package service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add_shouldReturnCorrectSum() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void subtract_shouldReturnDifference() {
        assertEquals(1, calculator.subtract(3, 2));
    }

    @Test
    void multiply_shouldReturnProduct() {
        assertEquals(6, calculator.multiply(2, 3));
    }

    @Test
    void divide_shouldReturnQuotient() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    void divide_byZero_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }
}
