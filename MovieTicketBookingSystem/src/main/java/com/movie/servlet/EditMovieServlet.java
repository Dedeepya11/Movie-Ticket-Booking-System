package com.movie.servlet;

import java.io.IOException;

import com.movie.dao.MovieDAO;
import com.movie.model.Movie;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editMovie")
public class EditMovieServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public EditMovieServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int movieId = Integer.parseInt(request.getParameter("movieId"));

            MovieDAO dao = new MovieDAO();
            Movie movie = dao.getMovieById(movieId);

            request.setAttribute("movie", movie);

            RequestDispatcher rd = request.getRequestDispatcher("editMovie.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewMovies");
        }
    }
}