package com.skywings.servlets;

import java.io.*;
import java.sql.*;

import com.skywings.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/BookingHistoryServlet")
public class BookingHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        String email = (String) session.getAttribute("email");

        if (email == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM bookings WHERE user_email = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            out.println("<html><head><title>Booking History</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("<style>");
            out.println("body { font-family: 'Georgia', serif; background: url('https://images.unsplash.com/photo-1529074963764-98f45c47344b?auto=format&fit=crop&w=1470&q=80') no-repeat center center fixed; background-size: cover; margin: 0; padding: 0; }");
            out.println(".container { background-color: rgba(255,255,255,0.95); max-width: 1000px; margin: 80px auto; padding: 40px; border-radius: 20px; box-shadow: 0 8px 16px rgba(0,0,0,0.25); }");
            out.println("h2 { text-align: center; color: #002f6c; margin-bottom: 30px; }");
            out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            out.println("th, td { border: 1px solid #ccc; padding: 12px; text-align: center; }");
            out.println("th { background-color: #002f6c; color: white; }");
            out.println("td { background-color: #f9f9f9; }");
            out.println("a.back-btn { display: inline-block; margin-top: 25px; background: #002f6c; color: white; padding: 10px 20px; border-radius: 10px; text-decoration: none; }");
            out.println("a.back-btn:hover { background: #1a4a8a; }");
            out.println("</style></head><body>");

            out.println("<div class='container'>");
            out.println("<h2>Your Booking History</h2>");

            out.println("<table>");
            out.println("<tr><th>ID</th><th>From</th><th>To</th><th>Date</th><th>Passengers</th><th>Booked On</th></tr>");

            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                int bookingId = rs.getInt("id");
                out.println("<tr>");
                out.println("<td>" + bookingId + "</td>");
                out.println("<td>" + rs.getString("source") + "</td>");
                out.println("<td>" + rs.getString("destination") + "</td>");
                out.println("<td>" + rs.getDate("travel_date") + "</td>");
                out.println("<td>" + rs.getInt("passengers") + "</td>");
                out.println("<td>" + rs.getTimestamp("booking_time") + "</td>");
                out.println("</tr>");
            }

            if (!hasBookings) {
                out.println("<tr><td colspan='6'>No bookings found.</td></tr>");
            }

            out.println("</table>");
            out.println("<div style='text-align: center;'><a href='user_dashboard.html' class='back-btn'>← Back to Dashboard</a></div>");
            out.println("</div></body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
