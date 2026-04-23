# AI Usage – Question 3

**AI Tools Used:**
Claude (Anthropic)

**Prompts Used:**
1. How do I write JUnit 5 tests for a class with average(), letterGrade(), and isPassing() methods?
2. How do I test boundary values at score 0 and score 60?
3. How do I use assertThrows() in JUnit 5 for IllegalArgumentException?

**How AI Helped:**
AI helped structure the test class with @BeforeEach for setup and showed how to use assertThrows() with a lambda expression for exception testing. It also clarified how to pick meaningful boundary values (0 and 60) that sit right at the edges of the grading logic.

**Reflection:**
I learned that boundary testing is about finding the exact edges of conditional logic — not just typical values — and that JUnit 5's assertThrows() makes exception testing clean and readable.
