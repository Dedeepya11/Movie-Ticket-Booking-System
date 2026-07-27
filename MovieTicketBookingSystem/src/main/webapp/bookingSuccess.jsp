<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Booking Successful</title>

<link rel="stylesheet" href="css/style.css">

<style>

.ticket{

width:500px;

margin:50px auto;

background:white;

padding:30px;

border-radius:15px;

box-shadow:0 5px 15px rgba(0,0,0,.3);

text-align:center;

}

.ticket h1{

color:green;

}

.ticket a{

display:inline-block;

margin:15px;

padding:12px 25px;

background:#0d6efd;

color:white;

text-decoration:none;

border-radius:8px;

}

.ticket a:hover{

background:#084298;

}

</style>

</head>

<body>

<div class="ticket">

<h1>✅ Booking Successful</h1>

<h3>Your ticket has been booked successfully.</h3>

<br>

<a href="viewBookings">

View My Bookings

</a>

<a href="viewMovies">

Book Another Ticket

</a>
<a href="#" onclick="window.print()">

Print Ticket

</a>

</div>

</body>

</html>