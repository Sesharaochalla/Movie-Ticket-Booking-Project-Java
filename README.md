******🎬 Movie Ticket Booking System (Java)******
A simple yet robust console-based Movie Ticket Booking System implemented in Java.
This project demonstrates concepts like OOP, multithreading, exception handling, and payment processing abstraction.

**🚀 Features**

🎞 Movie Management

View available movies

Show movie details (title, genre, seats, etc.)

**🎟 Ticket Booking System**

Book tickets for available movies

Thread-safe booking using multithreading

Prevents overbooking

**💳 Payment Processing (OOP Design)**

Abstract payment processor

Card Payment example implementation

Easily extendable for more payment methods

⚠️ Exception Handling

Custom BookingException for invalid operations

**💾 Data Storage**

Simple DataStore to manage movie and booking data

📂 Project Structure
|-- AbstractPaymentProcessor.java
|-- Booking.java
|-- BookingException.java
|-- BookingOperations.java
|-- BookingSystem.java
|-- BookingThread.java
|-- CardPaymentProcessor.java
|-- DataStore.java
|-- Main.java
|-- Movie.java

**🛠 Technologies Used**

Java 8+

Object-Oriented Programming

Threads & Synchronization

Custom Exceptions

**▶️ How to Run the Project**

Clone the repository

git clone https://github.com/Sesharaochalla/Movie-Ticket-Booking-Project-Java.git


Navigate into the project

cd Movie-Ticket-Booking-Project-Java


Compile all Java files

javac *.java


Run the application

java Main

**📘 Example Output**
Available Movies:
1. Avatar (Seats: 50)
2. Inception (Seats: 40)

Enter movie ID to book:
Enter number of tickets:
Payment Successful!
Booking Confirmed 
