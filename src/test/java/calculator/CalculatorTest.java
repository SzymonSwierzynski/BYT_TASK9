package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Negative numbers must be handled, not just positives.
    @Test
    void addWorksWithNegativeNumbers() {
        assertEquals(-1.0, calculator.add(2.0, -3.0), DELTA);
    }

    // 0.1 + 0.2 is not exactly 0.3 in double; the spec says results are compared with delta 1e-9.
    @Test
    void addDecimalsWithinTolerance() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
    }

    // Happy path from the spec example.
    @Test
    void subtractReturnsDifference() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
    }

    // Order matters: a - b, not b - a, so a smaller a must give a negative result.
    @Test
    void subtractCanReturnNegativeResult() {
        assertEquals(-2.0, calculator.subtract(3.0, 5.0), DELTA);
    }

    // Subtracting a negative number adds it.
    @Test
    void subtractNegativeNumbers() {
        assertEquals(-5.0, calculator.subtract(-10.0, -5.0), DELTA);
    }

    // Happy path from the spec example.
    @Test
    void multiplyReturnsProduct() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
    }

    // Sign rules: negative * negative is positive, negative * positive is negative.
    @Test
    void multiplyHandlesSigns() {
        assertEquals(10.0, calculator.multiply(-5.0, -2.0), DELTA);
        assertEquals(-10.0, calculator.multiply(-5.0, 2.0), DELTA);
    }

    // Anything times zero is zero, from either side.
    @Test
    void multiplyByZeroIsZero() {
        assertEquals(0.0, calculator.multiply(2.0, 0.0), DELTA);
        assertEquals(0.0, calculator.multiply(0.0, 2.0), DELTA);
    }

    // Spec example: the result is not truncated like integer division.
    @Test
    void divideReturnsDecimalQuotient() {
        assertEquals(3.5, calculator.divide(7.0, 2.0), DELTA);
    }

    // Sign rule for division.
    @Test
    void divideNegativeByPositiveIsNegative() {
        assertEquals(-3.0, calculator.divide(-6.0, 2.0), DELTA);
    }

    // Zero divided by a non-zero number is a valid result (0), not an error.
    @Test
    void divideZeroByNumberIsZero() {
        assertEquals(0.0, calculator.divide(0.0, 5.0), DELTA);
    }

    // Division by zero is mathematically undefined so throws IllegalArgumentException
    @Test
    void divideByZeroThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5.0, 0.0));
    }

    // 0 / 0 is undefined too (Java would return NaN).
    @Test
    void divideZeroByZeroThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0.0, 0.0));
    }

    // Happy path from the spec example.
    @Test
    void powerReturnsBaseRaisedToExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    // Any non-zero number to the power 0 is 1.
    @Test
    void powerWithZeroExponentIsOne() {
        assertEquals(1.0, calculator.power(5.0, 0), DELTA);
    }

    // A negative exponent means 1 / base^n.
    @Test
    void powerWithNegativeExponent() {
        assertEquals(0.25, calculator.power(2.0, -2), DELTA);
    }

    // A negative base with an odd exponent stays negative.
    @Test
    void powerNegativeBaseOddExponent() {
        assertEquals(-8.0, calculator.power(-2.0, 3), DELTA);
    }

    // 0 to a negative power is 1/0, which is undefined so throws IllegalArgumentException.
    @Test
    void powerZeroWithNegativeExponentThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, -1));
    }

    // Happy path from the spec example.
    @Test
    void sqrtOfPerfectSquare() {
        assertEquals(4.0, calculator.sqrt(16.0), DELTA);
    }

    // sqrt(0) = 0 must not throw.
    @Test
    void sqrtOfZeroIsZero() {
        assertEquals(0.0, calculator.sqrt(0.0), DELTA);
    }

    // The square root of a negative number is not a real number os throws IllegalArgumentException.
    @Test
    void sqrtOfNegativeThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1.0));
    }

    // Happy path from the spec example.
    @Test
    void factorialOfFive() {
        assertEquals(120L, calculator.factorial(5));
    }

    // By definition 0! = 1
    @Test
    void factorialOfZeroIsOne() {
        assertEquals(1L, calculator.factorial(0));
    }

    // 1! = 1.
    @Test
    void factorialOfOneIsOne() {
        assertEquals(1L, calculator.factorial(1));
    }

    // 20! is the largest factorial that still fits in a long, so it must work.
    @Test
    void factorialOfTwentyFitsInLong() {
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    // 21! exists but does not fit in a long so throws ArithmeticException (not a silent overflow).
    @Test
    void factorialOfTwentyOneThrowsArithmetic() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }

    // Factorial is not defined for negative numbers so throws IllegalArgumentException.
    @Test
    void factorialOfNegativeThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }
}