package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    // URL mengarah ke localhost dan database bernama db_warung
    private final String URL = "jdbc:mysql://localhost:3306/db_warung"; 
    private final String USER = "root";
    private final String PASS = "";

    public Connection getConnection(){
        Connection con = null;
        try {
            // Memanggil driver MySQL yang sudah kita pasang di pom.xml sebelumnya
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Mantap, Koneksi Database Berhasil!");
        } catch (ClassNotFoundException | SQLException ex) {
            System.err.println("Waduh, Koneksi Gagal: " + ex.getMessage());
        }
        return con;
    }

    // Main method ini dipakai khusus untuk mengetes koneksi saja
    public static void main(String[] args) {
        Koneksi koneksi = new Koneksi();
        koneksi.getConnection();
    }
}