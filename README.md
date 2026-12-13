# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a simple console-based Student Management System written in Java. It consists of three classes: `Student`, `Course`, and `Main`. The main goal of the program is to store student records, track their GPA and earned credits, group students into a course, and compute basic statistics such as average GPA, honors count, and total credits.

The project brings together core Java concepts including data types, conditionals, `for` loops, arrays of objects, encapsulation with `private` fields and getters/setters, and class composition.

## B. Class Descriptions

### `Student`
The `Student` class represents a single student.
- **Private Fields:** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** `Student(String name, String id, String major)` sets the basic info and initializes `gpa` to `0.0` and `credits` to `0`.
- **Methods:**
  - Getters and setters for all fields (with basic validation so GPA stays between `0.0` and `4.0` and credits cannot be negative).
  - `addCredits(int c)` adds positive credit values to the student's total.
  - `updateGPA(double newGPA)` updates the student's GPA if it is within the valid range.
  - `isHonors()` returns `true` if `gpa >= 3.5`.
  - `toString()` returns a formatted string with all student details.

### `Course`
The `Course` class models an academic course and demonstrates **composition** by holding a `Student[]` array as a private field (`Course` has-a collection of `Student` objects).
- **Private Fields:** `courseName`, `instructor`, `students[]`.
- **Constructor:** `Course(String courseName, String instructor, int size)` initializes the course details and allocates the `students` array with the given size.
- **Methods:**
  - `addStudent(Student s, int index)` inserts a `Student` at a specific index after checking for `null` and array bounds.
  - `courseAverageGPA()` loops through non-null entries in `students[]` and returns the average GPA.
  - `highestCreditStudent()` finds and returns the `Student` with the highest number of credits.
  - `toString()` returns a summary showing the course name, instructor, and enrollment count.

### `Main`
The `Main` class creates five `Student` objects, updates their GPAs and credits, adds them to a `Course` object, and runs three static helper methods (`getTopStudent`, `countHonors`, and `totalCredits`) on the student array.

## C. Instructions to Compile and Run

Navigate to the `src` directory and run:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

![Program Output](docs/screenshots/Output.png)

## E. Reflection

Working on this assignment helped me understand how classes and objects interact in Java, especially how composition works when one class (`Course`) stores an array of another class (`Student`). Writing the static array-processing methods in `Main` also reinforced how to safely iterate through object arrays while checking for `null` values and array bounds.

The main challenge was making sure invalid inputs—like out-of-bounds indices, negative credits, or a GPA outside 0.0–4.0—are handled cleanly without crashing the program. Using `private` fields with getters, setters, and validation methods showed why encapsulation is useful: it keeps the data consistent in one place and prevents other classes from accidentally putting an object into an invalid state.
