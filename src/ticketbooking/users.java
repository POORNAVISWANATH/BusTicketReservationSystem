package ticketbooking;

public class users {
	private int user_id;
	private String name;
	private String email;
	private String password;
	private String phone_no;
	users(int user_id,String name,String email,String password,String phone_no){
		this.user_id = user_id;
		this.name = name;
		this.email = email;
		this.password=password;
		this.phone_no = phone_no;
	}
	
	public int getuserId() {
		return user_id;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getPassword() {
		return password;
	}
	public String getPhoneNo() {
		return phone_no;
	}
	public String getString() {
		return name+","+email+","+password+","+phone_no;
	}
}
