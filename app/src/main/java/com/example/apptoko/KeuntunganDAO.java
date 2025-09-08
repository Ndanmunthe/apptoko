package com.example.apptoko;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class KeuntunganDAO {
    private DatabaseHelper dbHelper;

    public KeuntunganDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void simpanKeuntungan(String tanggal, double jumlah) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_TGL_KEUNTUNGAN, tanggal);
        values.put(DatabaseHelper.COL_JUMLAH_KEUNTUNGAN, jumlah);

        // pakai replace biar update kalau tanggal sudah ada
        db.insertWithOnConflict(DatabaseHelper.TABLE_KEUNTUNGAN, null, values,
                SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public List<KeuntunganModel> getAllKeuntungan() {
        List<KeuntunganModel> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_KEUNTUNGAN, null,
                null, null, null, null, DatabaseHelper.COL_TGL_KEUNTUNGAN + " DESC");

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TGL_KEUNTUNGAN));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUMLAH_KEUNTUNGAN));
                list.add(new KeuntunganModel(tanggal, jumlah));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public List<KeuntunganModel> getKeuntunganByTanggal(String tanggalCari) {
        List<KeuntunganModel> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_KEUNTUNGAN, null,
                DatabaseHelper.COL_TGL_KEUNTUNGAN + "=?",
                new String[]{tanggalCari}, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TGL_KEUNTUNGAN));
                double jumlah = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUMLAH_KEUNTUNGAN));
                list.add(new KeuntunganModel(tanggal, jumlah));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
}
