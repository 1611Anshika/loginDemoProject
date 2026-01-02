<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body{width:350px;margin:100px auto;font-family:Arial;border:1px solid #ccc;padding:20px}
.error{color:red;text-align:center;font-weight:bold}
input,button{width:100%;padding:8px;margin:6px 0}
button{background:green;color:white;border:none}
</style>
</head>
<body>

<h2 align="center">Login</h2>

<%
String error=(String)request.getAttribute("error");
if(error!=null){
%>
<p class="error"><%=error%></p>
<%
}
%>

<form action="login" method="post">
<input type="text" name="username" placeholder="Username" required>
<input type="password" name="password" placeholder="Password" required>
<button type="submit">Login</button>
</form>

</body>
</html>
