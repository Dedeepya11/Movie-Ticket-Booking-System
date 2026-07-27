package com.movie.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.movie.model.Seat;
import com.movie.util.DBConnection;

public class SeatDAO {

    // Create Seats for New Movie
    public void createSeats(int movieId, int totalSeats) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO seat(movie_id,seat_no,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            int count = 0;

            for(char row='A'; row<='J' && count<totalSeats; row++) {

                for(int col=1; col<=10 && count<totalSeats; col++) {

                    ps.setInt(1, movieId);
                    ps.setString(2, row + String.valueOf(col));
                    ps.setString(3, "Available");

                    ps.executeUpdate();

                    count++;
                }
            }

            ps.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Get Seats By Movie
    public List<Seat> getSeatsByMovie(int movieId) {

        List<Seat> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM seat WHERE movie_id=? ORDER BY seat_no";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, movieId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Seat seat = new Seat();

                seat.setSeatId(rs.getInt("seat_id"));
                seat.setMovieId(rs.getInt("movie_id"));
                seat.setSeatNo(rs.getString("seat_no"));
                seat.setStatus(rs.getString("status"));

                list.add(seat);
            }

            rs.close();
            ps.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Book Seats
    public void bookSeats(int movieId, String[] seats) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE seat SET status='Booked' WHERE movie_id=? AND seat_no=?";

            PreparedStatement ps = con.prepareStatement(sql);

            for(String seat : seats) {

                ps.setInt(1, movieId);
                ps.setString(2, seat.trim());

                ps.executeUpdate();
            }

            ps.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Cancel Seats
    public void cancelSeats(int movieId, String[] seats) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE seat SET status='Available' WHERE movie_id=? AND seat_no=?";

            PreparedStatement ps = con.prepareStatement(sql);

            for(String seat : seats) {

                ps.setInt(1, movieId);
                ps.setString(2, seat.trim());

                ps.executeUpdate();
            }

            ps.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

}