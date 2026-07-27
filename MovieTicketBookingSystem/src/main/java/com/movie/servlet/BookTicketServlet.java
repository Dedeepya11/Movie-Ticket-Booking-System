package com.movie.servlet;

import java.io.IOException;
import java.sql.Date;

import com.movie.dao.BookingDAO;
import com.movie.dao.MovieDAO;
import com.movie.dao.SeatDAO;
import com.movie.model.Booking;
import com.movie.model.Movie;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookTicket")
public class BookTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int movieId = Integer.parseInt(request.getParameter("movieId"));
            String customerName = request.getParameter("customerName");
            String mobile = request.getParameter("mobile");
            String seatNumbers = request.getParameter("seatNumbers");
            int numberOfTickets = Integer.parseInt(request.getParameter("numberOfTickets"));

            // Validate seat selection
            if (seatNumbers == null || seatNumbers.trim().isEmpty() || numberOfTickets <= 0) {
                response.sendRedirect("seatSelection.jsp?movieId=" + movieId + "&error=Please Select Seats");
                return;
            }

            MovieDAO movieDAO = new MovieDAO();

            Movie movie = movieDAO.getMovieById(movieId);

            if (movie == null) {
                response.sendRedirect("viewMovies");
                return;
            }

            double ticketPrice = movie.getTicketPrice();
            double totalAmount = ticketPrice * numberOfTickets;

            Booking booking = new Booking();
            booking.setMovieId(movieId);
            booking.setCustomerName(customerName);
            booking.setMobile(mobile);
            booking.setSeatNumbers(seatNumbers);
            booking.setNumberOfTickets(numberOfTickets);
            booking.setTotalAmount(totalAmount);
            booking.setBookingDate(new Date(System.currentTimeMillis()));

            BookingDAO bookingDAO = new BookingDAO();

            boolean status = bookingDAO.addBooking(booking);

            if (status) {

                // Update Seat Status
                SeatDAO seatDAO = new SeatDAO();
                seatDAO.bookSeats(movieId, seatNumbers.split(","));

                // Update Available Seats
                movieDAO.updateAvailableSeats(movieId, numberOfTickets);

                response.sendRedirect("bookingSuccess.jsp");

            } else {

                response.sendRedirect("seatSelection.jsp?movieId=" + movieId + "&error=Booking Failed");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("viewMovies");

        }

    }

}