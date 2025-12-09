package ticketbooking;

import java.util.List;
import java.util.Scanner;

public class AdminServices {

    Scanner sc = new Scanner(System.in);

    // Reuse DAO objects
    private busDAO busDao = new busDAO();
    private scheduleDAO scheduleDao = new scheduleDAO();
    private BookingDAO bookingDao = new BookingDAO();

    public void addBus() {
        System.out.print("Enter Bus Number: ");
        String busNum = sc.nextLine();

        System.out.print("Enter Bus Type (AC/Non-AC/Sleeper): ");
        String type = sc.nextLine();

        System.out.print("Enter Total Seats: ");
        int seats = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Company Name: ");
        String company = sc.nextLine();

        Bus bus = new Bus(busNum, type, seats, company);

        if (busDao.addBus(bus)) {
            System.out.println("\n✔ Bus Added Successfully!\n");
        } else {
            System.out.println("\n❌ Failed to Add Bus.\n");
        }
    }


    public void addSchedule() {

        System.out.print("Enter Bus ID: ");
        int busId = Integer.parseInt(sc.nextLine());

        Bus bus = busDao.getBus(busId);
        if (bus == null) {
            System.out.println("❌ Invalid Bus ID! Cannot add schedule.");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Source City: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination City: ");
        String destination = sc.nextLine();

        Shedule sh = new Shedule(busId, date, source, destination);

        if (scheduleDao.addSchedule(sh)) {
            System.out.println("\n✔ Schedule Added Successfully!\n");
        } else {
            System.out.println("\n❌ Failed to Add Schedule.\n");
        }
    }


    public void viewBookingsBySchedule() {

        System.out.print("Enter Schedule ID to view: ");
        int scheduleId = Integer.parseInt(sc.nextLine());

        if (!scheduleDao.exists(scheduleId)) {
            System.out.println("❌ Schedule does not exist!");
            return;
        }

        List<TicketView> list = bookingDao.getBookingsForSchedule(scheduleId);

        if (list.isEmpty()) {
            System.out.println("No bookings found for Schedule ID: " + scheduleId);
            return;
        }

        System.out.println("\n===== Bookings for Schedule ID: " + scheduleId + " =====\n");

        for (TicketView tv : list) {
            System.out.println("Ticket ID   : " + tv.getTicketId());
            System.out.println("User Name   : " + tv.getUserName());
            System.out.println("Phone       : " + tv.getPhone());
            System.out.println("Bus Company : " + tv.getBusCompany());
            System.out.println("Route       : " + tv.getFromCity() + " → " + tv.getToCity());
            System.out.println("Date        : " + tv.getTravelDate());
            System.out.println("Seat No     : " + tv.getSeatNo());
            System.out.println("Booked At   : " + tv.getBookingTime());
            System.out.println("-------------------------------------");
        }
    }
}
