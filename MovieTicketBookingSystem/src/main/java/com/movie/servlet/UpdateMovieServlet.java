package com.movie.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

import com.movie.dao.MovieDAO;
import com.movie.model.Movie;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateMovie")
public class UpdateMovieServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public UpdateMovieServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int movieId = Integer.parseInt(request.getParameter("movieId"));
            String movieName = request.getParameter("movieName");
            String language = request.getParameter("language");
            String genre = request.getParameter("genre");
            String duration = request.getParameter("duration");

            Date showDate = Date.valueOf(request.getParameter("showDate"));
            Time showTime = Time.valueOf(request.getParameter("showTime") + ":00");

            double ticketPrice = Double.parseDouble(request.getParameter("ticketPrice"));
            int totalSeats = Integer.parseInt(request.getParameter("totalSeats"));
            int availableSeats = Integer.parseInt(request.getParameter("availableSeats"));

            Movie movie = new Movie();

            movie.setMovieId(movieId);
            movie.setMovieName(movieName);
            movie.setLanguage(language);
            movie.setGenre(genre);
            movie.setDuration(duration);
            movie.setShowDate(showDate);
            movie.setShowTime(showTime);
            movie.setTicketPrice(ticketPrice);
            movie.setTotalSeats(totalSeats);
            movie.setAvailableSeats(availableSeats);

            MovieDAO dao = new MovieDAO();

            boolean status = dao.updateMovie(movie);

            if (status) {
                response.sendRedirect("viewMovies");
            } else {
                response.sendRedirect("editMovie.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("editMovie.jsp?error=1");
        }
    }
}