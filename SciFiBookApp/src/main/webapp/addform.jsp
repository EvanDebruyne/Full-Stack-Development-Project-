<%@ page language="java" contentType="text/html; charset=US-ASCII" pageEncoding="US-ASCII"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
</head>
<body>
    <h1>Add a Book</h1>

    <form action="add" method="post">
        <label>Title:</label><br>
        <input type="text" name="title" required><br>

        <label>Author:</label><br>
        <input type="text" name="author" required><br>

        <label>Pages:</label><br>
        <input type="number" name="pages" required><br><br>

        <input type="submit" value="Add Book">
    </form>

    <br>
    <a href="read">Back to Book List</a>
</body>
</html>
