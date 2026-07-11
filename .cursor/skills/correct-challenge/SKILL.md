---
name: correct-challenge
description: >-
  Corrects (evaluates) a submitted solution to a lab-leetcode technical
  challenge in this repository: compiles/runs the Java files, checks
  business rules, grades against the challenge's own criteria plus the
  repo-wide evaluation dimensions, and writes an EVALUATION.md with a grade
  and feedback. Use when the user asks to correct, evaluate, review, or
  grade a challenge/desafio solution in this repo.
disable-model-invocation: true
---

# Correct Challenge

Evaluates a solved challenge under `challenges/<folder>/`, following the rules already defined in this repository — do not invent new criteria, reuse what's documented.

## Workflow

1. Identify the challenge folder: the one marked "In progress" in `PROGRESS.md`'s evaluation history table. If more than one is in progress or it's ambiguous, ask the user which one.
2. Read that challenge's `CHALLENGE.md` in full, especially its own "Evaluation criteria" section.
3. Read the **"Evaluator checklist"** and **"General evaluation dimensions"** sections of the root [`README.md`](../../README.md) — these rules apply to every challenge and must be followed exactly as written there (compile/run check, gate check before grading, feedback structure, general dimensions like SOLID, Clean Code, design patterns, testability, etc.).
4. Compile and run the submitted `.java` files (`javac` / `java`) to confirm the solution builds and behaves as expected.
5. Apply the **gate check** from `README.md`: if a mandatory requirement is missing, a business rule is violated, or there's a bug breaking expected behavior, do not grade. Explain what and where is wrong, without revealing the fix, and stop — wait for a new submission.
6. If the gate check passes, evaluate the solution against the challenge-specific criteria (from `CHALLENGE.md`) and the general evaluation dimensions (from `README.md`).
7. Write `EVALUATION.md` inside the challenge folder with a grade and feedback structured as: **o que foi ótimo**, **o que foi bom**, **o que poderia ser melhor**.
8. Share an alternative solution/approach for comparison, as described in `README.md`.
9. Update `PROGRESS.md`: fill in the grade/date in the history table row and increment that topic/level's count in the progress table.

## Output language

Write `EVALUATION.md` and all evaluation feedback in Portuguese, matching the rest of the challenge files.
