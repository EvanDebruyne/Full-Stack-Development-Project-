<%@ page language="java" contentType="text/html; charset=US-ASCII" pageEncoding="US-ASCII"%>
<%
    String table = (String) request.getAttribute("table");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="US-ASCII">
    <title>Sci-Fi Library</title>
</head>
<body>

<h1>Sci-Fi Library</h1>

<%= table %>

<br>
<a href="addform.jsp">Add a Book</a>


</body>
</html>
