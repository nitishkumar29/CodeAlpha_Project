# Student Grade Tracker 📊

A console-based Student Grade Tracker developed using Java as part of my CodeAlpha Internship. This application accepts student names and scores, validates the scores, and generates a summary report containing each student's score and overall statistics.

## ✨ Features

- **Student Data Input:** Enter the number of students, their names, and their scores.
- **Score Validation:** Accepts scores only between 0 and 100 and prompts the user again if an invalid score is entered.
- **Student Summary Report:** Displays student names and their corresponding scores in a formatted console report.
- **Average Score:** Calculates the average score of all entered students.
- **Highest Score:** Finds the maximum score among all students.
- **Lowest Score:** Finds the minimum score among all students.
- **Formatted Console UI:** Uses headings, separators, and organized output for readability.

## 🛠️ Technologies Used

- **Java** — Core programming language.
- **Scanner Class** — Reads student names and scores from user input.
- **Arrays** — Stores student names and scores.
- **Methods** — Separates printing, average calculation, highest score, and lowest score into reusable methods.
- **Loops** — Uses `for` loops to process student data and a `while` loop for score validation.
- **Conditional Statements** — Validates scores and determines the highest and lowest scores.
- **Type Casting** — Converts the sum to `double` while calculating the average to preserve decimal values.

## 📚 Java Concepts Practiced

This project helped me practice:

1. Classes and the `main()` method.
2. Methods with parameters and return values.
3. One-dimensional arrays.
4. `Scanner` for console input.
5. `for` and `while` loops.
6. `if-else` conditional statements.
7. Input validation.
8. `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.
9. Basic calculations and type casting.
10. Formatted console output.

## ▶️ How to Run

### Prerequisites
- Java Development Kit (JDK) installed.
- VS Code with Java support, or another Java IDE.

### Steps

1. Clone or download this repository.
2. Open the `Task_1_Student Grade Tracker` folder.
3. Open a terminal in that folder.
4. Compile the Java file:

   ```bash
   javac Student_Grade_Tracker.java
   ```

5. Run the application:

   ```bash
   java Student_Grade_Tracker
   ```

6. Enter the number of students, followed by each student's name and score.

## 🖥️ Sample Output

```text
========================================
          STUDENT SUMMARY
========================================
Enter number of students:2

Enter student details...
Student 1
Name : Rahul
Score : 85

Student 2
Name : Priya
Score : 92

========================================
          SUMMARY REPORT
========================================

Student Name                 Score
----------------------------------------
Rahul                        85
Priya                        92

----------------------------------------
Average Score : 88.5
Highest Score : 92
Lowest Score : 85
========================================
```

## ⚠️ Current Limitations

- Student data is stored in arrays and is not saved permanently to a file or database.
- The application reports numerical scores but does not assign letter grades.
- It is designed for console interaction and does not include a graphical user interface.
- The number of students must be a positive integer for meaningful results.

## 👨‍💻 Author

**Nitish Kumar**

Developed as part of the CodeAlpha Internship to practice Java fundamentals and problem-solving.

## 📄 License

This project is available for learning and educational purposes.