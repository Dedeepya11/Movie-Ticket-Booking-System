package com.movie.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.movie.model.Booking;
import com.movie.util.DBConnection;

public class BookingDAO {

    // Book Ticket
    public boolean bookTicket(Booking booking) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO booking(customer_name,mobile,movie_id,seat_numbers,number_of_tickets,total_amount,booking_date) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, booking.getCustomerName());
            ps.setString(2, booking.getMobile());
            ps.setInt(3, booking.getMovieId());
            ps.setString(4, booking.getSeatNumbers());
            ps.setInt(5, booking.getNumberOfTickets());
            ps.setDouble(6, booking.getTotalAmount());
            ps.setDate(7, booking.getBookingDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // View All Bookings
    public List<Booking> getAllBookings() {

        List<Booking> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM booking ORDER BY booking_id DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Booking booking = new Booking();

                booking.setBookingId(rs.getInt("booking_id"));
                booking.setCustomerName(rs.getString("customer_name"));
                booking.setMobile(rs.getString("mobile"));
                booking.setMovieId(rs.getInt("movie_id"));
                booking.setSeatNumbers(rs.getString("seat_numbers"));
                booking.setNumberOfTickets(rs.getInt("number_of_tickets"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingDate(rs.getDate("booking_date"));

                list.add(booking);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Cancel Booking
    public boolean cancelBooking(int bookingId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM booking WHERE booking_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
 // Get Booking By ID
    public Booking getBookingById(int bookingId) {

        Booking booking = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM booking WHERE booking_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                booking = new Booking();

                booking.setBookingId(rs.getInt("booking_id"));
                booking.setMovieId(rs.getInt("movie_id"));
                booking.setCustomerName(rs.getString("customer_name"));
                booking.setMobile(rs.getString("mobile"));
                booking.setSeatNumbers(rs.getString("seat_numbers"));
                booking.setNumberOfTickets(rs.getInt("number_of_tickets"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingDate(rs.getDate("booking_date"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return booking;
    }
 // Delete Booking
    public boolean deleteBooking(int bookingId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM booking WHERE booking_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public boolean addBooking(Booking booking) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO booking(movie_id,customer_name,mobile,seat_numbers,number_of_tickets,total_amount,booking_date) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, booking.getMovieId());
            ps.setString(2, booking.getCustomerName());
            ps.setString(3, booking.getMobile());
            ps.setString(4, booking.getSeatNumbers());
            ps.setInt(5, booking.getNumberOfTickets());
            ps.setDouble(6, booking.getTotalAmount());
            ps.setDate(7, booking.getBookingDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

}