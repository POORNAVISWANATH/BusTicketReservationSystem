package ticketbooking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
	private Connection con;

    public BookingDAO() {
        this.con = DataBaseConnection.getConnection();
    }

    public List<TicketView> getBookingsForSchedule(int scheduleId) {
        List<TicketView> list = new ArrayList<>();

        String sql = "SELECT t.ticket_id, u.name, u.phone_no, b.company AS bus_company, " +
                     "s.from_city, s.to_city, s.travel_date, t.seat_number, t.booking_time " +
                     "FROM ticket t " +
                     "JOIN users u ON t.user_id = u.user_id " +
                     "JOIN schedule s ON t.schedule_id = s.schedule_id " +
                     "JOIN buses b ON s.bus_id = b.bus_id " +
                     "WHERE t.schedule_id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, scheduleId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                TicketView tv = new TicketView(
                        rs.getInt("ticket_id"),
                        rs.getString("name"),
                        rs.getString("phone_no"),
                        rs.getString("bus_company"),
                        rs.getString("from_city"),
                        rs.getString("to_city"),
                        rs.getString("travel_date"),
                        rs.getInt("seat_number"),
                        rs.getString("booking_time")
                );
                list.add(tv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
