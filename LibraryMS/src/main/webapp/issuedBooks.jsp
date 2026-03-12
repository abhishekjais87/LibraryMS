<%@ page import="java.sql.*,db.DBConnection" %>
<%
String user=(String)session.getAttribute("user");
if(user==null){response.sendRedirect("login.jsp");return;}

Connection con=DBConnection.getConnection();
PreparedStatement ps=con.prepareStatement(
"SELECT i.id,b.title,i.issue_date,i.return_date FROM issued_books i JOIN books b ON i.book_id=b.id WHERE i.user_email=?");
ps.setString(1,user);
ResultSet rs=ps.executeQuery();
%>

<h2>Issued Books</h2>

<%
while(rs.next()){
%>
<p>
<%= rs.getString("title") %><br>
Issued: <%= rs.getTimestamp("issue_date") %><br>
Return By: <%= rs.getDate("return_date") %>

<form action="returnBook" method="post">
    <input type="hidden" name="issueId" value="<%= rs.getInt("id") %>">
    <input type="submit" value="Return Book">
</form>
</p>
<% } %>

<a href="books.jsp">Back</a>