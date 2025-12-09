package ticketbooking;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class UserServices {
	private userDAO userDb = new userDAO();
	private busDAO busDb = new busDAO();
    private scheduleDAO scheduleDb = new scheduleDAO();
    private ticketDAO ticketDb = new ticketDAO();
    Scanner sc = new Scanner(System.in);
    users user = null;
	UserServices(String email,String pass){
		user = userDb.getUser(email,pass);
	}
	
	public boolean searchBus() {
        System.out.println("Enter the source");
        String from = sc.nextLine();
        System.out.println("Enter the destination");
        String to = sc.nextLine();
        System.out.println("Enter the date for searching: (yyyy-MM-DD)");
        String date = sc.nextLine();
        ResultSet rs = busDb.viewBuses(from,to,date);
        
        boolean found = false;
        System.out.println("\n--- Available Buses ---");
        try {
			while (rs.next()) {
			    found = true;

			    System.out.println("Schedule ID     : " + rs.getInt("schedule_id"));
			    System.out.println("Bus Name        : " + rs.getString("company"));
			    System.out.println("Bus Type        : " + rs.getString("bus_type"));
			    System.out.println("From            : " + rs.getString("from_city"));
			    System.out.println("To              : " + rs.getString("to_city"));
			    System.out.println("Date            : " + rs.getString("travel_date"));
			    int totalseats = rs.getInt("total_seats");
			    int bookedSeats = scheduleDb.getBookedSeatsCount(rs.getInt("schedule_id"));
			    System.out.println("Available Seats : " + (totalseats-bookedSeats));
			    System.out.println("---------------------------------------------");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(NullPointerException e) {
			System.out.println(e);
		}

        if (!found) {
            System.out.println("No buses found for your search.");
            
        }
        return found;
    }

    public void bookTicket() {
        if(!searchBus()) {
        	return;
        }
        System.out.println();
        System.out.println("Enter the shedule ID to be Booked: ");
        int s_id = Integer.parseInt(sc.nextLine());
        Shedule shedule = scheduleDb.getShedule(s_id);
        if (shedule == null) {
            System.out.println("Invalid Schedule ID!");
            return;
        }
        Bus bus = busDb.getBus(shedule.getBusId());
        LinkedList<Integer> li = ticketDb.getBookedseats(s_id);
        System.out.println("Available seats");
        System.out.println();
        
        
        
        for(int i=1;i<=bus.getTotalSeats();i++) {
        	if(li.contains(i))
        		System.out.print("X  ");
        	else
        		System.out.print(i+"  ");
        	if(i%2==0) {
        		System.out.print("   ");
        	}
        	if(i%4==0) {
        		System.out.println();
        	}
        }
        
        System.out.println("Please enter the number of seats to be booked");
        int num = Integer.parseInt(sc.nextLine());
        if(num>(bus.getTotalSeats()-scheduleDb.getBookedSeatsCount(shedule.getSId()))) {
        	System.out.println("seats not Available");
        }
        else {
        	System.out.println("Enter the seats");
        	List<Integer> seats = new ArrayList<>();
        	for(int i=0;i<num;i++) {
        		System.out.println("Enter the seat "+(i+1));
        		int seat = Integer.parseInt(sc.nextLine());
        		
        		if (seat < 1 || seat > bus.getTotalSeats()) {
        		    System.out.println("Invalid seat number");
        		    i--; continue;
        		}
        		if (li.contains(seat)) {
        		    System.out.println("Seat already booked");
        		    i--; continue;
        		}
        		if (seats.contains(seat)) {
        		    System.out.println("Duplicate seat");
        		    i--; continue;
        		}
        		seats.add(seat);
        	}
        	ticketDb.bookTicket(shedule.getSId(),user.getuserId(),seats);
        	System.out.println("Your seats are booked. Thank You");
        }
    }

    public void cancelTicket() {
        System.out.println("Enter your Ticket Id for Cancelation:");
        int t_id = Integer.parseInt(sc.nextLine());
        ticketDb.cancelTicket(t_id);
        System.out.println("Your ticket is successfully canceled!!");
    }

    public void viewMyBookings() {
    	ResultSet rs = ticketDb.viewUserTickets(user.getuserId());

        try {
            System.out.println("\n--- Your Bookings ---\n");

            while (rs.next()) {
                System.out.println("Ticket ID      : " + rs.getInt("ticket_id"));
                System.out.println("From           : " + rs.getString("from_city"));
                System.out.println("To             : " + rs.getString("to_city"));
                System.out.println("Travel Date    : " + rs.getString("travel_date"));
                System.out.println("Company        : " + rs.getString("company"));
                System.out.println("Booking Time   : " + rs.getString("booking_time"));
                System.out.println("------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
