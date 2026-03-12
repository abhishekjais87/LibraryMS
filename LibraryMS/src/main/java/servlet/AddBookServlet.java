package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

import db.DBConnection;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books(title, author, quantity) VALUES(?,?,?)");

            ps.setString(1, request.getParameter("title"));
            ps.setString(2, request.getParameter("author"));
            ps.setInt(3, Integer.parseInt(request.getParameter("quantity")));

            ps.executeUpdate();

            response.sendRedirect("adminPanel.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("ADD BOOK FAILED");
        }
    }
}
