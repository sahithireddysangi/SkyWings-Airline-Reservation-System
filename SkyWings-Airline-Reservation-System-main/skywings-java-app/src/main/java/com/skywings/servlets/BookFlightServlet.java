//package com.skywings.servlets;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.*;
//import com.skywings.util.DBConnection;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//@WebServlet("/BookFlightServlet")
//public class BookFlightServlet extends HttpServlet {
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        HttpSession session = request.getSession(false);
//        
//        if (session == null || session.getAttribute("email") == null) {
//            response.sendRedirect("login.html");
//            return;
//        }
//
//        String email = (String) session.getAttribute("email");
//
//        // ... (rest of your logic remains the same)
//
//
//        if (email == null) {
//            response.sendRedirect("login.html");
//            return;
//        }
//
//        String source = request.getParameter("source");
//        String destination = request.getParameter("destination");
//        String travelDate = request.getParameter("date");
//        String passengersParam = request.getParameter("passengers");
//
//        if (source == null || destination == null || travelDate == null || passengersParam == null) {
//            response.getWriter().println("Missing parameters.");
//            return;
//        }
//
//        int passengers = Integer.parseInt(passengersParam);
//
//        try (Connection con = DBConnection.getConnection()) {
//            // Check if the route exists
//            String checkQuery = "SELECT * FROM flights WHERE source = ? AND destination = ?";
//            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
//            checkStmt.setString(1, source);
//            checkStmt.setString(2, destination);
//            ResultSet rs = checkStmt.executeQuery();
//
//            if (rs.next()) {
//                // Route is available → proceed with booking
//                String insertBooking = "INSERT INTO bookings (user_email, source, destination, travel_date, passengers) VALUES (?, ?, ?, ?, ?)";
//                PreparedStatement insertStmt = con.prepareStatement(insertBooking);
//                insertStmt.setString(1, email);
//                insertStmt.setString(2, source);
//                insertStmt.setString(3, destination);
//                insertStmt.setDate(4, Date.valueOf(travelDate));
//                insertStmt.setInt(5, passengers);
//
//                insertStmt.executeUpdate();
//
//                // Success
//                response.sendRedirect("user_dashboard.html");
//
//            } else {
//                // No such flight route
//                response.setContentType("text/html");
//                PrintWriter out = response.getWriter();
//                out.println("<script>alert('No flight available for the selected route.'); window.location='book_flight.html';</script>");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.getWriter().println("Error: " + e.getMessage());
//        }
//    }
//}


package com.skywings.servlets;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.skywings.util.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@WebServlet("/BookFlightServlet")
public class BookFlightServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String email = (String) session.getAttribute("email");
        if (email == null) {
          response.sendRedirect("login.html");
          return;
      }
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String travelDate = request.getParameter("date");
        String passengersParam = request.getParameter("passengers");

        if (source == null || destination == null || travelDate == null || passengersParam == null) {
            response.getWriter().println("Missing parameters.");
            return;
        }

        int passengers = Integer.parseInt(passengersParam);

        try (Connection con = DBConnection.getConnection()) {
            // Step 1: Check if the flight route exists
            String checkQuery = "SELECT price FROM flights WHERE source = ? AND destination = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setString(1, source);
            checkStmt.setString(2, destination);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int price = rs.getInt("price");
                int totalAmount = price * passengers;

                // Step 2: Insert into bookings table
                String insertQuery = "INSERT INTO bookings (user_email, source, destination, travel_date, passengers) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement insertStmt = con.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);
                insertStmt.setString(1, email);
                insertStmt.setString(2, source);
                insertStmt.setString(3, destination);
                insertStmt.setDate(4, java.sql.Date.valueOf(travelDate));

                insertStmt.setInt(5, passengers);
                insertStmt.executeUpdate();

                ResultSet bookingRS = insertStmt.getGeneratedKeys();
                int bookingId = 0;
                if (bookingRS.next()) {
                    bookingId = bookingRS.getInt(1);
                }

                // Step 3: Generate PDF ticket
                String fileName = "ticket_" + email.replaceAll("[^a-zA-Z0-9]", "_") + "_" + bookingId + ".pdf";
                generatePDF(email, source, destination, travelDate, passengers, price, totalAmount, fileName, request);
                

                // Step 4: Save path in session and redirect
                session.setAttribute("ticketDownloadPath", "tickets/" + fileName);
//                response.setContentType("text/html");
//                PrintWriter out = response.getWriter();
//                out.println("<html><head><title>Booking Success</title></head><body>");
//                out.println("<h2 style='text-align:center;'>✅ Flight Booked Successfully!</h2>");
//                out.println("<p style='text-align:center;'>Your ticket will be downloaded automatically. Redirecting to dashboard...</p>");
//                out.println("<iframe src='tickets/" + fileName + "' style='display:none;'></iframe>");
//                out.println("<script>");
//                out.println("setTimeout(function() { window.location.href = 'user_dashboard.html'; }, 3000);");
//                out.println("</script>");
//                out.println("</body></html>");
                
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();

                out.println("<script>");
                out.println("alert('✅ Flight Booked Successfully!\\nYour ticket is ready. Click OK to download.');");
                out.println("window.location.href='tickets/" + fileName + "';");
                out.println("</script>");





            } else {
                PrintWriter out = response.getWriter();
                out.println("<script>alert('No flight available for this route.'); window.location='book_flight.html';</script>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Error: " + e.getMessage());
        }
    }

    private void generatePDF(String email, String source, String destination, String travelDate,
                             int passengers, int price, int totalAmount, String fileName, HttpServletRequest request) throws Exception {

        //String pdfPath = request.getServletContext().getRealPath("/tickets");
    	String pdfPath = getServletContext().getRealPath("/tickets");

        File folder = new File(pdfPath);
        if (!folder.exists()) folder.mkdirs();

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(pdfPath + "/" + fileName));
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLUE);
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

        document.add(new Paragraph("-----------------------------------------", normalFont));
        document.add(new Paragraph("SkyWings Airlines - Flight Ticket", titleFont));
        document.add(new Paragraph("-----------------------------------------\n", normalFont));

        document.add(new Paragraph("Passenger Email : " + email, normalFont));
        document.add(new Paragraph("From           : " + source, normalFont));
        document.add(new Paragraph("To             : " + destination, normalFont));
        document.add(new Paragraph("Travel Date    : " + travelDate, normalFont));
        document.add(new Paragraph("Passengers     : " + passengers + "\n", normalFont));

        document.add(new Paragraph("Flight Price   : ₹" + price + " per passenger", normalFont));
        document.add(new Paragraph("Total Amount   : ₹" + totalAmount, normalFont));
        document.add(new Paragraph("Payment Status : ✅ Paid \n", normalFont));

        String bookingTime = new SimpleDateFormat("yyyy-MM-dd hh:mm a").format(new Date());
        document.add(new Paragraph("Booking Time   : " + bookingTime + "\n", normalFont));

        document.add(new Paragraph("-----------------------------------------", normalFont));
        document.add(new Paragraph("Thank you for choosing SkyWings ✈️", normalFont));
        System.out.println("✅ PDF saved at: " + pdfPath + "/" + fileName);
        document.close();
    }
}
