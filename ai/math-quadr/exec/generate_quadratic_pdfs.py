import math
import random
from datetime import datetime
from fractions import Fraction
from pathlib import Path

from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.enums import TA_CENTER
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer

random.seed()
out_dir = Path(__file__).resolve().parent.parent
timestamp = datetime.now().strftime("%Y%m%d_%H%M")
base = f"quadratic_exercises_{timestamp}"
exercise_path = out_dir / f"{base}.pdf"
solution_path = out_dir / f"{base}_solutions.pdf"


def coeff(value):
    if value > 0:
        return f"+ {value}"
    if value < 0:
        return f"− {abs(value)}"
    return ""


def equation(a, b, c):
    terms = []
    terms.append(("−" if a < 0 else "") + ("" if abs(a) == 1 else str(abs(a))) + "x<super>2</super>")
    if b:
        terms.append(("− " if b < 0 else "+ ") + ("" if abs(b) == 1 else str(abs(b))) + "x")
    if c:
        terms.append(("− " if c < 0 else "+ ") + str(abs(c)))
    text = " ".join(t for t in terms)
    return text.replace("+ −", "−") + " = 0"


def roots_text(a, b, c):
    discriminant = b * b - 4 * a * c
    if discriminant < 0:
        return f"No real solution; Δ = {discriminant}"
    if discriminant == 0:
        root = Fraction(-b, 2 * a)
        if root.denominator == 1:
            return f"x = {root.numerator} (equal roots)"
        return f"x = {root.numerator}/{root.denominator} (equal roots)"
    d_sqrt = math.isqrt(discriminant)
    if d_sqrt * d_sqrt == discriminant:
        r1 = Fraction(-b + d_sqrt, 2 * a)
        r2 = Fraction(-b - d_sqrt, 2 * a)
        def frac(r):
            return str(r.numerator) if r.denominator == 1 else f"{r.numerator}/{r.denominator}"
        return f"x = {frac(r1)}, {frac(r2)}"
    r1 = (-b + math.sqrt(discriminant)) / (2 * a)
    r2 = (-b - math.sqrt(discriminant)) / (2 * a)
    return f"x = ({-b} ± √{discriminant})/{2*a} ≈ {r1:.3f}, {r2:.3f}"


def random_integer_roots():
    while True:
        a = random.randint(1, 6)
        r1 = random.randint(-8, 8)
        r2 = random.randint(-8, 8)
        b = -a * (r1 + r2)
        c = a * r1 * r2
        if r1 != r2 and max(abs(a), abs(b), abs(c)) <= 200:
            return a, b, c


def make_viete():
    while True:
        a = random.randint(1, 6)
        r1 = random.randint(-8, 8)
        r2 = random.randint(-8, 8)
        b = -a * (r1 + r2)
        c = a * r1 * r2
        if r1 != r2 and r1 * r2 != 0 and max(abs(a), abs(b), abs(c)) <= 200:
            sum_roots = Fraction(-b, a)
            product_roots = Fraction(c, a)
            def frac(r):
                return str(r.numerator) if r.denominator == 1 else f"{r.numerator}/{r.denominator}"
            return (a, b, c, f"Sum of roots = {frac(sum_roots)} ≈ {float(sum_roots):.3f}; "
                             f"product of roots = {frac(product_roots)} ≈ {float(product_roots):.3f}")


def make_no_real():
    while True:
        a = random.choice([-6, -5, -4, -3, -2, -1, 1, 2, 3, 4, 5, 6])
        b = random.randint(-12, 12)
        c = random.randint(-20, 20)
        delta = b*b - 4*a*c
        if delta < 0 and max(abs(a), abs(b), abs(c)) <= 200:
            return a, b, c


rows = []
for _ in range(2):
    rows.append(make_viete())
for _ in range(2):
    rows.append((*make_no_real(), None))

while True:
    a = random.randint(1, 6)
    r = random.randint(-8, 8)
    b = -2*a*r
    c = a*r*r
    if r != 0 and max(abs(a), abs(b), abs(c)) <= 200:
        rows.append((a, b, c, roots_text(a, b, c)))
        break

# Incomplete coefficient set: ax² + bx = 0
while True:
    a = random.randint(1, 12)
    b = random.randint(-30, 30)
    if b:
        rows.append((a, b, 0, roots_text(a, b, 0)))
        break

# Incomplete coefficient set: ax² + c = 0
while True:
    a = random.randint(1, 12)
    square = random.choice([1, 4, 9, 16, 25, 36, 49, 64])
    c = -a*square
    if abs(c) <= 200:
        rows.append((a, 0, c, roots_text(a, 0, c)))
        break

for _ in range(3):
    a, b, c = random_integer_roots()
    rows.append((a, b, c, roots_text(a, b, c)))

random.shuffle(rows)

# Viete rows must have their solution text instead of root text
for i, row in enumerate(rows):
    a, b, c = row[:3]
    if len(row) == 4 and row[3] is not None:
        solution = row[3]
    else:
        solution = roots_text(a, b, c)

exercises = [equation(a, b, c) for a, b, c, *_ in rows]
solutions = []
for a, b, c, *extra in rows:
    solutions.append(extra[0] if extra and extra[0] is not None else roots_text(a, b, c))

styles = getSampleStyleSheet()
title_style = ParagraphStyle("TitleCentered", parent=styles["Title"], alignment=TA_CENTER, fontSize=18, leading=22)
number_style = ParagraphStyle("Number", parent=styles["Heading2"], alignment=TA_CENTER, fontSize=13, leading=16)
equation_style = ParagraphStyle("Equation", parent=styles["Heading2"], alignment=TA_CENTER, fontSize=15, leading=20)
body_style = ParagraphStyle("Body", parent=styles["BodyText"], fontSize=11, leading=16)


def make_pdf(path, title_text, intro_text, exercise_rows):
    doc = SimpleDocTemplate(str(path), pagesize=A4,
                            rightMargin=54, leftMargin=54,
                            topMargin=54, bottomMargin=54)
    story = [Paragraph(title_text, title_style), Spacer(1, 8),
             Paragraph(intro_text, body_style), Spacer(1, 14)]
    for number, row in enumerate(exercise_rows, 1):
        equation_text = row[0]
        story.append(Paragraph(str(number), number_style))
        story.append(Paragraph(equation_text, equation_style))
        if len(row) == 2:
            story.append(Paragraph(row[1], body_style))
        story.append(Spacer(1, 8))
    doc.build(story)

make_pdf(exercise_path, "Quadratic Equations",
         "Give exact values where possible and round decimal values to three decimal places.",
         [(text,) for text in exercises])
make_pdf(solution_path, "Quadratic Equations — Solutions",
         "Exact roots are shown where practical.",
         [(exercises[i], solutions[i]) for i in range(10)])

print(exercise_path)
print(solution_path)
