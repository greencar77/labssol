---
name: gen-exercise-2
description: Generate and save 10 quadratic-equation exercises and solutions as paired PDF files.
---

# Generate quadratic exercises

Generate a randomized set of 10 quadratic equations and a separate PDF
containing their solutions.

## Exercise rules

- Use the form `ax^2 + bx + c = 0`.
- `a`, `b`, and `c` must be integers.
- Use `-200 <= a,b,c <= 200`.
- Require `a != 0`.
- Generate a fresh set on every invocation.
- Coefficients and roots must be different from the immediately previous
  generated set where practical.
- Randomly include:
    - two Vieta exercises asking for the sum and product of the roots;
    - at least two exercises with no real roots or repeated real roots;
    - some incomplete equations, such as `ax^2 + bx = 0` or
      `ax^2 + c = 0`;
    - the remaining exercises as regular quadratic equations.
- Mix all exercise types randomly.
- Do not label or describe exercise types.
- Number equations from 1 to 10.
- Put the number and equation on separate lines.

## Solution rules

- Show exact rational or radical solutions when practical.
- Otherwise round irrational real solutions to three decimal places.
- State clearly that no real solution exists for negative discriminants.
- Repeated roots must be identified once as a repeated root.
- Vieta solutions must include:
    - sum of roots: `-b/a`;
    - product of roots: `c/a`.
- Verify every solution mathematically before writing the PDFs.

## File rules

- Create two PDF files:
    - `<base>.pdf`;
    - `<base>_solutions.pdf`.
- Use the `<base>` name without `_solutions` for the exercise PDF.
- Include the date and minute in the base name:
  `quadratic_exercises_YYYYMMDD_HHMM`.
- Do not include seconds.
- Generate the solution PDF with the same base name plus `_solutions`
  before `.pdf`.
- Save PDFs in the project root.
- Save the generator application, if one is created, under `exec/`.
- The application must use paths relative to its own location.
- Do not preserve hard-coded absolute paths.

## Mathematical notation

- Render superscript exponents and fractions or radicals clearly.
- Use standard notation such as `Δ = b² − 4ac`.
- Avoid Unicode-only output that may render inconsistently.
- Prefer a PDF library that supports superscripts and symbols.

## Workflow

1. Generate candidate equations.
2. Randomize their order.
3. Validate all coefficients and special-case coverage.
4. Calculate and independently verify every solution.
5. Generate the exercise PDF.
6. Generate the solution PDF.
7. Verify that both PDF files exist and contain exactly 10 items.
8. Report the filenames and model used.

## Model reporting

If the host exposes the exact model name, report it.

If the host reports only `Auto`, use the wording:

> Generated using the GitHub Copilot host in Auto mode; the exact underlying
> model is not exposed.

Do not invent or claim a specific model name.