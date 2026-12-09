# Student Performance Management System

A console-based Java application developed as a collaborative university project for Computer Programming I at Riyadh Elm University.

## Overview

The Student Performance Management System is designed to store and process the academic records of multiple students.

The application collects student IDs, names, and marks in three subjects, calculates individual averages, assigns grades, evaluates pass/fail status, and generates a class performance report.

It also allows users to search for a student using their ID.

## Features

- Store and process multiple student records
- Enter student IDs and names
- Record marks in three subjects
- Calculate individual average marks
- Automatically assign academic grades
- Evaluate student pass/fail status
- Display a structured student performance report
- Calculate the overall class average
- Identify the highest-performing student
- Display the number of passed and failed students
- Search for a student by ID

## Grading System

Grades are assigned according to the student's average marks.

| Average Marks | Grade |
|---|---|
| 90 and above | A |
| 80 and above | B |
| 70 and above | C |
| 60 and above | D |
| 50 and above | E |
| Below 50 | F |

### Pass/Fail Criteria

A student passes only when:

- Every subject mark is at least 50
- The overall average is at least 50

If either condition is not met, the student is classified as failed.

## Technologies & Concepts

**Language:** Java

**Concepts Implemented:**
- Scanner class and user input
- Arrays and 2D arrays
- For loops and nested loops
- String manipulation
- Character operations
- Switch statements
- Type casting
- Conditional statements
- Logical operators
- Math library methods
- Formatted console output

## How It Works

1. The user enters the number of students.
2. The application collects each student's ID, name, and marks in three subjects.
3. Student data is stored in arrays.
4. The program calculates and rounds each student's average to two decimal places.
5. A switch statement assigns the appropriate grade.
6. Pass/fail status is determined using subject marks and the overall average.
7. The application generates a student performance report and class summary.
8. The user can search for a student by entering their ID.

## Sample Output

The application generates a console report containing:

- Student ID
- Student name
- Average marks
- Assigned grade
- Class average
- Highest-performing student
- Number of passed and failed students

It also displays the student's name and grade when a matching ID is found.

## How to Run

1. Clone or download this repository.
2. Open the Java source file in IntelliJ IDEA or another Java IDE.
3. Ensure the public class name matches the Java filename.
4. Compile and run the program.
5. Enter the required student information when prompted.

## Learning Outcomes

This project provided practical experience in applying fundamental Java programming concepts to an academic performance management problem.

It strengthened understanding of arrays, loops, nested loops, String manipulation, type casting, conditional logic, mathematical calculations, and formatted output.

## Project Information

- **Course:** Computer Programming I
- **Course Code:** CS-1202
- **Institution:** Riyadh Elm University
- **Project Type:** Collaborative Academic Project

## Future Improvements

- Input validation for student marks and IDs
- Persistent storage using a database
- Graphical user interface
- Student record editing and deletion
- Exportable performance reports

