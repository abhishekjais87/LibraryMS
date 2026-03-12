<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String admin = (String) session.getAttribute("admin");
if(admin == null){
    response.sendRedirect("adminLogin.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Add Book</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>➕ Add New Book</h2>

<form action="addBook" method="post">
    Title:
    <input type="text" name="title" required><br><br>

    Author:
    <input type="text" name="author" required><br><br>

    Quantity:
    <input type="number" name="quantity" required><br><br>

    <input type="submit" value="Add Book">
</form>

<br>
<a href="adminPanel.jsp">⬅ Back to Admin Panel</a>

</body>
</html>