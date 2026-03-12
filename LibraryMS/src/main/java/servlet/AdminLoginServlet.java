package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException{
  Connection con=DBConnection.getConnection();
  PreparedStatement ps = null;
try {
	ps = con.prepareStatement(
	   "SELECT * FROM admin WHERE username=? AND password=?");
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
  try {
	ps.setString(1,r.getParameter("username"));
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
  try {
	ps.setString(2,r.getParameter("password"));
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
  ResultSet rs = null;
try {
	rs = ps.executeQuery();
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
  try {
	if(rs.next()){
	   r.getSession().setAttribute("admin","yes");
	   s.sendRedirect("adminPanel.jsp");
	  } else s.getWriter().println("INVALID ADMIN");
} catch (SQLException | IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
 }
}
