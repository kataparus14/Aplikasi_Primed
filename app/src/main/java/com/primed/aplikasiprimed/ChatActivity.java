package com.primed.aplikasiprimed;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.os.Handler; // Tambahkan import untuk Handler
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.util.Log; // Tambahkan import Log untuk debugging

import com.primed.aplikasiprimed.adapter.MessageAdapter;
import com.primed.aplikasiprimed.database.entity.MessageEntity;
import com.primed.aplikasiprimed.model.MessageModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

// Asumsi Anda memiliki MessageAdapter dan MessageModel di package yang benar
import com.primed.aplikasiprimed.adapter.MessageAdapter;
import com.primed.aplikasiprimed.model.MessageModel;
import com.primed.aplikasiprimed.viewmodel.MessageViewModel;


public class ChatActivity extends AppCompatActivity {

    private ImageView ivBack, ivSend;
    // KRUSIAL: Tambahkan deklarasi untuk ivDoctorPhoto dan ivInfo
    private ImageView ivDoctorPhoto, ivInfo;
    private MessageViewModel messageViewModel;

    private TextView tvDoctorName, tvHealthData;
    private EditText etMessage;
    private RecyclerView rvMessages;

    private MessageAdapter messageAdapter;
    private List<MessageModel> messageList;

    private String currentDoctorName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        messageViewModel = new ViewModelProvider(this).get(MessageViewModel.class);
        messageViewModel.getChatHistory().observe(this, messages -> {
            // Update RecyclerView ChatAdapter
        });

        View btnSend = null;
        btnSend.setOnClickListener(v -> {
            sendMessage();
        });


        // Inisialisasi Views
        ivBack = findViewById(R.id.ivBack);
        // KRUSIAL: Inisialisasi ivDoctorPhoto dan ivInfo
        ivDoctorPhoto = findViewById(R.id.ivDoctorPhoto);
        ivInfo = findViewById(R.id.ivInfo);

        tvDoctorName = findViewById(R.id.tvDoctorName);
        tvHealthData = findViewById(R.id.tvHealthData);
        etMessage = findViewById(R.id.etMessage);
        ivSend = findViewById(R.id.ivSend);
        rvMessages = findViewById(R.id.rvMessages);

        // Pengecekan keamanan (optional, namun disarankan)
        if (tvDoctorName == null) {
            Log.e("ChatActivity", "View tvDoctorName tidak ditemukan!");
            // Jika ada view krusial yang null, hentikan eksekusi.
            // return;
        }

        // Ambil Nama Dokter dari Intent
        currentDoctorName = getIntent().getStringExtra("DOCTOR_NAME");
        if (currentDoctorName == null) {
            currentDoctorName = "Dokter Anonim";
        }

        // KRUSIAL: Pengecekan sebelum setText()
        if (tvDoctorName != null) {
            tvDoctorName.setText(currentDoctorName);
        }

        // Data Kesehatan Dummy (sesuai desain)
        String healthData = "Tekanan darah: 120/80 mmHg\nBerat badan: 65 kg\nTinggi badan: 165 cm";
        // KRUSIAL: Pengecekan sebelum setText()
        if (tvHealthData != null) {
            tvHealthData.setText(healthData);
        }

        setupMessageRecyclerView();
        setupListeners();
    }

    private void setupMessageRecyclerView() {
        // KRUSIAL: Null check untuk RecyclerView
        if (rvMessages == null) {
            Log.e("ChatActivity", "RecyclerView rvMessages tidak ditemukan!");
            return;
        }

        messageList = new ArrayList<>();

        // Tambahkan pesan default (dari desain)
        // Pastikan MessageModel memiliki konstruktor yang sesuai
        messageList.add(new MessageModel(
                MessageModel.TYPE_USER,
                "Selamat siang dok, saya ingin konsultasi tentang keluhan sakit kepala yang sudah 3 hari ini.",
                "09:15"
        ));
        messageList.add(new MessageModel(
                MessageModel.TYPE_DOCTOR,
                "Selamat siang. Bisa ceritakan lebih detail tentang sakit kepala yang Anda rasakan?",
                "09:17"
        ));

        // Pastikan MessageAdapter tersedia
        messageAdapter = new MessageAdapter(this, messageList);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);

        rvMessages.setLayoutManager(layoutManager);
        rvMessages.setAdapter(messageAdapter);

        // Scroll ke pesan terakhir
        rvMessages.scrollToPosition(messageList.size() - 1);
    }

    private void setupListeners() {
        // ivBack sudah diinisialisasi di onCreate()
        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        // Setup listener ivInfo jika diperlukan
        if (ivInfo != null) {
            // ivInfo.setOnClickListener(v -> Tampilkan PopUp Menu Info);
        }

        // KRUSIAL: Pastikan ivSend tidak null sebelum setOnClickListener
        if (ivSend != null) {
            ivSend.setOnClickListener(v -> sendMessage());
        }
    }

    private void sendMessage() {
        // KRUSIAL: Pastikan etMessage tidak null sebelum digunakan
        if (etMessage == null) return;

        String messageContent = etMessage.getText().toString().trim();

        if (!messageContent.isEmpty()) {

            // 1. Dapatkan waktu saat ini
            String timeStamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());

            // 2. Buat objek pesan baru (TYPE_USER)
            MessageModel newMessage = new MessageModel(
                    MessageModel.TYPE_USER,
                    messageContent,
                    timeStamp
            );

            messageViewModel.sendMessage(newMessage);

            etMessage.setText("");

            // 3. Tambahkan ke adapter dan notifikasi
            // KRUSIAL: Pastikan messageAdapter tidak null
            if (messageAdapter != null) {
                messageAdapter.addMessage(newMessage);
            }

            // 4. Bersihkan input field
            etMessage.setText("");

            // 5. Scroll ke pesan terbaru
            // KRUSIAL: Pastikan rvMessages tidak null
            if (rvMessages != null && messageList != null) {
                rvMessages.scrollToPosition(messageList.size() - 1);
            }

            // autoReply(); // Panggil autoReply jika diperlukan
        }
    }

    // Metode dummy untuk simulasi balasan dokter
    private void autoReply() {
        // Perlu import android.os.Handler
        new Handler().postDelayed(
                () -> {
                    if (messageAdapter == null || rvMessages == null || messageList == null) return;

                    String replyContent = "Terima kasih atas informasinya. Saya akan melihat riwayat Anda sebentar.";
                    String timeStamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());

                    MessageModel replyMessage = new MessageModel(
                            MessageModel.TYPE_DOCTOR,
                            replyContent,
                            timeStamp
                    );

                    messageAdapter.addMessage(replyMessage);
                    rvMessages.scrollToPosition(messageList.size() - 1);
                },
                1500
        );
    }
}