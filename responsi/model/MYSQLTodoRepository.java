/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.model;

/**
 *
 * @author Lab Informatika
 */

import com.pbo.responsi.config.DatabaseConnection;
import com.pbo.responsi.dto.CartItemDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MYSQLTodoRepository implements CartRepository{

    public List<CartItemDTO>getALL() {
        List<CartItemDTO> tasks = new ArrayList();
        String sql = "SELECT * FROM todo";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tasks.add(new CartItemDTO(rs.getString("nama"),rs.getInt("harga"),rs.getInt("jumlah")));
            }
        } catch (SQLException e) {
                e.printStackTrace();
        }
        return tasks;
    }
    
    public Boolean insert(CartItemDTO cartItemDTO){
        String sql = "INSERT INTO todo (nama, harga, jumlah) VALUES (?,?,?)";
        try(Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, CartItemDTO.getNama());
            pstmt.setString(2, CartItemDTO.getHarga());
            pstmt.setString(3, CartItemDTO.getJumlah());
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Boolean update(CartItemDTO cartItemDTO) {
        String sql = "UPDATE todo SET harga = ?, jumlah = ? WHERE nama = ?";
        try(Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, CartItemDTO.getNama());
            pstmt.setString(2, CartItemDTO.getHarga());
            pstmt.setString(3, CartItemDTO.getJumlah());
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Boolean deleteByNama(CartItemDTO cartItemDTO) {
        String sql = "DELETE FROM todo WHERE nama = ?";
        try(Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, CartItemDTO.getNama());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    
    
    private final List<CartItemDTO> cartList = new ArrayList<>();
    
    public MYSQLTodoRepository() {
        // Data awal untuk testing fungsionalitas GUI
        cartList.add(new CartItemDTO("Laptop ROG", 15000000, 1));
        cartList.add(new CartItemDTO("Mouse Wireless", 250000, 2));
    }
    
    @Override
    public List<CartItemDTO> findAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void save(CartItemDTO item) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateQuantity(String name, int newQty) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(String name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
 
    
}
