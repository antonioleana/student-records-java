# Student Records Manager (Java)

A menu-driven Java program for my Java programming course (CMPR 112) that keeps track of students and their grades.

## What it does
- **R** – reads student records from `STUDENT_DATA.txt` into an `ArrayList`
- **A** – adds a new student
- **S** – searches for a student by ID and shows their information
- **D** – displays every student
- **X** – exits

## How it's built
- `Person` is the base class (name, birth date)
- `Student` extends `Person` and adds the student ID and scores
- `Exam3.java` has the menu and file reading
- `Input.java` has helper methods for reading and checking user input
- The `DEMO` files test each class on its own

The data file holds made-up sample students.

## Run it
```
javac *.java
java Exam3
```

Antonio Leana
