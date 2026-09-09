# ✈️ Airline Reservation System

A **JavaFX-based desktop Airline Reservation System** that simulates a real-world airline booking experience. The application allows users to log in, search for available flights, select seats through an interactive seat map, and generate a boarding pass.

The project is developed using **JavaFX** and follows the **Model-View-Controller (MVC)** architecture while demonstrating important **Object-Oriented Programming (OOP)** concepts.

---

## 📌 Overview

The Airline Reservation System is designed to simplify the flight booking process through an interactive desktop application.

Users can:

* 🔐 Log in to the system
* 🔎 Search for available flights
* ✈️ View flight details
* 💺 Select seats using a visual seat map
* 🎫 Complete a flight reservation
* 🪪 Generate a boarding pass

The project focuses on applying software engineering and OOP principles to a practical real-world problem.

---

## ✨ Features

### 🔐 User Authentication

* Secure login interface
* User-friendly authentication flow
* Validates user credentials before accessing the booking system

### 🔎 Flight Search

* Search for available flights
* View relevant flight information
* Select a suitable flight for booking

### 💺 Interactive Seat Selection

* Visual representation of the aircraft seating arrangement
* Allows users to select available seats
* Provides a simple and intuitive booking experience

### 🎫 Flight Reservation

* Select a flight and preferred seat
* Complete the reservation process
* Maintains the details required for the booking

### 🪪 Boarding Pass Generation

* Generates a boarding pass after successful booking
* Displays important passenger and flight information
* Provides a digital representation of the completed reservation

---

## 🏗️ Architecture

The application follows the **Model-View-Controller (MVC)** architecture.

```text
                    ┌─────────────────────┐
                    │        VIEW         │
                    │     JavaFX UI       │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     CONTROLLER      │
                    │  Handles user input │
                    │   & application flow│
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │        MODEL        │
                    │ Data & business     │
                    │      logic          │
                    └─────────────────────┘
```

### Model

Responsible for representing application data and implementing the required business logic.

### View

Provides the graphical user interface using JavaFX.

### Controller

Handles user interactions and connects the View with the Model.

This separation makes the application easier to maintain, understand, and extend.

---

## 🧠 OOP Concepts Demonstrated

The project demonstrates several fundamental Object-Oriented Programming concepts:

* **Encapsulation** – Bundling data and methods within classes
* **Inheritance** – Reusing and extending existing class functionality
* **Polymorphism** – Allowing objects to behave differently through common interfaces or parent classes
* **Abstraction** – Hiding implementation details and exposing only necessary functionality

The project also demonstrates concepts such as:

* Classes and Objects
* Constructors
* Methods
* Interfaces
* Association between objects
* Separation of responsibilities

---

## 🛠️ Technologies Used

| Technology | Purpose                           |
| ---------- | --------------------------------- |
| **Java**   | Core application development      |
| **JavaFX** | Graphical User Interface          |
| **MVC**    | Application architecture          |
| **OOP**    | Object-oriented design principles |
| **FXML**   | UI structure and layout           |

---

## 📂 Project Structure

```text
AirlineReservationSystem/
│
├── AirlineReservationSystem-main123/
│   ├── src/
│   │   ├── model/
│   │   ├── view/
│   │   ├── controller/
│   │   └── ...
│   │
│   └── ...
│
├── .idea/
│
└── README.md
```

> The exact package structure may vary depending on the IDE/project configuration.

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

* **JDK 17 or later**
* **JavaFX SDK**
* **IntelliJ IDEA / Eclipse / NetBeans**
* A system configured to run JavaFX applications

### 1. Clone the Repository

```bash
git clone https://github.com/sukrutha705/AirlineReservationSystem.git
```

### 2. Open the Project

Open the cloned project in your preferred Java IDE.

For IntelliJ IDEA:

```text
File → Open → AirlineReservationSystem
```

### 3. Configure JavaFX

Add the JavaFX SDK to your project and configure the required VM options.

Example:

```text
--module-path "PATH_TO_JAVAFX/lib"
--add-modules javafx.controls,javafx.fxml
```

Replace `PATH_TO_JAVAFX` with the location of your JavaFX SDK.

### 4. Run the Application

Run the application's main Java class from your IDE.

---

## 🔄 Application Flow

```text
        ┌───────────────┐
        │     Login     │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │ Flight Search │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │ Select Flight │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │ Select Seat   │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │    Booking    │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │ Boarding Pass │
        └───────────────┘
```

---

## 🎯 Project Objectives

The main objectives of this project are:

1. To develop a functional airline reservation application.
2. To provide an interactive desktop-based booking experience.
3. To implement flight search and seat selection functionality.
4. To generate a boarding pass after successful booking.
5. To understand and implement the **MVC architecture**.
6. To apply fundamental **OOP principles** in a real-world application.
7. To gain practical experience in developing JavaFX applications.

---

## 📚 Learning Outcomes

Through this project, the following concepts can be explored:

* Java application development
* JavaFX GUI development
* MVC architecture
* Object-oriented programming
* Event-driven programming
* User interface design
* Application flow and state management
* Structuring a larger Java project

---

## 🔮 Future Enhancements

The system can be further extended with:

* 💳 Online payment integration
* 📧 Email confirmation for bookings
* 🧾 PDF ticket generation
* 👤 User registration and profile management
* 🛫 Real-time flight status
* 🔄 Booking cancellation and modification
* 🗄️ Database integration
* 🔑 Password encryption
* 📱 Responsive/web-based version
* 👨‍💼 Admin dashboard for managing flights and reservations

---

## 👩‍💻 Author

**Sukrutha K**

GitHub: [@sukrutha705](https://github.com/sukrutha705)

---

## 📄 License

This project is intended for **educational and academic purposes**.

---

⭐ If you found this project useful, consider giving the repository a star!
