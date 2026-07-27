<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.movie.model.Admin" %>

<%
Admin admin = (Admin)session.getAttribute("admin");

if(admin == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Movie</title>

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

    <a href="dashboard.jsp" class="back-btn">← Back to Dashboard</a>

    <div class="card">

        <h2>Add New Movie</h2>

        <%
        if(request.getParameter("error") != null){
        %>

        <p style="color:red;text-align:center;">
            Unable to add movie!
        </p>

        <%
        }
        %>

            <form action="addMovie" method="post" enctype="multipart/form-data">
            <label>Movie Name</label>
            <input type="text"
                   name="movieName"
                   required>

            <label>Language</label>
            <select name="language" required>

                <option value="">Select Language</option>
                <option>Telugu</option>
                <option>Hindi</option>
                <option>English</option>
                <option>Tamil</option>
                <option>Kannada</option>
                <option>Malayalam</option>

            </select>

            <label>Genre</label>

            <select name="genre" required>

                <option value="">Select Genre</option>
                <option>Action</option>
                <option>Comedy</option>
                <option>Romance</option>
                <option>Thriller</option>
                <option>Horror</option>
                <option>Drama</option>
                <option>Sci-Fi</option>

            </select>

            <label>Duration</label>

            <input type="text"
                   name="duration"
                   placeholder="Example : 2h 45m"
                   required>

            <label>Show Date</label>

            <input type="date"
                   name="showDate"
                   required>

            <label>Show Time</label>

            <input type="time"
                   name="showTime"
                   required>

            <label>Ticket Price (₹)</label>

            <input type="number"
                   name="ticketPrice"
                   min="1"
                   step="0.01"
                   required>

            <label>Total Seats</label>

            <input type="number"
                   name="totalSeats"
                   min="1"
                   required>

           
            <label>Movie Poster</label>

            <input type="file"
                   name="poster"
                   accept="image/*"
                   required>
            <input type="submit"
                   value="Add Movie"
                   class="btn">

        </form>

    </div>

</div>

<div class="footer">

    © 2026 Movie Ticket Booking System

</div>

</body>
</html>