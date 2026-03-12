<%@ page import="java.sql.*,db.DBConnection" %>

<%
/* ================= SESSION CHECK ================= */
String user = (String) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}

/* ================= DB CONNECTION ================= */
Connection con = DBConnection.getConnection();
if (con == null) {
    out.println("<h3 style='color:red;'>Database Connection Failed</h3>");
    return;
}

/* ================= SEARCH LOGIC ================= */
String q = request.getParameter("q");
PreparedStatement ps;

if (q != null && !q.trim().isEmpty()) {
    ps = con.prepareStatement("SELECT * FROM books WHERE title LIKE ?");
    ps.setString(1, "%" + q + "%");
} else {
    ps = con.prepareStatement("SELECT * FROM books");
}

ResultSet rs = ps.executeQuery();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Library - Books</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<h2>📚 Available Books</h2>

<!-- ================= SEARCH BAR ================= -->
<form method="get">
    <input type="text" name="q" placeholder="Search book by title">
    <input type="submit" value="Search">
</form>

<hr>

<!-- ================= BOOK LIST ================= -->
<%
boolean found = false;

while (rs.next()) {
    found = true;

    int bookId = rs.getInt("id");        // 👈 IMPORTANT
    int qty = rs.getInt("quantity");
%>

<div style="border:1px solid #ccc; padding:10px; margin:10px;">
    <b><%= rs.getString("title") %></b><br>
    Author: <%= rs.getString("author") %><br>
    Available Quantity: <%= qty %><br><br>

    <% if (qty > 0) { %>
        <!-- ✅ ISSUE BOOK FORM -->
        <form action="issueBook" method="post">
            <!-- 👇 THIS IS THE LINE YOU ASKED FOR -->
            <input type="hidden" name="bookId" value="<%= bookId %>">
            <input type="submit" value="Issue Book">
        </form>
    <% } else { %>
        <span style="color:red;"><b>Not Available</b></span>
    <% } %>
</div>

<%
} // end while

if (!found) {
%>
    <p style="color:red;">No books found</p>
<%
}
%>

<hr>

<a href="issuedBooks.jsp">📖 My Issued Books</a> |
<a href="logout">🚪 Logout</a>

</body>
</html>