package ticketbooking;

public class Ticket {
	private int t_id;
	private int s_id;
	private int b_id;
	private int seat_no;
	private String time;
	
	Ticket(int s_id,int b_id,int seat_no,String time){
		this.s_id = s_id;
		this.b_id = b_id;
		this.seat_no = seat_no;
		this.time = time;
	}
	
	public int getT_id() {
        return t_id;
    }

    public int getS_id() {
        return s_id;
    }

    public int getB_id() {
        return b_id;
    }

    public int getSeat_no() {
        return seat_no;
    }

    public String getTime() {
        return time;
    }

    // Setters
    public void setT_id(int t_id) {
        this.t_id = t_id;
    }

    public void setS_id(int s_id) {
        this.s_id = s_id;
    }

    public void setB_id(int b_id) {
        this.b_id = b_id;
    }

    public void setSeat_no(int seat_no) {
        this.seat_no = seat_no;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
