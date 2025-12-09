package ticketbooking;
import java.sql.*;
public class userDAO {
	Connection con = DataBaseConnection.getConnection();
	
	public void createNewUser(users user) {
		try {
			
			
			PreparedStatement ps = con.prepareStatement("Insert into users values (DEFAULT, ?, ?, ?, ?)");
			ps.setString(1,user.getName());
			ps.setString(2,user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getPhoneNo());
			int result = ps.executeUpdate();
			System.out.println("Account create successfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public boolean checkUser(String email,String pass) {
		try {
			PreparedStatement pst = con.prepareStatement("select * from users where email=? AND password=?");
			pst.setString(1, email);
			pst.setString(2, pass);
			ResultSet rs = pst.executeQuery();
			return rs.next();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return false;
	}
	
	public users getUser(String email,String pass ) {
		try {
			PreparedStatement pst = con.prepareStatement("select * from users where email=? AND password=?");
			pst.setString(1, email);
			pst.setString(2, pass);
			ResultSet rs = pst.executeQuery();
			rs.next();
			users user = new users(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5));
			return user;
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return null;
	}
}
