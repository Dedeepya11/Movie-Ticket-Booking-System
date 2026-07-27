<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.movie.model.Admin"%>
<%@ page import="com.movie.model.Movie"%>

<%
Admin admin = (Admin)session.getAttribute("admin");

if(admin == null){
    response.sendRedirect("login.jsp");
    return;
}

List<Movie> movieList = (List<Movie>)request.getAttribute("movieList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Movies</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="navbar">

    <h2>🎬 Movie Ticket Booking System</h2>

    <div>

        <a href="dashboard.jsp">Dashboard</a>
        <a href="addMovie.jsp">Add Movie</a>
        <a href="viewBookings">Bookings</a>
        <a href="logout">Logout</a>

    </div>

</div>

<div class="container">

<a href="dashboard.jsp" class="back-btn">← Back</a>

<div class="card">

<h2>Available Movies</h2>

<%
if(request.getParameter("error")!=null){
%>

<p style="color:red;text-align:center;">
Operation Failed!
</p>

<%
}
%>
<div class="search-box">

    <input type="text"
           id="searchMovie"
           placeholder="🔍 Search Movie...">

</div>
<div class="movie-container">

<%
if(movieList!=null && !movieList.isEmpty()){

for(Movie movie : movieList){
%>

<div class="movie-card"
     data-name="<%=movie.getMovieName().toLowerCase()%>">
<img src="posters/<%=movie.getPoster()%>" alt="Poster">

<h3><%=movie.getMovieName()%></h3>

<p><b>Language :</b> <%=movie.getLanguage()%></p>

<p><b>Genre :</b> <%=movie.getGenre()%></p>

<p><b>Duration :</b> <%=movie.getDuration()%></p>

<p><b>Date :</b> <%=movie.getShowDate()%></p>

<p><b>Time :</b> <%=movie.getShowTime()%></p>

<p><b>Price :</b> ₹<%=movie.getTicketPrice()%></p>

<p><b>Seats :</b>
<%=movie.getAvailableSeats()%> /
<%=movie.getTotalSeats()%>
</p>

<div class="buttons">

<a class="edit-btn"
href="editMovie?movieId=<%=movie.getMovieId()%>">

Edit

</a>

<a class="delete-btn"
href="deleteMovie?movieId=<%=movie.getMovieId()%>"
onclick="return confirm('Delete this movie?')">

Delete

</a>

<a class="book-btn"
href="seatSelection.jsp?movieId=<%=movie.getMovieId()%>">

Book Ticket

</a>

</div>

</div>

<%
}
}
else{
%>

<h2>No Movies Available</h2>

<%
}
%>

</div>

</div>

</div>

<div class="footer">

© 2026 Movie Ticket Booking System | All Rights Reserved

</div>
<script>

const search=document.getElementById("searchMovie");

const cards=document.querySelectorAll(".movie-card");

search.addEventListener("keyup",function(){

    let value=this.value.toLowerCase();

    cards.forEach(function(card){

        let movieName=card.dataset.name;

        if(movieName.includes(value)){

            card.style.display="block";

        }else{

            card.style.display="none";

        }

    });

});

</script>
</body>
</html>