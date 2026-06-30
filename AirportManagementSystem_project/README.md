# Airport Management System - Java Swing

A modern Java Swing desktop application for managing airport flights, passengers, and ticket bookings. This version is designed as a GitHub portfolio project with a dashboard-style interface, statistics cards, quick actions, sample records, and file-based data storage.

## Features

- Modern dashboard UI with sidebar navigation
- Statistics cards for flights, passengers, booked tickets, and cancelled tickets
- Recent bookings table populated from saved ticket records
- Flight management: add, search, update, and delete flights
- Passenger management: add, search, update, and delete passengers
- Ticket management: book and cancel tickets
- Input validation and duplicate prevention
- Persistent storage using text files
- Clean Java OOP structure

## Technologies Used

- Java
- Java Swing
- Object-Oriented Programming
- File Handling

## How to Run

Open the project folder in VS Code or NetBeans.

From the project folder, run:

```bash
cd src
javac --release 8 airportmanagementsystem\*.java
java airportmanagementsystem.AirportManagementSystem
```

## Sample Data

The project includes sample data inside the `data` folder:

- `flights.txt`
- `passengers.txt`
- `tickets.txt`

These records are loaded automatically when the application starts.

## Project Structure

```text
AirportManagementSystem_Final_ExactUI
├── data
│   ├── flights.txt
│   ├── passengers.txt
│   └── tickets.txt
├── docs
│   └── PROJECT_REPORT.md
├── screenshots
├── src
│   └── airportmanagementsystem
│       ├── AirportManagementSystem.java
│       ├── MainMenu.java
│       ├── Flight.java
│       ├── FlightManager.java
│       ├── Passenger.java
│       ├── PassengerManager.java
│       ├── Ticket.java
│       ├── TicketManager.java
│       └── DataFile.java
├── .gitignore
├── LICENSE
└── README.md
```

## Note

This is a student portfolio project created to demonstrate Java Swing, OOP, file handling, and GUI-based application development.
