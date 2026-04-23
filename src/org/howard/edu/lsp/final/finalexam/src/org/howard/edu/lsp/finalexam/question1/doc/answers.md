# Question 1 Answers – Concurrency & Object-Oriented Design

## Part 1: Shared Resources and Risk (10 points)

**Shared Resource #1:**
`nextId` — the integer counter that assigns unique IDs. Multiple threads can read and increment it simultaneously.

**Shared Resource #2:**
`requests` — the `ArrayList<String>` that holds all service requests. Multiple threads can add to it at the same time.

**Concurrency Problem:**
A **race condition** can occur. Two threads may call `addRequest()` at the same time, both read the same value of `nextId`, and both get the same ID — meaning two requests end up with identical IDs, breaking uniqueness.

**Why addRequest() is unsafe:**
`addRequest()` calls `getNextId()` and then `requests.add()` as two separate, non-atomic steps. There is no lock protecting the entire sequence. A second thread can jump in between those two steps — after one thread reads the ID but before it adds to the list — causing a race condition. Neither `nextId` nor `requests` is protected across the full operation.

---

## Part 2: Evaluate Fixes (10 points)

**Fix A: `public synchronized int getNextId() { ... }`**
**NOT correct.**
This only synchronizes the ID-generation step. The rest of `addRequest()` — including the call to `requests.add()` — is still unsynchronized. Two threads can still interleave between getting an ID and adding to the list, leaving the `requests` list vulnerable to corruption.

**Fix B: `public synchronized void addRequest(String studentName) { ... }`**
**Correct.**
Synchronizing `addRequest()` locks the entire method, making the complete operation — get ID + add to list — atomic. Since `getNextId()` is only ever called from inside `addRequest()`, both shared resources (`nextId` and `requests`) are now fully protected. No two threads can run `addRequest()` at the same time.

**Fix C: `public synchronized List<String> getRequests() { ... }`**
**NOT correct.**
This only synchronizes the *reading* of the list. It does nothing to protect `addRequest()` while it is writing. The original race condition still exists because the problematic code — inside `addRequest()` — is still unprotected.

---

## Part 3: Object-Oriented Design (5 points)

**Should `getNextId()` be public? No.**

Based on Arthur Riel's heuristic that *implementation details should be hidden inside a class and not exposed through its interface*, `getNextId()` should be **private**. It is a helper method that only exists to support the internal logic of `addRequest()`. It is not part of the public contract of `RequestManager` and has no meaning to outside callers. Exposing it publicly breaks encapsulation: callers could invoke it directly, disrupting the ID counter in unpredictable ways. Riel's principle is that the public interface of a class should only contain operations that make sense from the perspective of the class's role — managing requests — not internal plumbing like ID generation.

---

## Part 4: Alternative Synchronization Approach (10 points)

**Description:**
The alternative approach discussed in lecture is using **atomic variables** from `java.util.concurrent.atomic` — specifically `AtomicInteger`. Instead of using `synchronized`, `AtomicInteger` provides thread-safe increment operations at the hardware level (using compare-and-swap), with no need for explicit locking. Combined with a thread-safe list (such as `CopyOnWriteArrayList`), `addRequest()` becomes safe without any `synchronized` keyword.

**Code Snippet:**

```java
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class RequestManager {
    private AtomicInteger nextId = new AtomicInteger(1);
    private List<String> requests = new CopyOnWriteArrayList<>();

    public void addRequest(String studentName) {
        int id = nextId.getAndIncrement();
        String request = "Request-" + id + " from " + studentName;
        requests.add(request);
    }

    public List<String> getRequests() {
        return requests;
    }
}
```
`AtomicInteger.getAndIncrement()` atomically reads and increments `nextId` in one operation, eliminating the race condition on the counter. `CopyOnWriteArrayList` makes writes to `requests` thread-safe as well.
