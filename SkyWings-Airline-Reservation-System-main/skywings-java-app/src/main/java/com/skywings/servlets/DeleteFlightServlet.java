package com.skywings.servlets;

import java.io.IOException;
import java.sql.*;
import com.skywings.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteFlightServlet")
public class DeleteFlightServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        if (idStr == null) {
            response.getWriter().println("Invalid flight ID");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String query = "DELETE FROM flights WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(idStr));
            ps.executeUpdate();

            response.sendRedirect("ManageFlightsServlet");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error deleting flight: " + e.getMessage());
        }
    }
}
