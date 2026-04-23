package org.howard.edu.lsp.finalexam.question2;

import java.util.ArrayList;
import java.util.List;

/**
 * Driver class that demonstrates the Template Method pattern
 * using polymorphism through a List of Report objects.
 */
public class ReportDriver {

    /**
     * Main method — adds StudentReport and CourseReport to a list,
     * then calls generateReport() on each, demonstrating polymorphism.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        List<Report> reports = new ArrayList<>();
        reports.add(new StudentReport());
        reports.add(new CourseReport());

        for (Report report : reports) {
            report.generateReport();
            System.out.println(); // blank line between reports
        }
    }
}
