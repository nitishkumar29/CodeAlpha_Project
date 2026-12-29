# 🏨 Hotel Reservation System

A simple **Hotel Reservation System built using Java** as part of the CodeAlpha Internship. This is a console-based application that allows users to view rooms, check availability, book rooms, view booking details, and cancel reservations.

## 📌 Features

- **View All Rooms:** Display room numbers, room types, and availability.
- **Search Available Rooms:** Show only rooms that are currently available.
- **Book a Room:** Book an available room by entering the room number and customer name.
- **Automatic Booking ID:** Generate a unique booking ID for each new reservation.
- **View Booking Details:** Display customer names, room numbers, and booking IDs for active reservations.
- **Cancel Reservation:** Cancel a booking using either the room number or booking ID.
- **Input Validation:** Handle invalid menu choices, non-numeric inputs, invalid room numbers, and blank customer names.
- **Console-Based Interface:** Simple menu-driven interaction for users.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Input Handling:** `Scanner`
- **Data Storage:** Arrays
- **Control Structures:** Loops, conditional statements, and switch statements
- **Concepts:** Methods, static variables, input validation, and basic exception-related handling

## ⚙️ Requirements

- Java Development Kit (JDK 21 recommended)
- Any Java-compatible IDE, such as Visual Studio Code, IntelliJ IDEA, or Eclipse
- Terminal or command prompt

## 🚀 How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/nitishkumar29/CodeAlpha_Project.git
```

### 2. Open the Project Folder

```bash
cd "CodeAlpha_Project/Task_2_Hotel Reservation System"
```

### 3. Compile the Java File

```bash
javac Hotel_Reservation_System.java
```

### 4. Run the Application

```bash
java Hotel_Reservation_System
```

**Note:** Ensure that the Java filename matches the public class name.

## 📋 How to Use

After running the program, select an option from the main menu:

1. View All Rooms
2. Search Available Rooms
3. Book a Room
4. View Booking Details
5. Cancel Reservation
6. Exit

Follow the on-screen instructions to perform the required operation.

## 🖥️ Sample Output

Booking room 102 and then viewing the booking (menu trimmed):

```text
Enter your choice: 3

Enter Room Number to book: 102
Enter Your Name :Rahul

--------------------------------
Room booked successfully!
Booking ID: 1001
Room Number :102
Room Type :Deluxe
Customer Name: Rahul

Enter your choice: 4
--------------------------------
Booking ID: 1001
Room Number :102 | Type :Deluxe
Customer Name: Rahul
```

## 🧪 Input Validation

The application includes validation for common user input errors, such as:

- Entering text instead of a number in numeric input fields.
- Selecting an invalid menu option.
- Entering a room number that does not exist.
- Attempting to book an already-booked room.
- Entering a blank customer name.
- Providing an invalid or inactive booking ID when cancelling a reservation.

## ⚠️ Current Limitations

- Room and booking data are stored in arrays.
- Booking information is not saved permanently; it is lost when the application terminates.
- The current version does not use a database.
- Persistent file storage and a full object-oriented redesign can be added in future versions.
- Explicit exception handling and end-of-input handling can be improved further.

## 🔮 Future Improvements

- Implement Object-Oriented Programming (OOP) using classes such as `Room`, `Customer`, and `Reservation`.
- Add file handling to save and load booking records.
- Improve exception handling and input validation.
- Add room pricing and total bill calculation.
- Introduce check-in and check-out functionality.
- Add a database for persistent storage.

## 👨‍💻 Project Information

- **Project:** Hotel Reservation System
- **Language:** Java
- **Program Type:** Console-Based Application
- **Organization:** CodeAlpha Internship

## 📄 License

This project was developed for learning and internship purposes.
