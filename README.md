Student Management System (Console, Java)

This is a simple console-based Student Management System written in Java.
It simulates a teacher’s tool for managing students at SDU and stores all data in a text file "students.txt".

Project Description

The program allows a teacher to:

Log in to the system using a fixed login and password.

View all students stored in the system.

Add new students (current students or previously studied/graduated students).

Update student information by ID.

Search for a student by ID.

Delete a student by ID.

Sort students by name, surname, or GPA.

All data is stored in a file called "students.txt", so it remains saved even after the program is closed.

Instructions to Run

Install JDK 8 or higher.

Place all .java files in the same directory.

Open a terminal in that directory.

Compile the program using:
javac Project.java

Run the program using:
java Project

Select option 1 to sign in.

Use the following login information:
Login: unknown

Password: 111

After logging in, the teacher can manage students using the menu options.

Assumptions and Limitations

The system uses only one fixed teacher account; there is no registration or multiple users.

Data is stored in a simple text file, not in a database.

Names, surnames, and majors cannot contain spaces because the program splits data using spaces.

IDs for new students are generated using system time (System.currentTimeMillis), which may rarely repeat.

Entering incorrect data types (such as letters instead of numbers) may cause errors.

The program operates only through the console and supports a single user at a time.

Sorting, updating, and searching require that the file "students.txt" has valid formatting.
