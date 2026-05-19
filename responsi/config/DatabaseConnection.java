/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.config;

/**
 *
 * @author Lab Informatika
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;    

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/db_todo_responsi";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public static Connection getConnection(){
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e){
            System.out.println("Koneksi Database Gagal: " + e.getMessage());
        }
        return connection;
    }
}
