# AI Usage – Question 1

**AI Tools Used:**
Claude (Anthropic)

**Prompts Used:**
1. Explain what shared resources are in the RequestManager class and what concurrency risks they create.
2. Evaluate whether Fix A, Fix B, and Fix C correctly solve the race condition.
3. Based on Riel's heuristics, should getNextId() be public or private?
4. Show how AtomicInteger can replace synchronized to make addRequest() thread-safe.

**How AI Helped:**
AI helped clarify which synchronization fix correctly covered both shared resources and why. It also helped explain Riel's heuristics in the context of access modifiers, and provided a clean code example using AtomicInteger and CopyOnWriteArrayList.

**Reflection:**
I learned that synchronizing at the right level — the whole operation, not just one step — is what makes a fix actually correct. AtomicInteger is a cleaner, lower-overhead alternative to synchronized for simple counters.
