---
name: gen-exercise
description: 'Generate a set of quadratic exercises for the user.'
---

# Execution

Generate a set of quadratic equations and their solutions. The user should be able to input a quadratic equation in the form `ax^2 + bx + c = 0` and receive the solutions for `x`.

Rules for exercises:
- The coefficients `a`, `b`, and `c` must be integers (negatives are allowed).
- Coefficient absolute values should be reasonable to calculate by hand (e.g., no greater than 200).
- Include a couple of Vietes exercises in the set, where the user can use the knowledge of the sum and product of the roots. Mix them randomly with the other exercises.
- Have a couple of exercises where no solution exist or both roots are equal.
- Let some equations not have full set of coefficients (e.g., `ax^2 + bx = 0` or `ax^2 + c = 0`).

Other rules:
- The solutions for `x` should be displayed with appropriate precision.
- Save exercises and solutions in different files (one for exercises, another for solutions).
- File format: PDF
- Number of exercises: 10
- Put date and time in the file name for versioning. No seconds are required for the time part.
- Solution file must have the same name as the exercise file but with `_solutions` appended before the file extension.
- Just assign numbers to equations, do not add hints what kind of exercise is it.
- Have the number of the exercise and equation in separate lines.
- If a Python or other application is produced along the way, then save it into project folder 'exec'.
- If a Python or other application use relative file paths in it.
- Use mathematical notation for the equations and solutions in the PDF files.
- Output which model was used to generate the exercises and solutions. If it is "Auto" then reveal, which one exactly was used.
- Every time the skill is run, it should generate a new set of exercises and solutions with different coefficients and roots.


