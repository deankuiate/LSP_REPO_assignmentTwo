package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete implementation of Report for course data.
 * Implements the variable steps of the Template Method pattern
 * using courseName and enrollment fields.
 */
public class CourseReport extends Report {

    /** The name of the course, set in loadData(). */
    private String courseName;

    /** The number of enrolled students, set in loadData(). */
    private int enrollment;

    /**
     * Loads sample course data into the report fields.
     */
    @Override
    protected void loadData() {
        courseName = "CSCI 363";
        enrollment = 45;
    }

    /**
     * Returns the header for the course report.
     *
     * @return formatted header string
     */
    @Override
    protected String formatHeader() {
        return "=== HEADER ===\nCourse Report";
    }

    /**
     * Returns the body containing course name and enrollment.
     *
     * @return formatted body string
     */
    @Override
    protected String formatBody() {
        return "=== BODY ===\nCourse: " + courseName + "\nEnrollment: " + enrollment;
    }

    /**
     * Returns the footer for the course report.
     *
     * @return formatted footer string
     */
    @Override
    protected String formatFooter() {
        return "=== FOOTER ===\nEnd of Course Report";
    }
}
