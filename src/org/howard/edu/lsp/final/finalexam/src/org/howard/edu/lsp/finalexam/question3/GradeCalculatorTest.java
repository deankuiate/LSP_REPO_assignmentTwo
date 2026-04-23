package org.howard.edu.lsp.finalexam.question3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test class for GradeCalculator.
 * Covers average(), letterGrade(), isPassing(), boundary values, and exception cases.
 */
public class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new GradeCalculator();
    }

    // -----------------------------------------------------------------------
    // 1. Test for average()
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("average() returns correct average for three valid scores")
    public void testAverageWithValidScores() {
        double result = calculator.average(90, 80, 70);
        assertEquals(80.0, result, 0.001, "Average of 90, 80, 70 should be 80.0");
    }

    // -----------------------------------------------------------------------
    // 2. Test for letterGrade()
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("letterGrade() returns 'B' for an average of 85")
    public void testLetterGradeB() {
        String grade = calculator.letterGrade(85.0);
        assertEquals("B", grade, "Average of 85 should return letter grade B");
    }

    // -----------------------------------------------------------------------
    // 3. Test for isPassing()
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("isPassing() returns true for average of 75")
    public void testIsPassingForPassingGrade() {
        assertTrue(calculator.isPassing(75.0), "Average of 75 should be passing");
    }

    // -----------------------------------------------------------------------
    // 4a. Boundary-value test — exactly at 60 (D / passing boundary)
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Boundary: average of exactly 60 should be a 'D' and passing")
    public void testBoundaryAverageExactly60() {
        double avg = calculator.average(60, 60, 60);
        assertEquals(60.0, avg, 0.001);
        assertEquals("D", calculator.letterGrade(avg));
        assertTrue(calculator.isPassing(avg), "Exactly 60 should be passing");
    }

    // -----------------------------------------------------------------------
    // 4b. Boundary-value test — exactly at 0 (lowest valid score)
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Boundary: average of exactly 0 should be 'F' and failing")
    public void testBoundaryAverageExactlyZero() {
        double avg = calculator.average(0, 0, 0);
        assertEquals(0.0, avg, 0.001);
        assertEquals("F", calculator.letterGrade(avg));
        assertFalse(calculator.isPassing(avg), "Average of 0 should not be passing");
    }

    // -----------------------------------------------------------------------
    // 5a. Exception test — score above 100
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Exception: score above 100 throws IllegalArgumentException")
    public void testExceptionForScoreAbove100() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.average(101, 50, 50);
        }, "Score of 101 should throw IllegalArgumentException");
    }

    // -----------------------------------------------------------------------
    // 5b. Exception test — negative score
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Exception: negative score throws IllegalArgumentException")
    public void testExceptionForNegativeScore() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.average(80, -1, 70);
        }, "Negative score should throw IllegalArgumentException");
    }
}
