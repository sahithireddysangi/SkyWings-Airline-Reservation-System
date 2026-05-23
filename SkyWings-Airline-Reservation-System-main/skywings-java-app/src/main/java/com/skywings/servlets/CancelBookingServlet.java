package com.skywings.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CancelBookingServlet")
public class CancelBookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Cancel Bookings - SkyWings</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f4f6f8; padding: 30px; }");
        out.println("h2 { text-align: center; margin-bottom: 20px; color: #002f6c; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }");
        out.println("th { background-color: #002f6c; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println("form { margin: 0; }");
        out.println("input[type='submit'] { background-color: #dc3545; color: white; border: none; padding: 6px 12px; border-radius: 6px; cursor: pointer; }");
        out.println("input[type='submit']:hover { background-color: #c82333; }");
        out.println("a.back { display: inline-block; margin-top: 20px; text-decoration: none; padding: 10px 20px; background-color: #002f6c; color: white; border-radius: 8px; transition: background 0.3s; }");
        out.println("a.back:hover { background-color: #1a4a8a; }");
        out.println("</style>");
        out.println("</head><body>");

        out.println("<h2>Your Bookings</h2>");

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM bookings WHERE user_email = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                out.println("<p style='text-align:center;'>No bookings found for email: <strong>" + email + "</strong></p>");
            } else {
                out.println("<table>");
                out.println("<tr><th>From</th><th>To</th><th>Date</th><th>Passengers</th><th>Action</th></tr>");
                while (rs.next()) {
                    int bookingId = rs.getInt("id");
                    out.println("<tr>");
                    out.println("<td>" + rs.getString("source") + "</td>");
                    out.println("<td>" + rs.getString("destination") + "</td>");
                    out.println("<td>" + rs.getString("travel_date") + "</td>");
                    out.println("<td>" + rs.getInt("passengers") + "</td>");
                    out.println("<td>");
                    out.println("<form action='DeleteBookingServlet' method='post'>");
                    out.println("<input type='hidden' name='bookingId' value='" + bookingId + "'/>");
                    out.println("<input type='submit' value='Cancel'/>");
                    out.println("</form>");
                    out.println("</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:red; text-align:center;'>Error: " + e.getMessage() + "</p>");
        }

        out.println("<div style='text-align: center;'>");
        out.println("<a href='user_dashboard.html' class='back'>← Back to Dashboard</a>");
        out.println("</div>");

        out.println("</body></html>");
    }
}
