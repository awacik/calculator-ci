import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTests {
    @Test
    void sumNumbers() {
        assertEquals(5.0, Calculator.calculate(2.0, '+', 3.0));
    }
    @Test
    void subtractNumbers() {
        assertEquals(6.0, Calculator.calculate(10.0, '-', 4.0));
    }
    @Test
    void multiplyNumbers() {
        assertEquals(28.0, Calculator.calculate(7.0, '*', 4.0));
    }
    @Test
    void divideNumbers() {
        assertEquals(9.0, Calculator.calculate(81.0, '/', 9.0));
    }
    @Test
    void divisionByZero() {
        assertThrows(
                ArithmeticException.class,
                () -> Calculator.calculate(81.0, '/', 0));
    }
    @Test
    void unsupportedOperations() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Calculator.calculate(2.0, '%', 3.0));
    }
}
