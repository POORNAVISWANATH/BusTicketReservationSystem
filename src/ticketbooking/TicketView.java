package ticketbooking;

public class TicketView {
	private int ticketId;
    private String userName;
    private String phone;
    private String busCompany;
    private String fromCity;
    private String toCity;
    private String travelDate;
    private int seatNo;
    private String bookingTime;

    public TicketView(int ticketId, String userName, String phone, String busCompany,
                      String fromCity, String toCity, String travelDate,
                      int seatNo, String bookingTime) {
        this.ticketId = ticketId;
        this.userName = userName;
        this.phone = phone;
        this.busCompany = busCompany;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.travelDate = travelDate;
        this.seatNo = seatNo;
        this.bookingTime = bookingTime;
    }

    public int getTicketId() { return ticketId; }
    public String getUserName() { return userName; }
    public String getPhone() { return phone; }
    public String getBusCompany() { return busCompany; }
    public String getFromCity() { return fromCity; }
    public String getToCity() { return toCity; }
    public String getTravelDate() { return travelDate; }
    public int getSeatNo() { return seatNo; }
    public String getBookingTime() { return bookingTime; }
}
