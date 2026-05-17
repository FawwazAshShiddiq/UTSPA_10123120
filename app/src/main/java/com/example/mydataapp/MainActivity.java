package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1. Deklarasi Komponen
    private TextView tvWelcome;
    private EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    private Button btnTambahData, btnLogout;
    private ListView listViewData;

    // Deklarasi untuk ListView
    private ArrayList<String> dataList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Hubungkan ID dengan XML
        tvWelcome = findViewById(R.id.tvWelcome);
        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProdi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);
        btnTambahData = findViewById(R.id.btnTambahData);
        btnLogout = findViewById(R.id.btnLogout);
        listViewData = findViewById(R.id.listViewData);

        // 3. Cek Keamanan SharedPreferences
        // Memastikan pengguna benar-benar masuk melalui proses login
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        if (!isLoggedIn) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // Tampilkan pesan selamat datang
        tvWelcome.setText("Selamat Datang di MyDataApp");

        // 4. Persiapan ListView
        dataList = new ArrayList<>();
        // Menggunakan layout item bawaan android (simple_list_item_1)
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listViewData.setAdapter(adapter);

        // 5. Logika Tombol "Tambah Data"
        btnTambahData.setOnClickListener(v -> {
            String nim = etNim.getText().toString().trim();
            String nama = etNama.getText().toString().trim();
            String prodi = etProdi.getText().toString().trim();
            String kelas = etKelas.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            // Validasi sederhana agar tidak memasukkan data kosong
            if (nim.isEmpty() || nama.isEmpty()) {
                Toast.makeText(MainActivity.this, "NIM dan Nama wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Gabungkan data menjadi satu teks panjang
            String dataBaru = "NIM: " + nim + "\nNama: " + nama + "\nProdi: " + prodi +
                    "\nKelas: " + kelas + "\nAlamat: " + alamat + "\nEmail: " + email;

            // Tambahkan ke List dan beritahu Adapter agar ListView diperbarui
            dataList.add(dataBaru);
            adapter.notifyDataSetChanged();

            // Kosongkan form kembali setelah data ditambah
            etNim.setText("");
            etNama.setText("");
            etProdi.setText("");
            etKelas.setText("");
            etAlamat.setText("");
            etEmail.setText("");
            etNim.requestFocus();
        });

        // 6. Logika Tombol "Logout"
        btnLogout.setOnClickListener(v -> {
            // Ubah status login menjadi false
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isLoggedIn", false);
            editor.apply();

            // Kembali ke Halaman Login
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Tutup MainActivity
        });
    }
}