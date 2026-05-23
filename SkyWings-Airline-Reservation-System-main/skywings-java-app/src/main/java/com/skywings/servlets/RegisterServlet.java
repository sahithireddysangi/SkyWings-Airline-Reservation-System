package com.skywings.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.skywings.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    
	private static final long serialVersionUID = 1L;


    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // STEP 1: Print basic servlet access check
        System.out.println("✅ RegisterServlet triggered");

        // STEP 2: Retrieve form parameters and print them
        String name = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();
        String role = request.getParameter("role").trim();

        System.out.println("Received form data:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Role: "+ role);

        try {
            // STEP 3: Establish connection
            System.out.println("⏳ Connecting to database...");
            Connection conn = DBConnection.getConnection();
            System.out.println("✅ Connected to database!");

            // STEP 4: Insert into DB
            String query = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);

            int result = ps.executeUpdate();
            System.out.println("Inserted rows: " + result);

            conn.close();
            response.sendRedirect("login.html");
        } catch (Exception e) {
            // STEP 5: Print error if any
            System.out.println("❌ Error occurred while registering user:");
            e.printStackTrace();
        }
    }
}

