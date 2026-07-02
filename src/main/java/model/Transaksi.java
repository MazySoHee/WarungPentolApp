package model;

import java.util.Date;

public class Transaksi {
    private int id;
    private Pengguna pengguna;
    private MenuMakanan menu;
    private Date tanggal;
    private int jumlahBeli;
    private double totalHarga;

    // Constructor kosong
    public Transaksi() {
    }

    // Constructor dengan semua parameter
    public Transaksi(int id, Pengguna pengguna, MenuMakanan menu, 
                     Date tanggal, int jumlahBeli, double totalHarga) {
        this.id = id;
        this.pengguna = pengguna;
        this.menu = menu;
        this.tanggal = tanggal;
        this.jumlahBeli = jumlahBeli;
        this.totalHarga = totalHarga;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public Pengguna getPengguna() { return pengguna; }
    public void setPengguna(Pengguna pengguna) { this.pengguna = pengguna; }
    
    public MenuMakanan getMenu() { return menu; }
    public void setMenu(MenuMakanan menu) { this.menu = menu; }
    
    public Date getTanggal() { return tanggal; }
    public void setTanggal(Date tanggal) { this.tanggal = tanggal; }
    
    public int getJumlahBeli() { return jumlahBeli; }
    public void setJumlahBeli(int jumlahBeli) { this.jumlahBeli = jumlahBeli; }
    
    public double getTotalHarga() { return totalHarga; }
    public void setTotalHarga(double totalHarga) { this.totalHarga = totalHarga; }
}