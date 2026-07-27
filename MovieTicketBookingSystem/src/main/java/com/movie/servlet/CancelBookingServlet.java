package com.movie.servlet;

import java.io.IOException;

import com.movie.dao.BookingDAO;
import com.movie.dao.MovieDAO;
import com.movie.dao.SeatDAO;
import com.movie.model.Booking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cancelBooking")
public class CancelBookingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public CancelBookingServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int bookingId = Integer.parseInt(request.getParameter("bookingId"));

            BookingDAO bookingDAO = new BookingDAO();

            // Get booking details before deleting
            Booking booking = bookingDAO.getBookingById(bookingId);

            if (booking != null) {

                int movieId = booking.getMovieId();

                int tickets = booking.getNumberOfTickets();

                String seatNumbers = booking.getSeatNumbers();

                // Make seats available again
                SeatDAO seatDAO = new SeatDAO();
                seatDAO.cancelSeats(movieId, seatNumbers.split(","));

                // Increase available seats
                MovieDAO movieDAO = new MovieDAO();
                movieDAO.increaseAvailableSeats(movieId, tickets);

                // Delete booking
                bookingDAO.deleteBooking(bookingId);
            }

            response.sendRedirect("viewBookings");

        } catch (Exception e) {

            e.printStackTrace();
            response.sendRedirect("viewBookings?error=1");

        }
    }
}