<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="java.sql.*,db.DBConnection" %>

<%
String admin = (String) session.getAttribute("admin");
if(admin == null){
    response.sendRedirect("adminLogin.jsp");
    return;
}

Connection con = DBConnection.getConnection();
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM books");
%>

<!DOCTYPE html>
<html>
<head>
<title>Delete Book</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>❌ Delete Book</h2>

<table border="1" cellpadding="8">
<tr>
    <th>Title</th>
    <th>Author</th>
    <th>Action</th>
</tr>

<%
while(rs.next()){
%>
<tr>
    <td><%= rs.getString("title") %></td>
    <td><%= rs.getString("author") %></td>
    <td>
        <form action="deleteBook" method="post">
            <input type="hidden" name="id" value="<%= rs.getInt("id") %>">
            <input type="submit" value="Delete">
        </form>
    </td>
</tr>
<%
}
%>

</table>

<br>
<a href="adminPanel.jsp">⬅ Back to Admin Panel</a>

</body>
</html>
</body>
</html>