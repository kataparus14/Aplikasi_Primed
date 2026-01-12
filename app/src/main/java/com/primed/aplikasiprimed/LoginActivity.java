package com.primed.aplikasiprimed; // Pastikan ini sesuai dengan package name Anda

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LoginActivity"; // Tag untuk Logcat

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvRegister;
    private LinearLayout btnFacebook, btnGoogle;

    // Deklarasi instance Firebase
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // ====== 1. Inisialisasi Firebase Auth ======
        mAuth = FirebaseAuth.getInstance();

        // ====== 2. Inisialisasi View ======
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin   = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        btnFacebook = findViewById(R.id.btnFacebook);
        btnGoogle   = findViewById(R.id.btnGoogle);

        // ====== 3. Event Login ======
        btnLogin.setOnClickListener(v -> loginUser()); // Mengganti nama method ke loginUser()

        // Menangani Link ke SignupActivity
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);
        });

        // Event Social Media (Hanya contoh Toast)
        btnFacebook.setOnClickListener(v ->
                Toast.makeText(this, "Fitur Login dengan Facebook Belum Diimplementasi", Toast.LENGTH_SHORT).show()
        );

        btnGoogle.setOnClickListener(v ->
                Toast.makeText(this, "Fitur Login dengan Google Belum Diimplementasi", Toast.LENGTH_SHORT).show()
        );
    }

    private void loginUser() {
        // Karena Firebase Auth menggunakan email, kita asumsikan etUsername adalah email
        String email = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // 4. Validasi Input
        if (email.isEmpty()) {
            etUsername.setError("Email wajib diisi");
            etUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password wajib diisi");
            etPassword.requestFocus();
            return;
        }

        // 5. Panggil Firebase signInWithEmailAndPassword
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Login Berhasil
                            Log.d(TAG, "signInWithEmail:success");
                            Toast.makeText(LoginActivity.this, "Login berhasil!", Toast.LENGTH_SHORT).show();

                            // Pindah ke MainActivity (Homepage)
                            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();

                        } else {
                            // Login Gagal
                            Log.w(TAG, "signInWithEmail:failure", task.getException());

                            String message;

                            // Deteksi error spesifik
                            try {
                                throw task.getException();
                            } catch (FirebaseAuthInvalidCredentialsException e) {
                                message = "Kombinasi email dan kata sandi salah.";
                            } catch (Exception e) {
                                message = "Login gagal. Cek koneksi internet Anda.";
                            }

                            Toast.makeText(LoginActivity.this, "Login Gagal: " + message,
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}