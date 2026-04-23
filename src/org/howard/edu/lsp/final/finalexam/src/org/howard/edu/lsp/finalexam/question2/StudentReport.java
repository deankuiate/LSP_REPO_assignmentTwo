package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete implementation of Report for student data.
 * Implements the variable steps of the Template Method pattern
 * using studentName and gpa fields.
 */
public class StudentReport extends Report {

    /** The student's full name, set in loadData(). */
    private String studentName;

    /** The student's GPA, set in loadData(). */
    private double gpa;

    /**
     * Loads sample student data into the report fields.
     */
    @Override
    protected void loadData() {
        studentName = "John Doe";
        gpa = 3.8;
    }

    /**
     * Returns the header for the student report.
     *
     * @return formatted header string
     */
    @Override
    protected String formatHeader() {
        return "=== HEADER ===\nStudent Report";
    }

    /**
     * Returns the body containing student name and GPA.
     *
     * @return formatted body string
     */
    @Override
    protected String formatBody() {
        return "=== BODY ===\nStudent Name: " + studentName + "\nGPA: " + gpa;
    }

    /**
     * Returns the footer for the student report.
     *
     * @return formatted footer string
     */
    @Override
    protected String formatFooter() {
        return "=== FOOTER ===\nEnd of Student Report";
    }
}
