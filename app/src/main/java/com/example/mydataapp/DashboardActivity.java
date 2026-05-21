package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    EditText etNIM, etNama, etProdi, etKelas, etAlamat, etEmail;
    Button btnTambah, btnLogout;
    ListView listViewData;
    TextView tvWelcome;

    ArrayList<DataModel> dataList = new ArrayList<>();
    ArrayAdapter<DataModel> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Ambil nama dari SharedPreferences atau Intent
        SharedPreferences prefs = getSharedPreferences("MyDataApp", MODE_PRIVATE);
        String username = prefs.getString("username", "Pengguna");

        tvWelcome    = findViewById(R.id.tvWelcome);
        etNIM        = findViewById(R.id.etNIM);
        etNama       = findViewById(R.id.etNama);
        etProdi      = findViewById(R.id.etProdi);
        etKelas      = findViewById(R.id.etKelas);
        etAlamat     = findViewById(R.id.etAlamat);
        etEmail      = findViewById(R.id.etEmail);
        btnTambah    = findViewById(R.id.btnTambah);
        btnLogout    = findViewById(R.id.btnLogout);
        listViewData = findViewById(R.id.listViewData);

        tvWelcome.setText("Selamat Datang, " + username + "!");

        // Setup adapter untuk ListView
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, dataList);
        listViewData.setAdapter(adapter);

        btnTambah.setOnClickListener(v -> {
            String nim    = etNIM.getText().toString().trim();
            String nama   = etNama.getText().toString().trim();
            String prodi  = etProdi.getText().toString().trim();
            String kelas  = etKelas.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String email  = etEmail.getText().toString().trim();

            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() ||
                    kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            DataModel data = new DataModel(nim, nama, prodi, kelas, alamat, email);
            dataList.add(data);
            adapter.notifyDataSetChanged();

            // Kosongkan form setelah tambah
            etNIM.setText(""); etNama.setText("");
            etProdi.setText(""); etKelas.setText("");
            etAlamat.setText(""); etEmail.setText("");

            Toast.makeText(this, "Data berhasil ditambahkan!", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            // Hapus status login
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("isLoggedIn", false);
            editor.apply();

            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}