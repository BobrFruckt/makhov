package ru.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void testAdd() { assertEquals(5.0, calc.add(2, 3)); }
    @Test
    void testSubtract() { assertEquals(2.0, calc.subtract(5, 3)); }
    @Test
    void testMultiply() { assertEquals(6.0, calc.multiply(2, 3)); }
    @Test
    void testDivide() {
        assertEquals(2.0, calc.divide(6, 3));
        assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
    }
    @Test
    void testPower() { assertEquals(8.0, calc.power(2, 3)); }
    @Test
    void testSquareRoot() {
        assertEquals(3.0, calc.squareRoot(9));
        assertThrows(ArithmeticException.class, () -> calc.squareRoot(-4));
    }
    @Test
    void testFactorial() {
        assertEquals(120, calc.factorial(5));
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-3));
    }
    @Test
    void testMemorySaveAndRecall() {
        calc.memorySave(42.0);
        assertEquals(42.0, calc.memoryRecall());
    }
    @Test
    void testMemoryAdd() {
        calc.memorySave(10.0);
        calc.memoryAdd(5.0);
        assertEquals(15.0, calc.memoryRecall());
    }
    @Test
    void testMemoryClear() {
        calc.memorySave(100.0);
        calc.memoryClear();
        assertEquals(0.0, calc.memoryRecall());
    }
}