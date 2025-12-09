package ticketbooking;

public class Bus {
	private int bus_id;
	private String bus_number;
	private String type;
	private int total_seats;
	private String company;
	Bus(String bus_number,String type,int total_seats,String company){
		
		this.bus_number=bus_number;
		this.type=type;
		this.total_seats=total_seats;
		this.company = company;
	}
	
	public int getBusId() {
		return bus_id;
	}
	public void setBusId(int bus_id) {
		this.bus_id=bus_id;
	}
	public String getBusNumber() {
		return bus_number;
	}
	public String getBusType() {
		return type;
	}
	public int getTotalSeats() {
		return total_seats;
	}
	public String getCompany() {
		return company;
	}
	public String toString() {
		return bus_number+","+type+","+total_seats+","+company;
	}
}
