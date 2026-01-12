// File: com.primed.aplikasiprimed.database.entity.MessageEntity.java
package com.primed.aplikasiprimed.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Merepresentasikan satu pesan di riwayat chat.
 */
@Entity(tableName = "messages")
public class MessageEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    // Digunakan untuk mengelompokkan pesan ke dalam satu sesi chat spesifik
    public String roomId;

    // ID pengirim (misal: "user_123" atau "doctor_sarah")
    public String senderId;

    public String content;      // Isi teks pesan

    // Waktu pengiriman (dalam milidetik - UNIX timestamp)
    public long timestamp;

    // TRUE jika pesan dikirim oleh pengguna aplikasi ini
    public boolean isUserMessage;

    // Status pengiriman ke server cloud (untuk sinkronisasi, jika menggunakan cloud)
    public boolean isSent;

    // Opsional: Tipe pesan (teks, gambar, video)
    public String messageType;

    // --- Konstruktor ---
    public MessageEntity(String roomId, String senderId, String content, long timestamp, boolean isUserMessage, boolean isSent, String messageType) {
        this.roomId = roomId;
        this.senderId = senderId;
        this.content = content;
        this.timestamp = timestamp;
        this.isUserMessage = isUserMessage;
        this.isSent = isSent;
        this.messageType = messageType;
    }

    public MessageEntity() {

    }

    public MessageEntity(Object messageId, String roomId, String senderId, String receiverId, String messageText, String timestamp) {
    }

    // --- Getter ---
    public int getId() { return id; }
    public String getRoomId() { return roomId; }
    public String getSenderId() { return senderId; }
    public String getContent() { return content; }
    public long getTimestamp() { return timestamp; }
    public boolean isUserMessage() { return isUserMessage; }
    public boolean isSent() { return isSent; }
    public String getMessageType() { return messageType; }

    // Catatan: Jika Anda perlu mengubah status isSent, tambahkan Setter/Query Update
}