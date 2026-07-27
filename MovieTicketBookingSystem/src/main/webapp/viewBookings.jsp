<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.movie.model.Admin"%>
<%@ page import="com.movie.model.Booking"%>

<%
Admin admin = (Admin)session.getAttribute("admin");

if(admin == null){
    response.sendRedirect("login.jsp");
    return;
}

List<Booking> bookingList =
(List<Booking>)request.getAttribute("bookingList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Bookings</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="navbar">

    <h2>🎬 Movie Ticket Booking System</h2>

    <div>

        <a href="dashboard.jsp">Dashboard</a>
        <a href="viewMovies">Movies</a>
        <a href="logout">Logout</a>

    </div>

</div>

<div class="container">

<a href="dashboard.jsp" class="back-btn">← Back</a>

<div class="card">

<h2>Booking Details</h2>

<%
if(request.getParameter("error")!=null){
%>

<p style="color:red;text-align:center;">
Operation Failed!
</p>

<%
}
%>

<table>

<tr>

<th>Booking ID</th>
<th>Customer Name</th>
<th>Mobile</th>
<th>Movie ID</th>
<th>Seat Numbers</th>
<th>Tickets</th>
<th>Total Amount</th>
<th>Booking Date</th>
<th>Action</th>

</tr>

<%

if(bookingList!=null && !bookingList.isEmpty()){

for(Booking booking : bookingList){

%>

<tr>

<td><%=booking.getBookingId()%></td>

<td><%=booking.getCustomerName()%></td>

<td><%=booking.getMobile()%></td>

<td><%=booking.getMovieId()%></td>

<td><%=booking.getSeatNumbers()%></td>

<td><%=booking.getNumberOfTickets()%></td>

<td>₹ <%=booking.getTotalAmount()%></td>

<td><%=booking.getBookingDate()%></td>

<td>

<a class="delete"
href="cancelBooking?bookingId=<%=booking.getBookingId()%>"
onclick="return confirm('Are you sure you want to cancel this booking?');">

Cancel

</a>

</td>

</tr>

<%

}

}
else{

%>

<tr>

<td colspan="9">

No Bookings Available

</td>

</tr>

<%

}

%>

</table>

</div>

</div>

<div class="footer">

© 2026 Movie Ticket Booking System | All Rights Reserved

</div>

</body>
</html>