package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

import db.DBConnection;

@WebServlet("/returnBook")   // 👈 THIS IS CRITICAL
public class ReturnBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String issueIdStr = request.getParameter("issueId");

        if (issueIdStr == null) {
            response.getWriter().println("❌ issueId is NULL");
            return;
        }

        int issueId = Integer.parseInt(issueIdStr);

        try {
            Connection con = DBConnection.getConnection();

            // 1️⃣ Get book_id
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT book_id FROM issued_books WHERE id=?");
            ps1.setInt(1, issueId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                response.getWriter().println("❌ ISSUE RECORD NOT FOUND");
                return;
            }

            int bookId = rs.getInt("book_id");

            // 2️⃣ Delete issued record
            PreparedStatement ps2 = con.prepareStatement(
                "DELETE FROM issued_books WHERE id=?");
            ps2.setInt(1, issueId);
            ps2.executeUpdate();

            // 3️⃣ Increase book quantity
            PreparedStatement ps3 = con.prepareStatement(
                "UPDATE books SET quantity = quantity + 1 WHERE id=?");
            ps3.setInt(1, bookId);
            ps3.executeUpdate();

            response.sendRedirect("issuedBooks.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ RETURN BOOK FAILED: " + e.getMessage());
        }
    }

    // Optional: handle direct URL access
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.getWriter().println(
            "This URL accepts POST requests only. Go back to issued books page."
        );
    }
}