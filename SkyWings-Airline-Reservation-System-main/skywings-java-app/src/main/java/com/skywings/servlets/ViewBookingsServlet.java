//package com.skywings.servlets;
//
//import java.io.*;
//import java.sql.*;
//import com.skywings.util.DBConnection;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//@WebServlet("/ViewBookingsServlet")
//public class ViewBookingsServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        response.setContentType("text/html");
//        PrintWriter out = response.getWriter();
//
//        try (Connection conn = DBConnection.getConnection()) {
//            String query = "SELECT * FROM bookings ORDER BY booking_time DESC";
//            PreparedStatement ps = conn.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//            //out.println("<html><head><title>All Bookings</title></head><body>");
//            out.println("<h2 style='text-align:center;color:#002f6c;'>All Bookings</h2>");
//
//            out.println("<table>");
//            out.println("<tr><th>ID</th><th>User Email</th><th>From</th><th>To</th><th>Travel Date</th><th>Passengers</th><th>Booking Time</th></tr>");
//
//            boolean hasData = false;
//            while (rs.next()) {
//                hasData = true;
//                out.println("<tr>");
//                out.println("<td>" + rs.getInt("id") + "</td>");
//                out.println("<td>" + rs.getString("user_email") + "</td>");
//                out.println("<td>" + rs.getString("source") + "</td>");
//                out.println("<td>" + rs.getString("destination") + "</td>");
//                out.println("<td>" + rs.getDate("travel_date") + "</td>");
//                out.println("<td>" + rs.getInt("passengers") + "</td>");
//                out.println("<td>" + rs.getTimestamp("booking_time") + "</td>");
//                out.println("</tr>");
//            }
//
//            if (!hasData) {
//                out.println("<tr><td colspan='7'>No bookings found.</td></tr>");
//            }
//
//            out.println("</table>");
//            //out.println("<div style='text-align:center;margin-top:20px;'><a href='admin_dashboard.html' class='back'>← Back to Dashboard</a></div>");
//            out.println("</body></html>");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            out.println("<p>Error retrieving bookings: " + e.getMessage() + "</p>");
//        }
//    }
//}


package com.skywings.servlets;

import java.io.*;
import java.sql.*;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewBookingsServlet")
public class ViewBookingsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>All Bookings - SkyWings Admin</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f4f6f8; padding: 30px; }");
        out.println("h2 { text-align: center; margin-bottom: 20px; color: #002f6c; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }");
        out.println("th { background-color: #002f6c; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println("a.back { display: inline-block; margin-top: 20px; text-decoration: none; padding: 10px 20px; background-color: #002f6c; color: white; border-radius: 8px; transition: background 0.3s; }");
        out.println("a.back:hover { background-color: #1a4a8a; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>All Bookings</h2>");

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM bookings ORDER BY booking_time DESC";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr><th>ID</th><th>User Email</th><th>From</th><th>To</th><th>Travel Date</th><th>Passengers</th><th>Booking Time</th></tr>");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("user_email") + "</td>");
                out.println("<td>" + rs.getString("source") + "</td>");
                out.println("<td>" + rs.getString("destination") + "</td>");
                out.println("<td>" + rs.getDate("travel_date") + "</td>");
                out.println("<td>" + rs.getInt("passengers") + "</td>");
                out.println("<td>" + rs.getTimestamp("booking_time") + "</td>");
                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='7'>No bookings found.</td></tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error retrieving bookings: " + e.getMessage() + "</p>");
        }

        out.println("<div style='text-align: center;'>");
        out.println("<a href='admin_dashboard.html' class='back'>← Back to Dashboard</a>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
