# Question 2 Answers – Template Method Design Explanation

## Design Explanation

The Template Method pattern is implemented in the abstract `Report` class through the `generateReport()` method, which is declared `final` to enforce a fixed workflow: `loadData()` → `formatHeader()` → `formatBody()` → `formatFooter()`. The invariant part of the algorithm — the sequence of steps and the printing — lives entirely in `generateReport()` inside `Report`. The variable parts — what data to load and how to format each section — are declared as `abstract` methods in `Report` and overridden in `StudentReport` and `CourseReport`. This means `ReportDriver` never needs to know what kind of report it is working with; it calls `generateReport()` through a `List<Report>` reference, which is classic polymorphism. The pattern enforces consistency (every report always follows the same structure) while still allowing each concrete subclass to customize its content.
