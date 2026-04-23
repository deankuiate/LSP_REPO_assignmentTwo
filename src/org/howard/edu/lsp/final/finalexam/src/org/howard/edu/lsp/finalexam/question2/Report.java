package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract base class that defines the Template Method pattern for generating reports.
 * The generateReport() method defines the fixed workflow: loadData → formatHeader →
 * formatBody → formatFooter. Subclasses implement the variable steps.
 */
public abstract class Report {

    /**
     * Template method — defines the fixed report generation workflow.
     * This method is final to prevent subclasses from changing the order of steps.
     */
    public final void generateReport() {
        loadData();
        System.out.println(formatHeader());
        System.out.println(formatBody());
        System.out.println(formatFooter());
    }

    /**
     * Loads the data needed for this report.
     * Subclasses must implement this to set their specific fields.
     */
    protected abstract void loadData();

    /**
     * Formats and returns the header section of the report.
     *
     * @return formatted header string
     */
    protected abstract String formatHeader();

    /**
     * Formats and returns the body section of the report.
     *
     * @return formatted body string
     */
    protected abstract String formatBody();

    /**
     * Formats and returns the footer section of the report.
     *
     * @return formatted footer string
     */
    protected abstract String formatFooter();
}
