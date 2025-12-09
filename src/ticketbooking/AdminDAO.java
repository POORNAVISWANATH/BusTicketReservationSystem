package ticketbooking;

import java.sql.*;


 
public class AdminDAO {
	Connection con = DataBaseConnection.getConnection();
	public boolean checkConnection(String uname,String pass) {
		try {
			PreparedStatement pst = con.prepareStatement("select * from admin where username=? and password=?");
			pst.setString(1,uname);
			pst.setString(2, pass);
			ResultSet rs = pst.executeQuery();
			return rs.next();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	
}
