package com.example.apptoko;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "toko.db";
    private static final int DATABASE_VERSION = 1;

    // Nama tabel
    public static final String TABLE_TRANSAKSI = "transaksi";
    public static final String TABLE_KEUNTUNGAN = "keuntungan";

    // Kolom
    public static final String COL_ID = "id";
    public static final String COL_TANGGAL = "tanggal";   // format dd/MM/yyyy HH:mm:ss
    public static final String COL_JENIS = "jenis";
    public static final String COL_JUMLAH = "jumlah";
    public static final String COL_KETERANGAN = "keterangan";

    public static final String COL_TGL_KEUNTUNGAN = "tanggal";
    public static final String COL_JUMLAH_KEUNTUNGAN = "jumlah";

    // SQL buat tabel
    private static final String CREATE_TABLE_TRANSAKSI =
            "CREATE TABLE " + TABLE_TRANSAKSI + " ("
                    + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COL_TANGGAL + " TEXT, "
                    + COL_JENIS + " TEXT, "
                    + COL_JUMLAH + " REAL, "
                    + COL_KETERANGAN + " TEXT)";

    private static final String CREATE_TABLE_KEUNTUNGAN =
            "CREATE TABLE " + TABLE_KEUNTUNGAN + " ("
                    + COL_TGL_KEUNTUNGAN + " TEXT PRIMARY KEY, "
                    + COL_JUMLAH_KEUNTUNGAN + " REAL)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_TRANSAKSI);
        db.execSQL(CREATE_TABLE_KEUNTUNGAN);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSAKSI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KEUNTUNGAN);
        onCreate(db);
    }

    // --------------------
    // INSERT TRANSAKSI
    // --------------------
    public void insertTransaksi(String tanggal, String jenis, double jumlah, String keterangan) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TANGGAL, tanggal);
        values.put(COL_JENIS, jenis);
        values.put(COL_JUMLAH, jumlah);
        values.put(COL_KETERANGAN, keterangan);

        db.insert(TABLE_TRANSAKSI, null, values);
        db.close();
    }

    // --------------------
    // GET ALL TRANSAKSI
    // --------------------
    public List<Transaksi> getAllTransaksi() {
        List<Transaksi> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TRANSAKSI + " ORDER BY " + COL_TANGGAL + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(COL_TANGGAL));
                String jenis = cursor.getString(cursor.getColumnIndexOrThrow(COL_JENIS));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_JUMLAH));
                String keterangan = cursor.getString(cursor.getColumnIndexOrThrow(COL_KETERANGAN));

                list.add(new Transaksi(tanggal, jenis, jumlah, keterangan));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    // --------------------
    // GET TRANSAKSI BY TANGGAL (tanpa jam, cocok buat filter harian)
    // --------------------
    public List<Transaksi> getTransaksiByTanggal(String tgl) {
        List<Transaksi> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_TRANSAKSI +
                        " WHERE " + COL_TANGGAL + " LIKE ? ORDER BY " + COL_TANGGAL + " DESC",
                new String[]{tgl + "%"}   // contoh tgl = "06/09/2025"
        );

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(COL_TANGGAL));
                String jenis = cursor.getString(cursor.getColumnIndexOrThrow(COL_JENIS));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_JUMLAH));
                String keterangan = cursor.getString(cursor.getColumnIndexOrThrow(COL_KETERANGAN));

                list.add(new Transaksi(tanggal, jenis, jumlah, keterangan));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    // --------------------
    // GET TOTAL PER JENIS
    // --------------------
    public double getTotalByJenis(String tanggal, String jenis) {
        double total = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + COL_JUMLAH + ") FROM " + TABLE_TRANSAKSI +
                        " WHERE " + COL_TANGGAL + " LIKE ? AND " + COL_JENIS + "=?",
                new String[]{tanggal + "%", jenis}
        );
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }
}
