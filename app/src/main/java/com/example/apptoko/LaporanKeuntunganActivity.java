package com.example.apptoko;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class LaporanKeuntunganActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText inputTanggal;
    private Button btnCari;
    private TableLayout tableKeuntungan;
    private TextView txtHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laporan_keuntungan);

        dbHelper = new DatabaseHelper(this);
        inputTanggal = findViewById(R.id.inputTanggalKeuntungan);
        btnCari = findViewById(R.id.btnCariKeuntungan);
        tableKeuntungan = findViewById(R.id.tableKeuntungan);
        txtHasil = findViewById(R.id.txtHasilKeuntungan);

        // default: tampilkan keuntungan hari ini
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        tampilkanKeuntungan(today);

        btnCari.setOnClickListener(v -> {
            String tanggal = inputTanggal.getText().toString().trim();
            if (tanggal.isEmpty()) tanggal = today;
            tampilkanKeuntungan(tanggal);
        });
    }

    private void tampilkanKeuntungan(String tanggal) {
        // Hapus baris lama (kecuali header)
        int childCount = tableKeuntungan.getChildCount();
        if (childCount > 1) {
            tableKeuntungan.removeViews(1, childCount - 1);
        }

        double totalMasuk = dbHelper.getTotalByJenis(tanggal, "Masuk");
        double totalKeluar = dbHelper.getTotalByJenis(tanggal, "Keluar");
        double keuntungan = totalMasuk - totalKeluar;

        if (totalMasuk == 0 && totalKeluar == 0) {
            txtHasil.setText("Tidak ada transaksi di " + tanggal);
            txtHasil.setVisibility(TextView.VISIBLE);
        } else if (keuntungan <= 0) {
            txtHasil.setText("Tidak ada keuntungan di " + tanggal);
            txtHasil.setVisibility(TextView.VISIBLE);
        } else {
            txtHasil.setVisibility(TextView.GONE);

            TableRow row = new TableRow(this);
            row.setPadding(8, 8, 8, 8);

            TextView colTanggal = new TextView(this);
            colTanggal.setText(tanggal);

            TextView colMasuk = new TextView(this);
            colMasuk.setText(" Rp" + totalMasuk);

            TextView colKeluar = new TextView(this);
            colKeluar.setText(" Rp" + totalKeluar);

            TextView colKeuntungan = new TextView(this);
            colKeuntungan.setText(" Rp" + keuntungan);

            row.addView(colTanggal);
            row.addView(colMasuk);
            row.addView(colKeluar);
            row.addView(colKeuntungan);

            tableKeuntungan.addView(row);
        }
    }
}
