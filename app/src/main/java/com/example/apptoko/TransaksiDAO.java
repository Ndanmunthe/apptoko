package com.example.apptoko;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TransaksiDAO {
    private DatabaseHelper dbHelper;

    public TransaksiDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // --------------------
    // INSERT TRANSAKSI
    // --------------------
    public void insertTransaksi(String tanggal, String jenis, double jumlah, String keterangan) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_TANGGAL, tanggal);   // dd/MM/yyyy HH:mm:ss
        values.put(DatabaseHelper.COL_JENIS, jenis);
        values.put(DatabaseHelper.COL_JUMLAH, jumlah);
        values.put(DatabaseHelper.COL_KETERANGAN, keterangan);
        db.insert(DatabaseHelper.TABLE_TRANSAKSI, null, values);
        db.close();
    }

    // --------------------
    // GET ALL TRANSAKSI
    // --------------------
    public List<Transaksi> getAllTransaksi() {
        List<Transaksi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TRANSAKSI,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.COL_TANGGAL + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TANGGAL));
                String jenis = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JENIS));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUMLAH));
                String keterangan = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_KETERANGAN));
                list.add(new Transaksi(tanggal, jenis, jumlah, keterangan));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // --------------------
    // GET TRANSAKSI BY TANGGAL (harian)
    // --------------------
    public List<Transaksi> getTransaksiByTanggal(String tanggalCari) {
        List<Transaksi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // gunakan LIKE supaya bisa cocok walaupun ada jam
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TRANSAKSI,
                null,
                DatabaseHelper.COL_TANGGAL + " LIKE ?",
                new String[]{tanggalCari + "%"},   // contoh "06/09/2025%"
                null,
                null,
                DatabaseHelper.COL_TANGGAL + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TANGGAL));
                String jenis = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JENIS));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUMLAH));
                String keterangan = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_KETERANGAN));
                list.add(new Transaksi(tanggal, jenis, jumlah, keterangan));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
}
