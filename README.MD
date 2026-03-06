# Student Record Manager

## Project Description

Student Record Manager is a console-based Java application that allows users to manage a list of student records. The program demonstrates Object-Oriented Programming (OOP), data structures, recursion, and input validation. Users can add, remove, search, display, sort, and analyze student data.

## Features Implemented

* Add a new student
* Remove a student by ID
* Search for a student by ID
* Display all students
* Sort students by GPA (highest to lowest)
* Count students above a GPA threshold (recursive method)

## Data Structure

Student records are stored using an **ArrayList**, which allows dynamic resizing and easy iteration when managing records.

## Recursion

The program uses recursion in the method `countAboveGpaHelper()` to count the number of students whose GPA is above a specified threshold. The recursive method processes one student at a time and stops when the index reaches the end of the list (base case).

## How to Run the Program

1. Compile the Java files:

```
javac *.java
```

2. Run the program:

```
java Main
```

3. Follow the menu prompts to manage student records.
