<%@ page language="java" contentType="text/html; charset=US-ASCII" pageEncoding="US-ASCII" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Book" %>

<%
    ArrayList<Book> bookList = (ArrayList<Book>) request.getAttribute("bookList");
    String author = (String) request.getAttribute("authorFilter");
%>

<!DOCTYPE html>
<html>
<head><title>Books by <%= author %></title></head>
<body>

<h1>Books by <%= author %></h1>

<table border="1">
    <tr>
        <th>Title</th>
        <th>Author</th>
        <th>Pages</th>
    </tr>

<% if (bookList != null) {
     for (Book b : bookList) { %>
    <tr>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getPages() %></td>
    </tr>
<%  } 
} %>

</table>

<br>
<a href="read">Back to All Books</a>

</body>
</html>
