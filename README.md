# Assignment 1: Student Management System

## Project Overview
A console Java program that manages students and a course. It applies data types, conditions, loops, arrays, classes, encapsulation, abstraction and composition.

- `Student` stores and validates one student's data.
- `Course` holds an array of students and calculates course statistics.
- `Main` creates the objects, processes the array and prints the results.

## Class Descriptions

### Student
- **Fields (private):** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** takes name, id and major; sets `gpa = 0.0` and `credits = 0`.
- **Methods:** getters and setters, `addCredits`, `updateGPA`, `isHonors` (GPA >= 3.5), `toString`.
- Invalid data (empty text, GPA outside the assumed 0.0-4.0 scale, negative credits) throws `IllegalArgumentException`.

### Course
- **Fields (private):** `courseName`, `instructor`, `students[]`.
- **Constructor:** takes course name, instructor and array size.
- **Methods:** `addStudent`, `courseAverageGPA`, `highestCreditStudent`, `toString`. Empty array slots are skipped in calculations.
- **Composition:** a `Course` has an array of `Student` objects. It owns the array and exposes only a copy of it. The students are created outside and can exist without the course.

## Compile and Run
```bash
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.jpg)

## Reflection
This project helped me practise designing classes and connecting them through composition. Private fields with validating setters keep objects in a correct state, because invalid values are rejected in one place. Splitting the program into `Student`, `Course` and `Main` also makes the code easier to read and change.

The parts that needed the most care were handling empty array slots and invalid indexes, so that calculations do not crash or divide by zero.
