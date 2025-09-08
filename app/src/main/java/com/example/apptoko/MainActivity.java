package com.example.apptoko;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private TransaksiDAO transaksiDAO;
    private double totalMasuk = 0.0;
    private double totalKeluar = 0.0;

    private TextView txtMasuk, txtKeluar;
    private TextView txtTanggalJam;
    private Handler handler = new Handler();
    private Runnable updateTimeRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtTanggalJam = findViewById(R.id.txtTanggalJam);
        transaksiDAO = new TransaksiDAO(this);
        Button btnMasuk = findViewById(R.id.btnMasuk);
        Button btnKeluar = findViewById(R.id.btnKeluar);
        Button btnLihatLaporan = findViewById(R.id.btnLihatLaporan);
        Button btnLihatKeuntungan = findViewById(R.id.btnLihatKeuntungan);

        txtMasuk = findViewById(R.id.txtMasuk);
        txtKeluar = findViewById(R.id.txtKeluar);
        SimpleDateFormat sdfTanggal = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault());
        String tanggal = sdfTanggal.format(new Date());

        btnMasuk.setOnClickListener(v -> inputUang(true));
        btnKeluar.setOnClickListener(v -> inputUang(false));

        // tombol lihat laporan & lihat keuntungan nanti diarahkan ke halaman baru
        btnLihatLaporan.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LaporanTransaksiActivity.class);
            startActivity(intent);
        });

        btnLihatKeuntungan.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LaporanKeuntunganActivity.class);
            startActivity(intent);
        });

        updateTimeRunnable = new Runnable() {
            @Override
            public void run() {
                SimpleDateFormat sdfJam = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                String jam = sdfJam.format(new Date());
                txtTanggalJam.setText(tanggal + ", " + jam);

                handler.postDelayed(this, 1000); // update tiap 1 detik
            }
        };

        updateLaporan();
        handler.post(updateTimeRunnable);
    }

    private void inputUang(boolean isMasuk) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(isMasuk ? "Tambah Uang Masuk" : "Tambah Uang Keluar");

        final EditText input = new EditText(this);
        input.setHint("Masukkan jumlah (Rp)");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String text = input.getText().toString().trim();
            double value = text.isEmpty() ? 0 : Double.parseDouble(text);

            String jenis = isMasuk ? "Masuk" : "Keluar";

            // Format lengkap: dd/MM/yyyy HH:mm:ss
            String tanggal = new java.text.SimpleDateFormat(
                    "dd/MM/yyyy HH:mm:ss",
                    java.util.Locale.getDefault()
            ).format(new java.util.Date());

            // Simpan ke database
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            dbHelper.insertTransaksi(tanggal, jenis, value, "-");

            if (isMasuk) totalMasuk += value; else totalKeluar += value;
            updateLaporan();
        });

        builder.setNegativeButton("Batal", (dialog, which) -> dialog.dismiss());
        builder.show();
    }




    private void updateLaporan() {
        NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("in", "ID"));
        txtMasuk.setText("Rp " + formatter.format(totalMasuk));
        txtKeluar.setText("Rp " + formatter.format(totalKeluar));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateTimeRunnable); // stop update biar gak leak
    }

}