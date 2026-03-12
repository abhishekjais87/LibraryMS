package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import db.DBConnection;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest r, HttpServletResponse s)
            throws IOException {
        s.sendRedirect("login.jsp");
    }

    protected void doPost(HttpServletRequest r, HttpServletResponse s)
            throws IOException {

        String email = r.getParameter("email");
        String password = r.getParameter("password");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                r.getSession().setAttribute("user", email);
                s.sendRedirect("books.jsp");
            } else {
                s.getWriter().println("INVALID LOGIN");
            }
        } catch(Exception e){ e.printStackTrace(); }
    }
}