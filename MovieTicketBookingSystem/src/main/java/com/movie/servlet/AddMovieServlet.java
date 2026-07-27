package com.movie.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.io.File;

import com.movie.dao.MovieDAO;
import com.movie.dao.SeatDAO;
import com.movie.model.Movie;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;

@WebServlet("/addMovie")
@MultipartConfig
public class AddMovieServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public AddMovieServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String movieName = request.getParameter("movieName");
            String language = request.getParameter("language");
            String genre = request.getParameter("genre");
            String duration = request.getParameter("duration");
            Part filePart = request.getPart("poster");

            String fileName = filePart.getSubmittedFileName();
            String uploadPath = getServletContext().getRealPath("") + "posters";

            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdir();
            }

            filePart.write(uploadPath + File.separator + fileName);
            Date showDate = Date.valueOf(request.getParameter("showDate"));
            Time showTime = Time.valueOf(request.getParameter("showTime") + ":00");

            double ticketPrice = Double.parseDouble(request.getParameter("ticketPrice"));
            int totalSeats = Integer.parseInt(request.getParameter("totalSeats"));
           

            Movie movie = new Movie();

            movie.setMovieName(movieName);
            movie.setLanguage(language);
            movie.setGenre(genre);
            movie.setDuration(duration);
            movie.setShowDate(showDate);
            movie.setShowTime(showTime);
            movie.setTicketPrice(ticketPrice);
            movie.setTotalSeats(totalSeats);
            movie.setAvailableSeats(totalSeats);
            movie.setPoster(fileName);


            MovieDAO dao = new MovieDAO();

            boolean status = dao.addMovie(movie);

            if(status){

                Movie latestMovie = dao.getAllMovies().get(0);

                SeatDAO seatDAO = new SeatDAO();

                seatDAO.createSeats(
                        latestMovie.getMovieId(),
                        latestMovie.getTotalSeats()
                );

                response.sendRedirect("viewMovies");

            }else{

                response.sendRedirect("addMovie.jsp?error=1");
            }
            

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addMovie.jsp?error=1");
        }
    }
}