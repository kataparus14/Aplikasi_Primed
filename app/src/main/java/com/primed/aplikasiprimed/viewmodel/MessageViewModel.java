// File: com.primed.aplikasiprimed.viewmodel.MessageViewModel.java
package com.primed.aplikasiprimed.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.primed.aplikasiprimed.database.entity.MessageEntity;
import com.primed.aplikasiprimed.model.MessageModel;
import com.primed.aplikasiprimed.repository.MessageRepository;
import java.util.List;

public class MessageViewModel extends AndroidViewModel {
    private final MessageRepository repository;
    private final MutableLiveData<String> currentRoomId = new MutableLiveData<>();

    // Menggunakan Transformations.switchMap untuk mengubah LiveData riwayat berdasarkan Room ID
    private final LiveData<List<MessageEntity>> chatHistory;

    public MessageViewModel(Application application) {
        super(application);
        repository = new MessageRepository(application);

        chatHistory = Transformations.switchMap(currentRoomId, repository::getMessagesForRoom);
    }

    public void setCurrentRoomId(String roomId) {
        currentRoomId.setValue(roomId);
    }



    public LiveData<List<MessageEntity>> getChatHistory() {
        return chatHistory;
    }

    public void sendMessage(MessageModel message) {
        // Simpan ke lokal dulu (optimistic update)
        MessageEntity messageEntity = new MessageEntity(
                message.getMessageId(),
                message.getRoom_id(),
                message.getSender_id(),
                message.getReceiver_id(),
                message.getMessage_text(),
                message.getTimestamp()
        ); // <-- FIX: Add closing parenthesis and semicolon here

        // You would then use the 'messageEntity' object, for example, by passing it to the repository
        // repository.insert(messageEntity);

        // Logika pengiriman ke Cloud (Firestore) akan ditambahkan di sini atau di Repository
        // ... kode kirim ke Firebase ...
    }
}
