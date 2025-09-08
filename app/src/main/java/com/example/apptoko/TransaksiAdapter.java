package com.example.apptoko;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TransaksiAdapter extends RecyclerView.Adapter<TransaksiAdapter.ViewHolder> {

    private List<Transaksi> transaksiList;

    public TransaksiAdapter(List<Transaksi> transaksiList) {
        this.transaksiList = transaksiList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaksi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaksi transaksi = transaksiList.get(position);

        // tampilkan tanggal + jam langsung dari database
        holder.txtTanggal.setText(transaksi.getTanggalWaktu());

        // format jumlah pakai locale Indonesia
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        String jumlahFormatted = formatRupiah.format(transaksi.getJumlah());

        holder.txtJenis.setText("Jenis: " + transaksi.getJenis());
        holder.txtJumlah.setText("Jumlah: " + jumlahFormatted);
        holder.txtKeterangan.setText("Keterangan: " + transaksi.getKeterangan());

        // warna jumlah beda kalau keluar
        if (transaksi.getJenis().equalsIgnoreCase("Keluar")) {
            holder.txtJumlah.setTextColor(android.graphics.Color.parseColor("#F44336")); // merah
        } else {
            holder.txtJumlah.setTextColor(android.graphics.Color.parseColor("#4CAF50")); // hijau
        }
    }

    @Override
    public int getItemCount() {
        return transaksiList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTanggal, txtJenis, txtJumlah, txtKeterangan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTanggal = itemView.findViewById(R.id.txtTanggalTransaksi);
            txtJenis = itemView.findViewById(R.id.txtJenis);
            txtJumlah = itemView.findViewById(R.id.txtJumlah);
            txtKeterangan = itemView.findViewById(R.id.txtKeterangan);
        }
    }
}
