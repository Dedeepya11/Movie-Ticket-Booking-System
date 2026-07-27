package com.movie.servlet;

import java.io.IOException;

import com.movie.dao.MovieDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteMovie")
public class DeleteMovieServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public DeleteMovieServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int movieId = Integer.parseInt(request.getParameter("movieId"));

            MovieDAO dao = new MovieDAO();

            boolean status = dao.deleteMovie(movieId);

            if (status) {
                response.sendRedirect("viewMovies");
            } else {
                response.sendRedirect("viewMovies?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewMovies?error=1");
        }
    }
}