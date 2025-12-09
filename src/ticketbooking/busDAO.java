package ticketbooking;
import java.sql.*;
public class busDAO {
	Connection con = DataBaseConnection.getConnection();
	public ResultSet viewBuses(String from,String to,String date) {
		String querry = "SELECT t1.schedule_id,t1.travel_date,t1.from_city,t1.to_city,t2.bus_type,t2.company,t2.total_seats FROM schedule t1 "
				+"JOIN buses t2 ON t1.bus_id=t2.bus_id "
				+"WHERE t1.from_city = ? AND t1.to_city = ? AND t1.travel_date = ?";
		
		
		try {
			PreparedStatement pst = con.prepareStatement(querry);
			pst.setString(1, from);
			pst.setString(2, to);
			pst.setString(3,date);
			ResultSet rs = pst.executeQuery();
			return rs;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	

	public Bus getBus(int busId) {
		try {
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from buses where bus_id="+busId);
			if(rs.next()) {
				Bus bus = new Bus(rs.getString(2),rs.getString(3),rs.getInt(4),rs.getString(5));
				bus.setBusId(busId);
				return bus;
			}
			else
				System.out.println("Invalid Bus_ID!!!");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean addBus(Bus bus) {
        try {
            Connection con = DataBaseConnection.getConnection();

            String query = "INSERT INTO buses (bus_number, bus_type, total_seats, company) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, bus.getBusNumber());
            ps.setString(2, bus.getBusType());
            ps.setInt(3, bus.getTotalSeats());
            ps.setString(4, bus.getCompany());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
