package com.skywings.servlets;

import com.skywings.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

//@WebServlet("/ViewFlightsServlet")
@WebServlet("/viewFlights")
public class ViewFlightsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM flights";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            PrintWriter out = response.getWriter();
            out.println("<html><body><h2>Flight List</h2><table border='1'>");
            out.println("<tr><th>ID</th><th>Flight No</th><th>Source</th><th>Destination</th><th>Departure</th><th>Arrival</th><th>Seats</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("id") + "</td><td>" + rs.getString("flight_no") +
                        "</td><td>" + rs.getString("source") + "</td><td>" + rs.getString("destination") +
                        "</td><td>" + rs.getString("departure") + "</td><td>" + rs.getString("arrival") +
                        "</td><td>" + rs.getInt("seats") + "</td></tr>");
            }

            out.println("</table></body></html>");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error fetching flights: " + e.getMessage());
        }
    }
}

