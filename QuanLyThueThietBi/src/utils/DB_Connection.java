/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
    private static final String URL = "jdbc:mysql://localhost:3306/quanly_thuetb?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASS = "";
    
    public static Connection getConnection () throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    public static void main (String[] args) {
        try (Connection con = getConnection()) {
            if (con != null) {
                System.out.println("Kết nối SQL thành công!!!");
            }
        } catch (SQLException e) {
            System.out.println("Kết nối không thành công: " + e.getMessage());
        } 
    }
}
