<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.movie.model.Admin"%>
<%@ page import="com.movie.model.Movie"%>
<%@ page import="com.movie.model.Seat"%>
<%@ page import="com.movie.dao.MovieDAO"%>
<%@ page import="com.movie.dao.SeatDAO"%>

<%
Admin admin=(Admin)session.getAttribute("admin");

if(admin==null){
    response.sendRedirect("login.jsp");
    return;
}

String id=request.getParameter("movieId");

if(id==null){
    response.sendRedirect("viewMovies");
    return;
}

MovieDAO movieDAO=new MovieDAO();

Movie movie=movieDAO.getMovieById(Integer.parseInt(id));

if(movie==null){
    response.sendRedirect("viewMovies");
    return;
}

SeatDAO seatDAO=new SeatDAO();

List<Seat> seatList=seatDAO.getSeatsByMovie(movie.getMovieId());

%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Seat Selection</title>

<link rel="stylesheet" href="css/style.css">

<style>

.screen{

width:500px;

margin:20px auto;

padding:15px;

background:#d9d9d9;

text-align:center;

font-size:22px;

font-weight:bold;

border-radius:50%;

box-shadow:0px 4px 10px gray;

}

.seat-grid{

display:grid;

grid-template-columns:repeat(10,55px);

gap:12px;

justify-content:center;

margin-top:30px;

}

.seat{

width:55px;

height:55px;

line-height:55px;

text-align:center;

font-weight:bold;

border-radius:8px;

cursor:pointer;

color:white;

transition:0.3s;

}

.available{

background:#16a34a;

}

.available:hover{

transform:scale(1.1);

}

.booked{

background:#dc2626;

pointer-events:none;

opacity:.6;

}

.selected{

background:#2563eb !important;

}

.legend{

display:flex;

justify-content:center;

gap:40px;

margin:25px;

font-size:18px;

}

.legend div{

display:flex;

align-items:center;

gap:8px;

}

.box{

width:25px;

height:25px;

border-radius:5px;

}

.summary{

width:500px;

margin:auto;

font-size:20px;

line-height:40px;

}

</style>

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

<a href="viewMovies" class="back-btn">← Back</a>

<div class="card">

<h2 align="center">Seat Selection</h2>

<h3 align="center">

<%=movie.getMovieName()%>

</h3>

<p align="center">

Language :

<%=movie.getLanguage()%>

|

Price :

₹<%=movie.getTicketPrice()%>

|

Available Seats :

<%=movie.getAvailableSeats()%>

</p>

<div class="screen">

SCREEN

</div>

<div class="legend">

<div>

<div class="box" style="background:#16a34a;"></div>

Available

</div>

<div>

<div class="box" style="background:#dc2626;"></div>

Booked

</div>

<div>

<div class="box" style="background:#2563eb;"></div>

Selected

</div>

</div>

<div class="seat-grid">
<%
for(Seat seat : seatList){

String css="available";

if(seat.getStatus().equalsIgnoreCase("Booked")){

css="booked";

}
%>

<div

class="seat <%=css%>"

data-seat="<%=seat.getSeatNo()%>">

<%=seat.getSeatNo()%>

</div>

<%
}
%>

</div>

<form action="bookTicket" method="post">

<input type="hidden"

name="movieId"

value="<%=movie.getMovieId()%>">

<input type="hidden"

id="seatNumbers"

name="seatNumbers">

<input type="hidden"

id="numberOfTickets"

name="numberOfTickets">

<label>Customer Name</label>

<input type="text"

name="customerName"

required>

<label>Mobile Number</label>

<input type="text"

name="mobile"

maxlength="10"

required>

<div class="summary">

Selected Seats :

<span id="seatDisplay">

None

</span>

<br>

Tickets :

<span id="ticketCount">

0

</span>

<br>

Total :

₹<span id="totalAmount">

0

</span>

</div>
<br><br>

<input type="submit"
       class="btn"
       value="Book Ticket">

</form>

</div>

</div>

<div class="footer">

© 2026 Movie Ticket Booking System | All Rights Reserved

</div>

<script>

const seats = document.querySelectorAll(".available");

let selected = [];

const ticketPrice = <%=movie.getTicketPrice()%>;

seats.forEach(function(seat){

    seat.addEventListener("click", function(){

        this.classList.toggle("selected");

        const seatNo = this.dataset.seat;

        if(selected.includes(seatNo)){

            selected = selected.filter(function(s){
                return s != seatNo;
            });

        }else{

            selected.push(seatNo);

        }

        document.getElementById("seatDisplay").innerHTML =
            selected.length > 0 ? selected.join(", ") : "None";

        document.getElementById("ticketCount").innerHTML =
            selected.length;

        document.getElementById("totalAmount").innerHTML =
            selected.length * ticketPrice;

        document.getElementById("seatNumbers").value =
            selected.join(",");

        document.getElementById("numberOfTickets").value =
            selected.length;

    });

});

document.querySelector("form").addEventListener("submit", function(e){

    if(selected.length == 0){

        alert("Please select at least one seat.");

        e.preventDefault();

    }

});

</script>

</body>
</html>