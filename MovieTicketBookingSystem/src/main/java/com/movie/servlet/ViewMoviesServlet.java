package com.movie.servlet;

import java.io.IOException;
import java.util.List;

import com.movie.dao.MovieDAO;
import com.movie.model.Movie;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewMovies")
public class ViewMoviesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ViewMoviesServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            MovieDAO dao = new MovieDAO();

            List<Movie> movieList = dao.getAllMovies();

            request.setAttribute("movieList", movieList);

            RequestDispatcher rd = request.getRequestDispatcher("viewMovies.jsp");
            rd.forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();
            response.sendRedirect("dashboard.jsp");
        }
    }
}