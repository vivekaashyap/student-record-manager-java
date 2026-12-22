# Student Record Manager

A Java console app for managing student records in a local text file.

## Features

- Add students, list all records, or find a student by ID.
- Update a student's name, age, course and CGPA, or delete the record by ID.
- Load records at startup and save edits to disk.

## Tech stack

Plain Java with `Scanner` for console input, `ArrayList` for records and `java.io` for file storage.

## Project structure

```text
README.md               Setup and usage guide
.vscode/settings.json   JVM settings for the VS Code Java language server
src/
  Main.java             Runs the menu and prompts for input
  Student.java          Stores student fields and defines validation rules
  StudentManager.java   Manages records and reads and writes the data file
  students.txt          Saved student records
  .gitignore            Excludes compiled classes and local build folders
```

## Getting started

Install Git and a JDK with `javac` and `java` on your PATH. The commands below work with JDK 21.

```sh
git clone https://github.com/vivekaashyap/student-record-manager-java.git
cd student-record-manager-java/src
javac Main.java Student.java StudentManager.java
java Main
```

## Usage

Choose a menu number and follow the prompts. This search excerpt shows the full menu and the result for student 101.

```text
===== STUDENT MANAGEMENT SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter choice: 3
Enter Student ID: 101
ID: 101, Name: Wei, Age: 21, Course: AIML, CGPA: 8.0
```

## Data storage

Each line in `students.txt` holds five comma-separated fields in the order `id,name,age,course,cgpa`, with no header. The app reads and writes in the current working directory. With the commands above, that file is `src/students.txt`. The first save creates it if needed.

When a row is malformed, the app prints its line number and continues loading. On the next save, it writes skipped rows at the end of the file with their original text.

## Input validation rules

- **ID** must be a positive integer. Add checks for duplicates and Update checks that the ID exists before asking for details.
- **Age** must be an integer from 1 to 120. **CGPA** must be a number from 0 to 10. Both ranges include their endpoints.
- **Name and course** must contain text after trimming and cannot contain commas.
- Invalid input prompts another attempt. A duplicate Add or missing Update returns to the menu.

## Known limitations

ID lookups scan the list. Each save rewrites the entire file, so simultaneous sessions can overwrite each other's edits.

## Future improvements

Possible additions, not yet implemented, include search by name and a backup of the previous data file.

## Author

[@vivekaashyap](https://github.com/vivekaashyap)
