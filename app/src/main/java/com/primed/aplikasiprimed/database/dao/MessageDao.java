// File: com.primed.aplikasiprimed.database.dao.MessageDao.java
package com.primed.aplikasiprimed.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.primed.aplikasiprimed.database.entity.MessageEntity;

import java.util.List;

@Dao
public interface MessageDao {

    /**
     * Menyimpan satu pesan baru ke dalam database.
     */
    @Insert
    long insertMessage(MessageEntity message); // Mengembalikan ID pesan yang baru disimpan

    /**
     * Mengambil semua riwayat pesan untuk ruang chat tertentu (diurutkan berdasarkan waktu).
     */
    @Query("SELECT * FROM messages WHERE roomId = :roomId ORDER BY timestamp ASC")
    List<MessageEntity> getMessagesForRoom(String roomId);

    /**
     * Mengambil pesan yang belum berhasil dikirim ke server.
     */
    @Query("SELECT * FROM messages WHERE isSent = 0")
    List<MessageEntity> getUnsentMessages();

    /**
     * Memperbarui status 'isSent' dari pesan setelah berhasil terkirim ke server.
     */
    @Query("UPDATE messages SET isSent = 1 WHERE id = :messageId")
    void markMessageAsSent(int messageId);

    /**
     * Menghapus semua pesan di ruang chat tertentu.
     */
    @Query("DELETE FROM messages WHERE roomId = :roomId")
    void deleteMessagesInRoom(String roomId);

    /**
     * Memperbarui objek pesan secara keseluruhan (misalnya, jika kontennya diedit).
     */
    @Update
    void updateMessage(MessageEntity message);

    // FIX: Add the @Query annotation here
    /**
     * Mengambil semua riwayat pesan untuk ruang chat tertentu sebagai LiveData.
     */
    @Query("SELECT * FROM messages WHERE roomId = :roomId ORDER BY timestamp ASC")
    LiveData<List<MessageEntity>> getMessagesForRoomLiveData(String roomId);
}
