<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<title>Registration Success</title>
</head>
<body>
<%@ include file="header.jsp" %>

	<h2>Registration Successful!</h2>

	<p style="color: green; font-weight: bold;">${message}</p>

	<hr>

	<p>
		<a href="registerCompany.htm">Click here to register another Company</a>
	</p>

</body>
</html>