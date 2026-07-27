package com.movie.model;

import java.sql.Date;

public class Booking {

    private int bookingId;
    private String customerName;
    private String mobile;
    private int movieId;
    private String seatNumbers;
    private int numberOfTickets;
    private double totalAmount;
    private Date bookingDate;

    // Default Constructor
    public Booking() {

    }

    // Parameterized Constructor
    public Booking(int bookingId, String customerName, String mobile, int movieId,
                   String seatNumbers, int numberOfTickets,
                   double totalAmount, Date bookingDate) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.mobile = mobile;
        this.movieId = movieId;
        this.seatNumbers = seatNumbers;
        this.numberOfTickets = numberOfTickets;
        this.totalAmount = totalAmount;
        this.bookingDate = bookingDate;
    }

    // Getters and Setters

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(String seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

}