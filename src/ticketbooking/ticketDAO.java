package ticketbooking;

import java.util.LinkedList;
import java.util.List;
import java.sql.*;
public class ticketDAO {
	Connection con = DataBaseConnection.getConnection();
	
	public LinkedList<Integer> getBookedseats(int s_id) {
		LinkedList<Integer> li = new LinkedList<>();
		try {
			String querry = "SELECT seat_number FROM ticket "
					+ "WHERE schedule_id = "+s_id;
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(querry);
			while(rs.next()) {
				li.add(rs.getInt(1));
			}
			return li;
		}
		catch(SQLException e) {
			System.out.println(e);
		}
		return null;
	}

	public void bookTicket(int sId,int userId,List<Integer> seats) {
		String querry = "INSERT INTO ticket(schedule_id,user_id,seat_number) VALUES(?,?,?)";
		
		try {
			PreparedStatement pst = con.prepareStatement(querry);
			pst.setInt(1, sId);
			pst.setInt(2, userId);
			for(int seatNo:seats)
			{
				pst.setInt(3, seatNo);
				pst.executeUpdate();
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public void cancelTicket(int t_id) {
		try {
			Statement st = con.createStatement();
			st.executeUpdate("DELETE FROM ticket where ticket_id = "+t_id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public ResultSet viewUserTickets(int userId) {

        String query = 
            "SELECT t1.ticket_id, t2.from_city, t2.to_city, t2.travel_date, " +
            "       t3.company, t1.booking_time " +
            "FROM ticket t1 " +
            "JOIN schedule t2 ON t1.schedule_id = t2.schedule_id " +
            "JOIN buses t3 ON t2.bus_id = t3.bus_id " +
            "WHERE t1.user_id = ?";

        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();
            return rs;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
	
	

}
