<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if(session.getAttribute("admin") != null){
    response.sendRedirect("dashboard.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>

<link rel="stylesheet" href="css/style.css">

<style>

.login-box{
    width:420px;
    margin:60px auto;
    background:#fff;
    padding:30px;
    border-radius:12px;
    box-shadow:0 5px 20px rgba(0,0,0,.2);
}

.login-box h2{
    text-align:center;
    margin-bottom:20px;
    color:#1e293b;
}

.error{
    color:red;
    text-align:center;
    margin-bottom:15px;
    font-weight:bold;
}
.login-box form{
    width:100%;
}

.login-box input{
    width:100%;
}

.login-box .btn{
    width:100%;
}
</style>

</head>
<body>

<div class="navbar">

    <h2>🎬 Movie Ticket Booking System</h2>

</div>

<div class="login-box">

    <h2>Admin Login</h2>

    <%
    if(request.getParameter("error") != null){
    %>

        <div class="error">
            Invalid Username or Password!
        </div>

    <%
    }
    %>

    <form action="login" method="post">

        <label>Username</label>

        <input type="text"
               name="username"
               placeholder="Enter Username"
               required>

        <label>Password</label>

        <input type="password"
               name="password"
               placeholder="Enter Password"
               required>

        <input type="submit"
               value="Login"
               class="btn">

    </form>

</div>

<div class="footer">

    © 2026 Movie Ticket Booking System | All Rights Reserved

</div>

</body>
</html>