package com.example.apptoko;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LaporanTransaksiActivity extends AppCompatActivity {

    private RecyclerView recyclerTransaksi;
    private TransaksiAdapter adapter;
    private EditText inputTanggal;
    private Button btnCari;

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laporan_transaksi);

        recyclerTransaksi = findViewById(R.id.recyclerTransaksi);
        inputTanggal = findViewById(R.id.inputTanggalTransaksi);
        btnCari = findViewById(R.id.btnCariTransaksi);

        recyclerTransaksi.setLayoutManager(new LinearLayoutManager(this));

        // init database
        dbHelper = new DatabaseHelper(this);

        // ambil semua data transaksi dari database
        List<Transaksi> transaksiList = dbHelper.getAllTransaksi();

        adapter = new TransaksiAdapter(transaksiList);
        recyclerTransaksi.setAdapter(adapter);

        // filter pencarian berdasarkan tanggal
        btnCari.setOnClickListener(v -> {
            String tanggal = inputTanggal.getText().toString().trim();

            List<Transaksi> filterList;
            if (tanggal.isEmpty()) {
                filterList = dbHelper.getAllTransaksi();
            } else {
                filterList = dbHelper.getTransaksiByTanggal(tanggal);
            }

            adapter = new TransaksiAdapter(filterList);
            recyclerTransaksi.setAdapter(adapter);
        });
    }
}