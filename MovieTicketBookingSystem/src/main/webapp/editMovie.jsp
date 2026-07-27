<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.movie.model.Admin"%>
<%@ page import="com.movie.model.Movie"%>

<%
Admin admin = (Admin)session.getAttribute("admin");

if(admin == null){
    response.sendRedirect("login.jsp");
    return;
}

Movie movie = (Movie)request.getAttribute("movie");

if(movie == null){
    response.sendRedirect("viewMovies");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Movie</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="navbar">

    <h2>🎬 Movie Ticket Booking System</h2>

    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="viewMovies">View Movies</a>
        <a href="logout">Logout</a>
    </div>

</div>

<div class="container">

    <a href="viewMovies" class="back-btn">← Back</a>

    <div class="card">

        <h2>Edit Movie</h2>

        <%
        if(request.getParameter("error") != null){
        %>

        <p style="color:red;text-align:center;">
            Movie Update Failed!
        </p>

        <%
        }
        %>

        <form action="updateMovie" method="post">

            <input type="hidden"
                   name="movieId"
                   value="<%=movie.getMovieId()%>">

            <label>Movie Name</label>

            <input type="text"
                   name="movieName"
                   value="<%=movie.getMovieName()%>"
                   required>

            <label>Language</label>

            <input type="text"
                   name="language"
                   value="<%=movie.getLanguage()%>"
                   required>

            <label>Genre</label>

            <input type="text"
                   name="genre"
                   value="<%=movie.getGenre()%>"
                   required>

            <label>Duration</label>

            <input type="text"
                   name="duration"
                   value="<%=movie.getDuration()%>"
                   required>

            <label>Show Date</label>

            <input type="date"
                   name="showDate"
                   value="<%=movie.getShowDate()%>"
                   required>

            <label>Show Time</label>

            <input type="time"
                   name="showTime"
                   value="<%=movie.getShowTime().toString().substring(0,5)%>"
                   required>

            <label>Ticket Price</label>

            <input type="number"
                   step="0.01"
                   name="ticketPrice"
                   value="<%=movie.getTicketPrice()%>"
                   required>

            <label>Total Seats</label>

            <input type="number"
                   name="totalSeats"
                   value="<%=movie.getTotalSeats()%>"
                   required>

            <label>Available Seats</label>

            <input type="number"
                   name="availableSeats"
                   value="<%=movie.getAvailableSeats()%>"
                   required>

            <input type="submit"
                   value="Update Movie"
                   class="btn">

        </form>

    </div>

</div>

<div class="footer">

    © 2026 Movie Ticket Booking System

</div>

</body>
</html>