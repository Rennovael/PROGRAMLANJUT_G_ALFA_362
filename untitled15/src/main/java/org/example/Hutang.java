package org.example;

import java.time.LocalDate;

public class Hutang {
    private String namaTeman;
    private int jumlah;
    private String status;
    private LocalDate tanggal;

    public Hutang(String namaTeman, int jumlah, String status, LocalDate tanggal) {
        this.namaTeman = namaTeman;
        this.jumlah = jumlah;
        this.status = status;
        this.tanggal = tanggal;
    }

    public String getNamaTeman() { return namaTeman; }
    public int getJumlah() { return jumlah; }
    public String getStatus() { return status; }
    public LocalDate getTanggal() { return tanggal; }

    public void setNamaTeman(String namaTeman) { this.namaTeman = namaTeman; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public void setStatus(String status) { this.status = status; }
}
