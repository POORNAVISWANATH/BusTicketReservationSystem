package ticketbooking;
import java.sql.*;
public class scheduleDAO {
	Connection con = DataBaseConnection.getConnection();
	public int getBookedSeatsCount(int s_id) {
		String querry = "SELECT COUNT(schedule_id) as booked_seats from ticket "
				+"WHERE schedule_id = "+s_id;
		Statement st;
		try {
			st = con.createStatement();
			ResultSet rs = st.executeQuery(querry);
			rs.next();
			return rs.getInt(1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	public Shedule getShedule(int s_id) {
		try {
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from schedule where schedule_id="+s_id);
			if(rs.next()) {
				Shedule shedule = new Shedule(rs.getInt(2),rs.getString(3),rs.getString(4),rs.getString(5));
				shedule.setSID(s_id);
				return shedule;
			}
			else
				System.out.println("Invalid Shedule_ID!!!");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean addSchedule(Shedule sh) {
        try {
            Connection con = DataBaseConnection.getConnection();

            String query = "INSERT INTO schedule (bus_id, travel_date, from_city, to_city) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sh.getBusId());
            ps.setString(2, sh.StgetDate());
            ps.setString(3, sh.getSource());
            ps.setString(4, sh.getDestination());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
	public boolean exists(int scheduleId) {
		try {
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from schedule where schedule_id="+scheduleId);
			return rs.next();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
