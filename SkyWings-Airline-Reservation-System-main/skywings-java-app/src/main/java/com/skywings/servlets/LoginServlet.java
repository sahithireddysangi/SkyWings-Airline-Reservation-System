package com.skywings.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.skywings.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email").trim();
		String password = request.getParameter("password").trim();
		String role = request.getParameter("role").trim();

		try {
			Connection conn = DBConnection.getConnection();
			String query = "SELECT * FROM users WHERE email = ? AND password = ? AND role = ?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, email);
			ps.setString(2, password);
			ps.setString(3, role);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				// ✅ Create session and store email
				HttpSession session = request.getSession(); // creates session if not exists
				session.setAttribute("email", email);
				session.setAttribute("role", role); // optional, but useful

				System.out.println("✅ Login success: " + email + " as " + role);

				if ("user".equals(role)) {
					response.sendRedirect("user_dashboard.html");
				} else if ("admin".equals(role)) {
					response.sendRedirect("admin_dashboard.html");
				}
			} else {
				System.out.println("❌ Invalid login attempt");
				response.sendRedirect("login.html");
			}

			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("login.html");
		}
	}
}
