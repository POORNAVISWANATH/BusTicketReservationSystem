package ticketbooking;
import java.util.*;

public class BusBooking {
	public static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Welcome to Bus Reservation Platform");
		while(true) {
			System.out.println("1. Admin Login");
			System.out.println("2. User Login");
			System.out.println("3. User signUp ");
			System.out.println("4. Exit");
			System.out.println("=========================");
			System.out.println("Please select the Option!!");
			int option = Integer.parseInt(sc.nextLine());
			
			switch(option) {
			case 1:
				adminLogin();
				break;
			case 2:
				userLogin();
				break;
			case 3:
				userSignUp();
				break;
			case 4:
				System.out.println("Thank you!! Please visit Latter");
				return;
			default:
				System.out.println("Invalid Key!!!!!");
				
			}
		}
		
	}
	
	
	
	private static void userSignUp() {
		System.out.println("Enter your name: ");
		String name = sc.nextLine();
		System.out.println("Enter your email address: ");
		String email = sc.nextLine();
		System.out.println("Enter your strong password");
		String password =sc.nextLine();
		System.out.println("Enter your Phone Number");
		String phone = sc.nextLine();
		
		users user = new users(-1,name,email,password,phone);
		userDAO userDB = new userDAO();
		userDB.createNewUser(user);
	}
	
	
	
	private static void userLogin() {
		System.out.println("Enter the emil Id");
		String email = sc.nextLine();
		System.out.println("Enter the password");
		String password = sc.nextLine();
		userDAO userDB = new userDAO();
		if(userDB.checkUser(email,password)) {
			System.out.println("Login Succesfull");
			
			userOperations(email,password);
			
		}
		else {
			System.out.println("Invalid email or Password");
		}
		
	}
	
	private static void userOperations(String email,String password) {
		UserServices us = new UserServices(email,password);
		while(true)
		{
		    System.out.println("1. Search Bus");
		    System.out.println("2. Book Ticket");
		    System.out.println("3. Cancel Ticket");
		    System.out.println("4. View Bookings");
		    System.out.println("5.Exit");
		    System.out.println("Select one Option: ");
		    int num = Integer.parseInt(sc.nextLine());
		    switch(num) {
			case 1:
				us.searchBus();
				break;
			case 2:
				us.bookTicket();
				break;
			case 3:
				us.cancelTicket();
				break;
			case 4:
				 us.viewMyBookings();
				break;
			case 5:
				System.out.println("Thank you for using!!!");
				return;
			default:
				System.out.println("Invalid Key!!!!!");
				
			}
		}
	}
	
	
	private static void adminLogin() {
		AdminDAO adminDb = new AdminDAO();
		System.out.println("Enter you username :");
		String uname = sc.nextLine();
		System.out.println("Enter your Password: ");
		String pass = sc.nextLine();
		if(adminDb.checkConnection(uname, pass)) {
			System.out.println("Welcome "+uname);
			AdminServices as = new AdminServices();
			while (true) {
	            System.out.println("------ Admin Menu ------");
	            System.out.println("1. Add Bus");
	            System.out.println("2. Add Schedule");
	            System.out.println("3. View Bookings");
	            System.out.println("4. Logout");

	            System.out.print("Enter choice: ");
	            int ch = Integer.parseInt(sc.nextLine());

	            switch (ch) {
	                case 1:
	                    as.addBus();
	                    break;

	                case 2:
	                    as.addSchedule();
	                    break;

	                case 3:
	                	
	                    as.viewBookingsBySchedule();
	                    break;

	                case 4:
	                    return;

	                default:
	                    System.out.println("Invalid choice.");
	            }
	        }
		}
		else {
			System.out.println("Invalid Username or Password");
		}
		
	}

}
