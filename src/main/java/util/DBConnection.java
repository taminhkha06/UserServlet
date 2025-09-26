/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package util;

import java.sql.Connection;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=demodb;encrypt=false";
    private static final String USER = "sa";
    private static final String PASS = "120106";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            con = java.sql.DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Kết nối SQL Server thành công!");
        } catch (Exception e) {
            System.out.println("❌ Lỗi kết nối SQL Server!");
            e.printStackTrace();
        }
        return con;
    }

    // Hàm main để test riêng
    public static void main(String[] args) {
        getConnection();
    }
}

