# lab-leetcode

Personal lab to level up skills in **Object-Oriented Design, Clean Code, Java, SOLID, Design Patterns, Software Architecture, Clean Architecture, Hexagonal Architecture, and System Design**, through a challenge-based evaluation system.

## How it works

1. Each round, a new challenge is created under `challenges/`, in its own folder containing a `CHALLENGE.md` with the problem statement.
2. I solve the challenge by placing my `.java` files inside the challenge folder.
3. The evaluator (assistant) reviews the solution and writes an `EVALUATION.md` in the same folder, with a grade and feedback (what was great, good, and what could be improved).
4. Overall progress is tracked in [`PROGRESS.md`](./PROGRESS.md).

## Structure of each challenge

```
challenges/
  001-oop-easy-<slug>/
    CHALLENGE.md       # challenge statement
    EVALUATION.md       # feedback + grade (created after solving)
    *.java              # my solution
```

There's no build tool (Maven/Gradle) — challenges use plain Java, compiled/run manually (`javac` / `java`). This also applies to Spring challenges: dependencies are downloaded manually and the classpath is assembled by hand (`java -cp ...`).

## Progression

Challenges progress **by level**: first all topics at the **Easy** level, then **Medium**, then **Hard**. Within each level, the topic of the next challenge is chosen round by round (not necessarily in a fixed order).

See the topic list and progress in [`PROGRESS.md`](./PROGRESS.md).

## Evaluator checklist (read this before creating or evaluating a challenge)

**Before creating a new challenge:**

- Check [`PROGRESS.md`](./PROGRESS.md) to see the current level and which topics are still pending at that level.
- If the topic wasn't specified by the user, ask which topic (among the pending ones for the current level) to use next.
- Write the `CHALLENGE.md` with an explicit **"Evaluation criteria"** section, so the grading criteria are known upfront.
- Describe the desired **outcome/behavior**, not the technique/implementation to use — never name the specific pattern, principle, data type/structure, or Java feature expected (e.g. ask for "the rest of the system shouldn't need to know the account's concrete type", not "using inheritance/polymorphism"; ask for "a document field", not "can be a simple `String`"). Naming the technique or type gives away the answer; the point of the challenge is letting the solver choose, and evaluating whether that choice was appropriate.
- When listing required capabilities/operations, describe them in plain language (e.g. "deposit, withdraw, transfer, and balance inquiry") — never as method signatures (`depositar(valor)`, `sacar(valor)`, etc.). Naming the method and its parameters gives away the design; let the solver decide the method names, signatures, and how operations are exposed.
- A topic doesn't need to be picked just once per level — several challenges can be done for the same topic/level before moving to the next one.
- Register the new challenge as "In progress" in the `PROGRESS.md` history table.

**Before evaluating a submitted solution:**

- Compile and run the `.java` files (`javac` / `java`) to confirm the solution actually builds and behaves as expected — don't grade code that doesn't compile without saying so explicitly.
- **Gate check before grading:** if the solution has critical issues — a mandatory requirement missing, a business rule not respected, or a bug that breaks the expected behavior — do **not** write a grade/`EVALUATION.md` yet. Instead, clearly point out *what* is wrong and *where* (which class/method/rule), without revealing the fix or giving away the solution, and ask to keep working on it. Only move on to a full evaluation once the mandatory requirements are actually met.
- Review the solution qualitatively against the criteria listed in that challenge's `CHALLENGE.md`.
- Write an `EVALUATION.md` in the challenge folder with a grade and feedback structured as: **o que foi ótimo**, **o que foi bom**, **o que poderia ser melhor**.
- After grading, share an alternative solution/approach for comparison (not necessarily "better", just another design perspective).
- Update the challenge's row in `PROGRESS.md`'s history table (grade, date) and increment that topic/level's count in the progress table.

**General evaluation dimensions (in addition to each challenge's own "Evaluation criteria" section):**

- **Design patterns** — used correctly and with purpose where they fit naturally; flag when a pattern would have simplified the design but wasn't used; also flag when a pattern is forced/over-engineered where a simpler solution would do.
- **Clean Code** — meaningful names, small functions with a single level of abstraction, no duplicated logic (DRY), no magic numbers/strings, comments only where they add real value.
- **Bug-prone constructs** — logic that "works by accident": off-by-one errors, unprotected mutable shared state, improper null-handling, swallowed exceptions, resource leaks (unclosed streams/connections).
- **SOLID principles** — as much as possible, the solution shouldn't violate SOLID, even when it isn't the challenge's main topic; violations are flagged and explained.
- **Correctness under edge cases** — not just the happy path: null/empty inputs, boundary values, negative numbers, concurrent access when relevant.
- **Testability** — even without a testing framework, is the code structured so it *could* be unit tested easily (pure functions, dependency injection instead of hardcoded `new`, no static/global state)?
- **Extensibility (Open/Closed)** — would adding a new variant/rule require modifying a lot of existing code, or does the design accommodate change?
- **Idiomatic Java** — proper use of `equals`/`hashCode`, immutability where it makes sense, `Optional` instead of returning `null`, enums instead of magic strings, try-with-resources, etc.
- **Consistency** — uniform naming/style conventions and abstraction level throughout the codebase.
- **Requirement coverage** — all functional requirements and business rules from the challenge were actually implemented, not just part of them.
