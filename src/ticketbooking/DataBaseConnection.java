package ticketbooking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
	private final static String url = "jdbc:mysql://127.0.0.1:3306/busbookingsystem";
	private final static String uname = "root";
	private final static String password = "Poorna@2004";
	public static Connection getConnection() { 
		Connection con = null;
		try {
			con = DriverManager.getConnection(url, uname, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}
}
