package ticketbooking;

public class Shedule {
	private int s_id;
	private int bus_id;
	private String date;
	private String source;
	private String destination;
	
	Shedule(int bus_id,String date,String source,String destination){
		this.bus_id = bus_id;
		this.date = date;
		this.source = source;
		this.destination = destination;
	}
	
	public int getSId() {
		return s_id;
	}
	public void setSID(int s_id) {
		this.s_id=s_id;
	}
	public int getBusId() {
		return bus_id;
	}
	public String StgetDate() {
		return date;
	}
	public String getSource() {
		return source;
	}
	public String getDestination() {
		return destination;
	}
}
