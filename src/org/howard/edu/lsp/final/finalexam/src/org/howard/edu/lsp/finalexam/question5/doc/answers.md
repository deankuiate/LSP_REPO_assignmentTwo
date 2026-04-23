# Question 5 Answers – Arthur Riel's Object-Oriented Design Heuristics

---

## Heuristic 1

**Name:**
All data should be hidden within its class.

**Explanation:**
This heuristic says that instance variables should always be private — never public or package-level. In lecture, this was illustrated with examples where making a field public allowed other classes to change it directly, bypassing any validation the owning class might do. When data is hidden, the class controls all access through methods, which makes it easier to change the internal representation later without breaking other code. This improves maintainability because only one class needs to change when the internal data structure changes.

---

## Heuristic 2

**Name:**
Do not put implementation details in the interface of a class.

**Explanation:**
A class's public methods should describe *what* it does, not *how* it does it. In lecture, this was shown through the `getNextId()` example in `RequestManager` — a method that manages an internal counter is an implementation detail and should be private, not public. When implementation details leak into the public interface, callers can start depending on them, making refactoring difficult. Keeping the interface clean and intention-revealing improves readability and makes the class easier to maintain over time.

---

## Heuristic 3

**Name:**
Beware of classes that have many accessor (get/set) methods defined in their public interface.

**Explanation:**
If a class exposes many getters and setters, it is essentially acting as a data container with no real behavior — other classes are doing its work for it. In lecture, this was discussed as a sign of poor object-oriented design where logic that belongs inside the class gets scattered across callers instead. A well-designed class should have meaningful behavior methods, not just a pile of field accessors. Reducing unnecessary getters and setters pushes logic to where the data lives, improving both readability and maintainability.
