package com.movie.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.movie.model.Movie;
import com.movie.util.DBConnection;

public class MovieDAO {

    // Add Movie
    public boolean addMovie(Movie movie) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO movie(movie_name,language,genre,duration,show_date,show_time,ticket_price,total_seats,available_seats,poster) VALUES(?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getLanguage());
            ps.setString(3, movie.getGenre());
            ps.setString(4, movie.getDuration());
            ps.setDate(5, movie.getShowDate());
            ps.setTime(6, movie.getShowTime());
            ps.setDouble(7, movie.getTicketPrice());
            ps.setInt(8, movie.getTotalSeats());
            ps.setInt(9, movie.getAvailableSeats());
            ps.setString(10, movie.getPoster());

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

    // View All Movies
    public List<Movie> getAllMovies() {

        List<Movie> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM movie ORDER BY movie_id DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Movie movie = new Movie();

                movie.setMovieId(rs.getInt("movie_id"));
                movie.setMovieName(rs.getString("movie_name"));
                movie.setLanguage(rs.getString("language"));
                movie.setGenre(rs.getString("genre"));
                movie.setDuration(rs.getString("duration"));
                movie.setShowDate(rs.getDate("show_date"));
                movie.setShowTime(rs.getTime("show_time"));
                movie.setTicketPrice(rs.getDouble("ticket_price"));
                movie.setTotalSeats(rs.getInt("total_seats"));
                movie.setAvailableSeats(rs.getInt("available_seats"));
                movie.setPoster(rs.getString("poster"));

                list.add(movie);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Get Movie By ID
    public Movie getMovieById(int movieId) {

        Movie movie = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM movie WHERE movie_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, movieId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                movie = new Movie();

                movie.setMovieId(rs.getInt("movie_id"));
                movie.setMovieName(rs.getString("movie_name"));
                movie.setLanguage(rs.getString("language"));
                movie.setGenre(rs.getString("genre"));
                movie.setDuration(rs.getString("duration"));
                movie.setShowDate(rs.getDate("show_date"));
                movie.setShowTime(rs.getTime("show_time"));
                movie.setTicketPrice(rs.getDouble("ticket_price"));
                movie.setTotalSeats(rs.getInt("total_seats"));
                movie.setAvailableSeats(rs.getInt("available_seats"));
                movie.setPoster(rs.getString("poster"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return movie;
    }

    // Update Movie
    public boolean updateMovie(Movie movie) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE movie SET movie_name=?,language=?,genre=?,duration=?,show_date=?,show_time=?,ticket_price=?,total_seats=?,available_seats=?,poster=? WHERE movie_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getLanguage());
            ps.setString(3, movie.getGenre());
            ps.setString(4, movie.getDuration());
            ps.setDate(5, movie.getShowDate());
            ps.setTime(6, movie.getShowTime());
            ps.setDouble(7, movie.getTicketPrice());
            ps.setInt(8, movie.getTotalSeats());
            ps.setInt(9, movie.getAvailableSeats());
            ps.setString(10, movie.getPoster());
            ps.setInt(11, movie.getMovieId());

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

    // Delete Movie
    public boolean deleteMovie(int movieId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM movie WHERE movie_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, movieId);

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
 // Reduce Available Seats After Booking
    public boolean updateAvailableSeats(int movieId, int tickets) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE movie SET available_seats = available_seats - ? WHERE movie_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, tickets);
            ps.setInt(2, movieId);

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
 // Increase Available Seats After Cancel Booking
    public boolean increaseAvailableSeats(int movieId, int tickets) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE movie SET available_seats = available_seats + ? WHERE movie_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, tickets);
            ps.setInt(2, movieId);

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