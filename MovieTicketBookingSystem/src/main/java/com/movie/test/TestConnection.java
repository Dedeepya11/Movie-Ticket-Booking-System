package com.movie.test;

import java.sql.Connection;

import com.movie.util.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            if (con != null) {
                System.out.println("==================================");
                System.out.println(" Database Connected Successfully ");
                System.out.println("==================================");
                con.close();
            } else {
                System.out.println("Database Connection Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}