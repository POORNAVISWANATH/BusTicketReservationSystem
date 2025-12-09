

# Bus Ticket Booking System (Java Console Application)

A simple console-based Bus Ticket Reservation System built using **Java** and **MySQL (JDBC)**.
The project provides both **User** and **Admin** operations with clear modular structure using DAO and Service layers.

---

## Features

### User

* Register and login
* Search buses by route and date
* View schedules
* Display seat availability (booked seats shown as X)
* Book one or multiple seats
* Prevent booking invalid or duplicate seats
* View all booked tickets
* Cancel a ticket

### Admin

* Add buses
* Add schedules
* View bookings for a specific schedule
* Manage data using DAO classes

---

## Project Structure

**Main Files**

* `BusBooking.java` – Entry point
* `UserServices.java` – User operations
* `AdminServices.java` – Admin operations

**Models**

* `Bus.java`
* `Shedule.java`
* `Ticket.java`
* `TicketView.java`
* `users.java`

**DAO Layer**

* `busDAO.java`
* `scheduleDAO.java`
* `userDAO.java`
* `ticketDAO.java`
* `BookingDAO.java`
* `AdminDAO.java`

**Database**

* `DataBaseConnection.java`

---

## How to Run

1. Install Java & MySQL
2. Create required tables in MySQL
3. Update DB credentials in `DataBaseConnection.java`
4. Run `BusBooking.java`

---

If you want, I can also generate a **clean SQL script** or a **UML diagram** for your README.
