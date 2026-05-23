package com.skywings.servlets;

import java.io.*;
import java.sql.*;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ManageFlightsServlet")
public class ManageFlightsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Manage Flights - SkyWings Admin</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f4f6f8; padding: 30px; }");
        out.println("h2 { text-align: center; margin-bottom: 20px; color: #002f6c; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }");
        out.println("th { background-color: #002f6c; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println("a.delete-btn { padding: 6px 12px; color: white; background-color: #dc3545; text-decoration: none; border-radius: 6px; margin: 0 5px; }");
        out.println("a.back { display: inline-block; margin-top: 20px; text-decoration: none; padding: 10px 20px; background-color: #002f6c; color: white; border-radius: 8px; transition: background 0.3s; }");
        out.println("a.back:hover { background-color: #1a4a8a; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Manage Flights</h2>");

        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM flights";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr><th>ID</th><th>Flight No</th><th>From</th><th>To</th><th>Departure</th><th>Arrival</th><th>Seats</th><th>Price</th><th>Action</th></tr>");

            while (rs.next()) {
                int id = rs.getInt("id");
                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("flight_no") + "</td>");
                out.println("<td>" + rs.getString("source") + "</td>");
                out.println("<td>" + rs.getString("destination") + "</td>");
                out.println("<td>" + rs.getString("departure") + "</td>");
                out.println("<td>" + rs.getString("arrival") + "</td>");
                out.println("<td>" + rs.getInt("seats") + "</td>");
                out.println("<td>" + rs.getInt("price") + "</td>");
                out.println("<td>");
                out.println("<a class='delete-btn' href='DeleteFlightServlet?id=" + id + "' onclick=\"return confirm('Are you sure you want to delete this flight?')\">🗑️ Delete</a>");
                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error fetching flights: " + e.getMessage() + "</p>");
        }

        out.println("<div style='text-align: center;'>");
        out.println("<a href='admin_dashboard.html' class='back'>← Back to Dashboard</a>");
        out.println("</div>");

        out.println("</body></html>");
    }
}
