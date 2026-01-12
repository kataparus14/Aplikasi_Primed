package com.primed.aplikasiprimed;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;

public class SignupActivity extends AppCompatActivity {

    private EditText etUsername, etPassword, etConfirmPassword;
    private CheckBox cbConfirm;
    private Button btnSignUp;
    private TextView tvLogin;

    // Deklarasi instance Firebase Auth
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Inisialisasi Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // 2. Hubungkan variabel dengan ID di XML
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        cbConfirm = findViewById(R.id.cbConfirm);
        btnSignUp = findViewById(R.id.btnSignUp);
        tvLogin = findViewById(R.id.tvLogin);

        // 3. Menangani Tombol Sign Up
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptSignup();
            }
        });

        // 4. Menangani Link ke Halaman Login
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void attemptSignup() {
        // Reset error
        etUsername.setError(null);
        etPassword.setError(null);
        etConfirmPassword.setError(null);

        // Ambil nilai dari input (Asumsi: etUsername adalah email)
        String email = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        boolean cancel = false;
        View focusView = null;

        // Validasi input (Sama seperti kode Anda)
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Password tidak cocok.");
            focusView = etConfirmPassword;
            cancel = true;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password harus diisi.");
            focusView = etPassword;
            cancel = true;
        } else if (password.length() < 6) {
            etPassword.setError("Password minimal 6 karakter.");
            focusView = etPassword;
            cancel = true;
        }
        if (TextUtils.isEmpty(email)) {
            etUsername.setError("Email harus diisi.");
            focusView = etUsername;
            cancel = true;
        }
        if (!cbConfirm.isChecked() && !cancel) {
            Toast.makeText(this, "Anda harus mencentang kotak konfirmasi.", Toast.LENGTH_SHORT).show();
            focusView = cbConfirm;
            cancel = true;
        }


        if (cancel) {
            if (focusView != null) {
                focusView.requestFocus();
            }
        } else {
            // Semua validasi berhasil, panggil Firebase Auth
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                // Pendaftaran BERHASIL
                                Toast.makeText(SignupActivity.this, "Akun berhasil dibuat!", Toast.LENGTH_LONG).show();

                                // Langsung pindah ke halaman Login
                                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                                startActivity(intent);
                                finish();

                            } else {
                                // Pendaftaran GAGAL
                                String message;
                                try {
                                    throw task.getException();
                                } catch (FirebaseAuthUserCollisionException e) {
                                    message = "Email sudah terdaftar. Silakan login.";
                                } catch (Exception e) {
                                    message = "Pendaftaran gagal. Cek Logcat atau koneksi internet.";
                                }

                                Toast.makeText(SignupActivity.this, message, Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
    }
}