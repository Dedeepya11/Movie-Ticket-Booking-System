package com.movie.servlet;

import java.io.IOException;
import java.util.List;

import com.movie.dao.BookingDAO;
import com.movie.model.Booking;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewBookings")
public class ViewBookingsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ViewBookingsServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            BookingDAO dao = new BookingDAO();

            List<Booking> bookingList = dao.getAllBookings();

            request.setAttribute("bookingList", bookingList);

            RequestDispatcher rd = request.getRequestDispatcher("viewBookings.jsp");
            rd.forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();
            response.sendRedirect("dashboard.jsp");
        }
    }
}