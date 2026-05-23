package com.skywings.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteBookingServlet")
public class DeleteBookingServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String bookingId = request.getParameter("bookingId");

        try (Connection conn = DBConnection.getConnection()) {
            String deleteQuery = "DELETE FROM bookings WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(deleteQuery);
            ps.setInt(1, Integer.parseInt(bookingId));
            ps.executeUpdate();

            response.setContentType("text/html");
            response.getWriter().println("<script>alert('Booking cancelled successfully.'); window.location='user_dashboard.html';</script>");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while cancelling: " + e.getMessage());
        }
    }
}
