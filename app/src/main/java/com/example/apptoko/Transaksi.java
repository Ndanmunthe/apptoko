package com.example.apptoko;

public class Transaksi {
    private String tanggalWaktu; // format dd/MM/yyyy HH:mm:ss
    private String jenis; // Masuk / Keluar
    private double jumlah;
    private String keterangan;

    public Transaksi(String tanggalWaktu, String jenis, double jumlah, String keterangan) {
        this.tanggalWaktu = tanggalWaktu;
        this.jenis = jenis;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
    }

    public String getTanggalWaktu() {
        return tanggalWaktu;
    }

    public String getJenis() {
        return jenis;
    }

    public double getJumlah() {
        return jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }
}
