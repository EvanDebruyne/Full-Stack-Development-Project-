<%@ page import="model.Book" %>
<%
    Book book = (Book) request.getAttribute("book");
%>
<!DOCTYPE html>
<html>
<head><title>Update Book</title></head>
<body>

<h1>Update Book</h1>

<form action="updateBook" method="post">
    <input type="hidden" name="bookID" value="<%= book.getBookID() %>" />

    <label>Title:</label><br>
    <input type="text" name="title" value="<%= book.getTitle() %>" required><br>

    <label>Author:</label><br>
    <input type="text" name="author" value="<%= book.getAuthor() %>" required><br>

    <label>Pages:</label><br>
    <input type="number" name="pages" value="<%= book.getPages() %>" required><br><br>

    <input type="submit" value="Update Book">
</form>

<br>
<a href="read">Cancel / Back to Book List</a>

</body>
</html>
