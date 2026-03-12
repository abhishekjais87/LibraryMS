package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

import db.DBConnection;

@WebServlet("/issueBook")
public class IssueBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession();
        String user = (String) session.getAttribute("user");

        if (user == null) {
            response.getWriter().println("❌ USER NOT LOGGED IN");
            return;
        }

        String bookIdStr = request.getParameter("bookId");

        if (bookIdStr == null) {
            response.getWriter().println("❌ bookId is NULL");
            return;
        }

        int bookId = Integer.parseInt(bookIdStr);

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                response.getWriter().println("❌ DB CONNECTION NULL");
                return;
            }

            // 1️⃣ Check quantity
            PreparedStatement chk = con.prepareStatement(
                "SELECT quantity FROM books WHERE id=?");
            chk.setInt(1, bookId);
            ResultSet rs = chk.executeQuery();

            if (!rs.next()) {
                response.getWriter().println("❌ BOOK NOT FOUND");
                return;
            }

            int qty = rs.getInt("quantity");

            if (qty <= 0) {
                response.getWriter().println("❌ BOOK OUT OF STOCK");
                return;
            }

            // 2️⃣ Insert into issued_books
            PreparedStatement ps1 = con.prepareStatement(
                "INSERT INTO issued_books (user_email, book_id, return_date) " +
                "VALUES (?, ?, DATE_ADD(CURDATE(), INTERVAL 7 DAY))");

            ps1.setString(1, user);
            ps1.setInt(2, bookId);
            ps1.executeUpdate();

            // 3️⃣ Update quantity
            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE books SET quantity = quantity - 1 WHERE id=?");
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            // SUCCESS
            response.sendRedirect("books.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ ISSUE BOOK FAILED: " + e.getMessage());
        }
    }
}