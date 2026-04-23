package org.howard.edu.lsp.finalexam.question3;

/**
 * Calculates letter grades and pass/fail status from numeric scores.
 * Provided as part of the final exam — do not modify.
 */
public class GradeCalculator {

    /**
     * Returns the average of three scores.
     *
     * @param score1 first score (0–100)
     * @param score2 second score (0–100)
     * @param score3 third score (0–100)
     * @return average as a double
     * @throws IllegalArgumentException if any score is outside 0–100
     */
    public double average(int score1, int score2, int score3) {
        validateScore(score1);
        validateScore(score2);
        validateScore(score3);
        return (score1 + score2 + score3) / 3.0;
    }

    /**
     * Returns the letter grade for the given average.
     *
     * @param average the computed average
     * @return "A", "B", "C", "D", or "F"
     */
    public String letterGrade(double average) {
        if (average >= 90) return "A";
        else if (average >= 80) return "B";
        else if (average >= 70) return "C";
        else if (average >= 60) return "D";
        else return "F";
    }

    /**
     * Returns true if the average is 60 or above (passing).
     *
     * @param average the computed average
     * @return true if passing, false otherwise
     */
    public boolean isPassing(double average) {
        return average >= 60;
    }

    /**
     * Validates that a score is in the range [0, 100].
     *
     * @param score the score to validate
     * @throws IllegalArgumentException if out of range
     */
    private void validateScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
    }
}
