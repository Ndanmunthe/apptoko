package com.example.apptoko;

public class KeuntunganModel {
    private String tanggal;
    private double jumlah;

    public KeuntunganModel(String tanggal, double jumlah) {
        this.tanggal = tanggal;
        this.jumlah = jumlah;
    }

    public String getTanggal() {
        return tanggal;
    }

    public double getJumlah() {
        return jumlah;
    }
}
