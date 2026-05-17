package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    // 1. Deklarasi komponen UI
    private EditText etUsername, etPassword;
    private Button btnLogin, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2. Hubungkan variabel dengan ID di file XML (activity_login.xml)
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        // 3. Logika untuk tombol Login
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Sistem memeriksa kredensial secara hardcode [cite: 13]
            if (username.isEmpty() || password.isEmpty()) {
                // Jika data kosong, tampilkan Toast Error [cite: 13]
                Toast.makeText(LoginActivity.this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            } else if (username.equals("admin") && password.equals("admin123")) {
                // Jika benar, simpan status isLoggedIn = true ke SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("isLoggedIn", true);
                editor.apply();

                // Arahkan ke halaman kedua (MainActivity)
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Menutup halaman login agar pengguna tidak bisa kembali menggunakan tombol 'Back' perangkat
            } else {
                // Jika salah username atau password, tampilkan Toast Error [cite: 13]
                Toast.makeText(LoginActivity.this, "Username atau Password salah!", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Logika untuk tombol Cancel
        btnCancel.setOnClickListener(v -> {
            // Hapus data username dan password [cite: 12]
            etUsername.setText("");
            etPassword.setText("");
            etUsername.requestFocus(); // Kembalikan kursor ke kolom username
        });
    }
}