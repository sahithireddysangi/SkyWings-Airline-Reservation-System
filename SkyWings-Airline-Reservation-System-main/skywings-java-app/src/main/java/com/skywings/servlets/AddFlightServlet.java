package com.skywings.servlets;

import com.skywings.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/addFlight")
public class AddFlightServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String flightNo = request.getParameter("flight_no");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String departure = request.getParameter("departure");
        String arrival = request.getParameter("arrival");
        int seats = Integer.parseInt(request.getParameter("seats"));
        int price = Integer.parseInt(request.getParameter("price"));

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO flights (flight_no, source, destination, departure, arrival, seats,price) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, flightNo);
            ps.setString(2, source);
            ps.setString(3, destination);
            ps.setString(4, departure);
            ps.setString(5, arrival);
            ps.setInt(6, seats);
            ps.setInt(7, price);
            ps.executeUpdate();
            response.sendRedirect("admin_dashboard.html");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error adding flight: " + e.getMessage());
        }
    }
}