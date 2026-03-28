<%@ page import="com.codegnan.app.springjavawebapp04.entity.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="res/css/custom.css">
</head>
<body>
	<img src="res/images/codegnan-desktop-wallpaper.png">

	<%
	Employee employee = (Employee) session.getAttribute("EMPLOYEEDATA");
	%>

	<h2>
		<font color="green">Welcome <%=employee.getFirstName()%> <%=employee.getLastName()%></font>
	</h2>

	<script src="res/js/custom.js"></script>
</body>
</html>