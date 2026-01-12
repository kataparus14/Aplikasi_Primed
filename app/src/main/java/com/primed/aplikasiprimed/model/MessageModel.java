package com.primed.aplikasiprimed.model;

public class MessageModel {
    // Tipe pengirim: 0 = User, 1 = Dokter
    private final int senderType;

    private String room_id;

    private final String content;
    private final String timestamp;

    // These fields seem to be from another version of your model,
    // but they are not declared or initialized in the constructor.
    // I am commenting them out as they will cause compilation errors.
    /*
    private String messageId;
    private String room_id;
    private String sender_id;
    private String receiver_id;
    private String message_text;
    */

    public static final int TYPE_USER = 0;
    public static final int TYPE_DOCTOR = 1;
    private String sender_id;
    private String receiver_id;

    public MessageModel(int senderType, String content, String timestamp) {
        this.senderType = senderType;
        this.content = content;
        this.timestamp = timestamp;
    }

    // --- Getters ---
    public int getSenderType() {
        return senderType;
    }

    public String getContent() {
        return content;
    }

    // Keep this single getter for the 'timestamp' field.
    // Since the 'timestamp' field is a String, the getter should return a String.
    public String getTimestamp() {
        return timestamp;
    }

    public String getRoom_id() {
        return room_id;
    }

    public void setRoom_id(String room_id) {
        this.room_id = room_id;
    }

    public String getSender_id() {
        String sender_id = null;
        return sender_id;
    }

    // You might also need a setter
    public void setSender_id(String sender_id) {
        this.sender_id = sender_id;
    }

    public String getReceiver_id() {
        String receiver_id = null;
        return receiver_id;
    }

    // Anda juga bisa menambahkan setter jika diperlukan
    public void setReceiver_id(String receiver_id) {
        this.receiver_id = receiver_id;
    }

    public String getMessage_text() {
        String message_text = null;
        return message_text;
    }

    public Object getMessageId() {
        return null;
    }


    // The methods below will cause errors because their corresponding fields
    // (messageId, room_id, etc.) are not defined in this class.
    // You should either add these fields or remove these methods.

    /*
    public String getMessageId() {
        return messageId;
    }

    public String getRoom_id() {
        return room_id;
    }

    public String getSender_id() {
        return sender_id;
    }

    public String getReceiver_id() {
        return receiver_id;
    }

    public String getMessage_text() {
        return message_text;
    }
    */
}
