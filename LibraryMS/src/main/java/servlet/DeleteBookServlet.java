package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

import db.DBConnection;

@WebServlet("/deleteBook")
public class DeleteBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM books WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            response.sendRedirect("deleteBook.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("DELETE FAILED");
        }
    }
}