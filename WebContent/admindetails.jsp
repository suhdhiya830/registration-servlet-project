<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="reg2" method="get">
Student ID   :<input type ="text" name="studentid"><br>
Student name :<input type="text"  name="studentname"><br>
Age          : <input type="text" name="age"><br>
Phone number :<input type="text"  name="phonenumber"><br>
Email ID     :<input type ="text" name="emailid"><br>
<input type="submit" value="Save">
</form><br>
<%if(request.getAttribute("m")!=null){ %>
<%=request.getAttribute("m") %>
<%} %>
</body>
</html>