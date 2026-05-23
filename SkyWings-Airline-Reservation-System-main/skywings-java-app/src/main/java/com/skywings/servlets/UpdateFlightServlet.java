package com.skywings.servlets;

import java.io.*;
import java.sql.*;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateFlightServlet")
public class UpdateFlightServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM flights WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<html><head><title>Update Flight</title>");
                out.println("<style>");
                out.println("body { font-family: Arial; background: #f4f6f8; padding: 30px; }");
                out.println("form { max-width: 500px; margin: auto; padding: 20px; background: white; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
                out.println("label { display: block; margin-top: 15px; }");
                out.println("input[type='text'], input[type='number'] { width: 100%; padding: 10px; margin-top: 5px; border-radius: 6px; border: 1px solid #ccc; }");
                out.println("input[type='submit'] { margin-top: 20px; width: 100%; padding: 12px; background: #28a745; color: white; border: none; border-radius: 6px; font-size: 16px; cursor: pointer; }");
                out.println("</style></head><body>");
                out.println("<h2 style='text-align:center;'>Update Flight</h2>");
                out.println("<form action='UpdateFlightActionServlet' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<label>Flight Number</label>");
                out.println("<input type='text' name='flight_no' value='" + rs.getString("flight_no") + "' required>");
                out.println("<label>Source</label>");
                out.println("<input type='text' name='source' value='" + rs.getString("source") + "' required>");
                out.println("<label>Destination</label>");
                out.println("<input type='text' name='destination' value='" + rs.getString("destination") + "' required>");
                out.println("<label>Departure Time</label>");
                out.println("<input type='text' name='departure' value='" + rs.getString("departure") + "' required>");
                out.println("<label>Arrival Time</label>");
                out.println("<input type='text' name='arrival' value='" + rs.getString("arrival") + "' required>");
                out.println("<label>Seats</label>");
                out.println("<input type='number' name='seats' value='" + rs.getInt("seats") + "' required>");
                out.println("<input type='submit' value='Update Flight'>");
                out.println("</form></body></html>");
            } else {
                out.println("<p>Flight not found!</p>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
