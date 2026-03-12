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
<title>Admin Panel</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>👨‍💼 Admin Panel</h2>

<ul>
    <li><a href="addBook.jsp">➕ Add Book</a></li>
    <li><a href="deleteBook.jsp">❌ Delete Book</a></li>
    <li><a href="logout">Logout</a></li>
</ul>

</body>
</html>