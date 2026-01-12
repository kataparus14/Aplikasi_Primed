// File: com.primed.aplikasiprimed.database.AppDatabase.java
package com.primed.aplikasiprimed.database;

import android.app.Application;
import android.content.Context; // Use 'android.content.Context'
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.primed.aplikasiprimed.database.dao.ArticleDao;
import com.primed.aplikasiprimed.database.dao.DoctorDao;
import com.primed.aplikasiprimed.database.dao.MessageDao;
import com.primed.aplikasiprimed.database.dao.UserDao;
import com.primed.aplikasiprimed.database.entity.ArticleEntity;
import com.primed.aplikasiprimed.database.entity.DoctorEntity;
import com.primed.aplikasiprimed.database.entity.MessageEntity;
import com.primed.aplikasiprimed.database.entity.UserEntity;

// ... (your imports are correct) ...

@Database(
        entities = {
                ArticleEntity.class,
                DoctorEntity.class,
                UserEntity.class,
                MessageEntity.class
        },
        version = 3,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    public static AppDatabase getDatabase(Application application) {
        return null;
    }

    // --- REMOVE THE INCOMPLETE getDatabase METHOD ---
    /*
    public static AppDatabase getDatabase(Application application) {
        if (INSTANCE == null)

    }
    */

    // --- Definisi DAO ---
    public abstract ArticleDao articleDao();
    public abstract DoctorDao doctorDao();
    public abstract UserDao userDao();
    public abstract MessageDao messageDao();

    // --- Singleton Pattern ---
    private static volatile AppDatabase INSTANCE;
    private static final String DATABASE_NAME = "primed_database";

    /**
     * Mengembalikan instance tunggal (Singleton) dari database.
     * This is the correct method to use.
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, DATABASE_NAME)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
