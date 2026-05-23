package com.skywings.servlets;

import com.skywings.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

//@WebServlet("/AllBookingsServlet")
@WebServlet("/allBookings")
public class AllBookingsServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM bookings";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            PrintWriter out = response.getWriter();
            out.println("<html><body><h2>All Bookings</h2><table border='1'>");
            out.println("<tr><th>ID</th><th>Email</th><th>From</th><th>To</th><th>Date</th><th>Passengers</th><th>Booked On</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("id") + "</td><td>" + rs.getString("user_email") +
                        "</td><td>" + rs.getString("source") + "</td><td>" + rs.getString("destination") +
                        "</td><td>" + rs.getDate("travel_date") + "</td><td>" + rs.getInt("passengers") +
                        "</td><td>" + rs.getTimestamp("booking_time") + "</td></tr>");
            }

            out.println("</table></body></html>");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error fetching bookings: " + e.getMessage());
        }
    }
}