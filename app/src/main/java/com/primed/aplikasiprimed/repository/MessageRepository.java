// File: com.primed.aplikasiprimed.repository.MessageRepository.java
package com.primed.aplikasiprimed.repository;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LiveData;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.primed.aplikasiprimed.database.AppDatabase;
import com.primed.aplikasiprimed.database.dao.MessageDao;
import com.primed.aplikasiprimed.database.entity.MessageEntity;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class MessageRepository {

    private final MessageDao messageDao;
    private final Executor executor = Executors.newSingleThreadExecutor();
    private final FirebaseFirestore firestore;

    // Kunci koleksi di Firebase
    private static final String ROOMS_COLLECTION = "rooms";
    private static final String MESSAGES_SUBCOLLECTION = "messages";

    public MessageRepository(Context context) {
        messageDao = AppDatabase.getInstance(context).messageDao();
        firestore = FirebaseFirestore.getInstance(); // Inisialisasi Firebase
    }

    // --- Bagian 1: Pengambilan Data (Room -> ViewModel) ---
    public LiveData<List<MessageEntity>> getMessagesForRoom(String roomId) {
        // ViewModel hanya mengamati Room (cache lokal)
        return messageDao.getMessagesForRoomLiveData(roomId);
    }

    // --- Bagian 2: Pengiriman Pesan (User -> Firestore -> Room) ---

    /**
     * Mengirim pesan baru. Operasi ganda: Simpan ke Room (lokal) dan kirim ke Firestore (cloud).
     */
    public void sendMessage(MessageEntity message) {
        // 1. Simpan pesan lokal di Room (untuk tampilan instan di UI)
        executor.execute(() -> {
            // Room akan meng-generate ID unik (misalnya message.id)
            messageDao.insertMessage(message);
            Log.d("MessageRepo", "Pesan disimpan di Room: " + message.getContent());
        });

        // 2. Kirim pesan ke Firestore (dengan field yang dibutuhkan)
        // Gunakan struktur hierarki: /rooms/{roomId}/messages/{messageId}
        firestore.collection(ROOMS_COLLECTION)
                .document(message.getRoomId())
                .collection(MESSAGES_SUBCOLLECTION)
                .add(message) // Firestore akan menggunakan field dari MessageEntity
                .addOnSuccessListener(documentReference -> {
                    Log.d("MessageRepo", "Pesan berhasil dikirim ke Firestore. ID: " + documentReference.getId());
                    // Anda mungkin perlu memperbarui message.isSent di Room di sini
                })
                .addOnFailureListener(e -> {
                    Log.e("MessageRepo", "Gagal mengirim pesan ke Firestore.", e);
                    // Logika retry atau tanda gagal di Room
                });
    }

    // --- Bagian 3: Sinkronisasi Data Masuk (Firestore -> Room) ---

    /**
     * Memulai listener untuk pesan baru dari Firestore ke Room
     */
    public void startListeningForChatUpdates(String roomId) {
        CollectionReference messagesRef = firestore.collection(ROOMS_COLLECTION)
                .document(roomId)
                .collection(MESSAGES_SUBCOLLECTION);

        // Tambahkan listener untuk mendengarkan pesan baru/berubah
        messagesRef.orderBy("timestamp", Query.Direction.ASCENDING)
                .addSnapshotListener(executor, (snapshots, e) -> { // Menggunakan executor untuk callback
                    if (e != null) {
                        Log.e("MessageRepo", "Chat listener failed.", e);
                        return;
                    }

                    if (snapshots != null) {
                        // Proses semua perubahan yang terjadi
                        for (DocumentSnapshot document : snapshots.getDocuments()) {
                            try {
                                // 1. Konversi Firestore Document ke objek MessageEntity
                                MessageEntity message = document.toObject(MessageEntity.class);
                                message.id = document.getId().hashCode(); // Gunakan hash ID Firestore sebagai PK Room
                                message.isSent = true; // Anggap pesan dari cloud sudah terkirim

                                // 2. Masukkan ke Room. Room akan menangani konflik (misal: Replace)
                                // Karena kita sudah berada di Executor, kita bisa langsung panggil DAO
                                messageDao.insertMessage(message);

                            } catch (Exception ex) {
                                Log.e("MessageRepo", "Gagal konversi dokumen chat.", ex);
                            }
                        }
                    }
                });
    }

    // Metode DAO yang ada (dihapus/diubah)

    public void markMessageAsSent(int messageId) {
        // Metode ini mungkin perlu diubah menjadi markMessageAsSent(String firestoreId)
        // Jika Anda menggunakan Firestore ID sebagai acuan.
        executor.execute(() -> messageDao.markMessageAsSent(messageId));
    }
}