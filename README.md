🚌 Bus Ticket Booking System (Console-Based Java Project)

A complete console-based Bus Ticket Reservation System built using Core Java and MySQL (JDBC).
This project includes both User and Admin modules, with features such as seat booking, schedule management, and viewing ticket details.

🚀 Features
👤 User Features

Register & login

Search available buses

View schedules by route & date

Seat layout display (Booked = X)

Book multiple seats

Prevent duplicate or already-booked seats

View user bookings

Cancel booked tickets

🛠 Admin Features

Add buses (Bus number, type, company, total seats)

Add schedules (date, route, bus ID)

View all bookings for a specific schedule

Manage database entries through DAO layer

🧩 Project Structure
Main Classes

BusBooking.java → Main menu + Application entry point

UserServices.java → All user operations

AdminServices.java → All admin operations

Model Classes

Bus.java

Shedule.java

Ticket.java

TicketView.java

users.java

DAO Layer (Database Access)

busDAO.java

scheduleDAO.java

userDAO.java

ticketDAO.java

BookingDAO.java

AdminDAO.java

Database Connection

DataBaseConnection.java → MySQL connection setup

🏗️ Database Tables

users

bus

schedule

ticket

Each module operates through DAO classes to ensure clean separation of logic.

▶️ How to Run

Install Java and MySQL

Create the database and tables

Update MySQL credentials in:

DataBaseConnection.java


Run:

BusBooking.java


Choose Admin or User mode from console menu.

📌 Highlights

Clean OOP design

Layered architecture (UI → Services → DAO → DB)

Robust seat booking validation

Fully interactive console UI
