# Abstract Shapes Exercise 01

## Description

This exercise introduces object-oriented programming concepts including 
abstraction, inheritance, and polymorphism through geometric shapes. 
Students will learn to create abstract base classes and implement concrete subclasses.

**Important**: This repository intentionally contains only stubs and TODOs. Students must implement the logic.

## Learning Objectives

- Understand abstract classes and abstract methods
- Implement inheritance with concrete subclasses
- Practice encapsulation with private fields
- Use polymorphism to work with collections of objects
- Validate constructor parameters

## Step-by-Step Plan

### Step 1: Implement Constructor Validation

In both `Circle` and `Rectangle` constructors:
- Validate that dimensions are positive (greater than 0)
- Throw `IllegalArgumentException` with a descriptive message if validation fails
- Example: `throw new IllegalArgumentException("Radius must be positive");`

### Step 2: Implement Area and Perimeter Methods

**In `Circle`:**
- Implement `area()`: use the formula `π * radius²` (Math.PI * radius * radius)
- Implement `perimeter()`: use the formula `2 * π * radius` (2 * Math.PI * radius)

**In `Rectangle`:**
- Implement `area()`: use the formula `width * height`
- Implement `perimeter()`: use the formula `2 * (width + height)`

### Step 3: Create a Polymorphic List in Demo

In the `Demo.main()` method:
- Create a `List<Shape>` (use `ArrayList<Shape>` or `List.of()`)
- Add multiple instances of `Circle` and `Rectangle` to the list
- Iterate through the list and compute the total area using polymorphism
- Iterate through the list and compute the total perimeter using polymorphism
- **Important**: Use polymorphism - do NOT use `instanceof` checks

### Step 4: Ensure Encapsulation

- Ensure all fields remain `private`
- Do not add public mutable state (no public setters unless necessary)
- Access fields only within the same class

### Step 5: (Optional) Add Output

Once all implementations are complete:
- Add print statements in `Demo.main()` to display the computed totals
- Verify that the calculations work correctly with different shapes

## Building the Project

To compile the project (without running tests):

```bash
mvn -q -DskipTests package
```

To compile and run tests (if tests are added):

```bash
mvn test
```

## Grading

Grading is performed automatically using CodeRabbit.yaml, which enforces structural rules:

- Abstract base class exists with abstract methods
- Concrete classes properly extend the abstract base class
- Fields are private (encapsulation)
- No `instanceof` checks are used (polymorphism)
- Constructor signatures are correct
- Methods are properly implemented (not throwing UnsupportedOperationException)
- Package structure is correct
- No public mutable fields

**Note**: CodeRabbit.yaml checks for structural correctness and coding standards. 
It does NOT provide the solution or verify numeric correctness of calculations.

## Project Structure

```
src/main/java/nl/blitz/oop/shapes/
├── Shape.java      (abstract base class)
├── Circle.java     (concrete subclass)
├── Rectangle.java  (concrete subclass)
└── Demo.java       (polymorphism demonstration)

