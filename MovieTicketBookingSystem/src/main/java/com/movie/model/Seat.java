package com.movie.model;

public class Seat {

    private int seatId;
    private int movieId;
    private String seatNo;
    private String status;

    public Seat() {
    }

    public Seat(int seatId, int movieId, String seatNo, String status) {
        this.seatId = seatId;
        this.movieId = movieId;
        this.seatNo = seatNo;
        this.status = status;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}