# AI Usage – Question 2

**AI Tools Used:**
Claude (Anthropic)

**Prompts Used:**
1. How do I implement the Template Method pattern in Java with an abstract Report class?
2. How should loadData(), formatHeader(), formatBody(), and formatFooter() be declared?
3. How do I write a driver that uses List<Report> and polymorphism to call generateReport()?

**How AI Helped:**
AI helped structure the abstract class correctly, clarifying that the template method should be `final` so subclasses can't change the workflow order. It also helped explain how polymorphism allows the driver to call `generateReport()` without knowing the concrete type.

**Reflection:**
I learned that the Template Method pattern is specifically about locking in the *skeleton* of an algorithm while delegating the *steps* to subclasses — the `final` keyword on `generateReport()` is what makes that enforcement real.
