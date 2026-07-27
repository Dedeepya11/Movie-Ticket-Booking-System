<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.movie.model.Admin"%>
<%@ page import="com.movie.dao.DashboardDAO"%>
<%@ page import="java.util.List"%>
<%@ page import="com.movie.dao.MovieDAO"%>
<%@ page import="com.movie.model.Movie"%>
<%
Admin admin = (Admin) session.getAttribute("admin");

if(admin == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="navbar">

    <h2>🎬 Movie Ticket Booking System</h2>

    <div>
        <a href="dashboard.jsp">Home</a>
        <a href="logout">Logout</a>
    </div>

</div>
<%
DashboardDAO dao = new DashboardDAO();

int totalMovies = dao.getTotalMovies();

int totalBookings = dao.getTotalBookings();

double revenue = dao.getTotalRevenue();

int seats = dao.getAvailableSeats();
%>
<%
MovieDAO movieDAO = new MovieDAO();
List<Movie> movieList = movieDAO.getAllMovies();
%>
<div class="container">

    <h1>Welcome, <%= admin.getUsername() %></h1>

       <div class="dashboard">

    <div class="card-box">
        <h2>➕</h2>
        <h3>Add Movie</h3>
        <p>Add new movies with show details.</p>
        <a href="addMovie.jsp" class="btn">Open</a>
    </div>

    <div class="card-box">
        <h2>🎥</h2>
        <h3>View Movies</h3>
        <p>View, Edit and Delete movies.</p>
        <a href="viewMovies" class="btn">Open</a>
    </div>

    <div class="card-box">
        <h2>🎟</h2>
        <h3>Book Ticket</h3>
        <p>Select seats and book tickets.</p>
        <a href="viewMovies" class="btn">Open</a>
    </div>

    <div class="card-box">
        <h2>📋</h2>
        <h3>View Bookings</h3>
        <p>View all booked tickets.</p>
        <a href="viewBookings" class="btn">Open</a>
    </div>

    <div class="card-box">
        <h2>🚪</h2>
        <h3>Logout</h3>
        <p>Logout from the application.</p>
        <a href="logout" class="btn">Logout</a>
    </div>

</div>
   <div class="dashboard">

<div class="card-box">

<h2><%=totalMovies%></h2>

<p>Total Movies</p>

</div>

<div class="card-box">

<h2><%=totalBookings%></h2>

<p>Total Bookings</p>

</div>

<div class="card-box">

<h2>₹<%=revenue%></h2>

<p>Total Revenue</p>

</div>

<div class="card-box">

<h2><%=seats%></h2>

<p>Available Seats</p>

</div>

</div>
<div class="slider">

<%
for(Movie movie : movieList){
%>

<div class="slide fade">

<img src="posters/<%=movie.getPoster()%>">

<div class="caption">

<h2><%=movie.getMovieName()%></h2>

<p>
<%=movie.getGenre()%> |
<%=movie.getLanguage()%>
</p>

</div>

</div>

<%
}
%>

</div>

</div>

<div class="footer">

    © 2026 Movie Ticket Booking System | All Rights Reserved

</div>
<script>

let slideIndex=0;

showSlides();

function showSlides(){

let slides=document.getElementsByClassName("slide");

for(let i=0;i<slides.length;i++){

slides[i].style.display="none";

}

slideIndex++;

if(slideIndex>slides.length){

slideIndex=1;

}

slides[slideIndex-1].style.display="block";

setTimeout(showSlides,3000);

}

</script>
</body>
</html>