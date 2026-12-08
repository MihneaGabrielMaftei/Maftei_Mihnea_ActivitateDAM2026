
package com.example.myapplication;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {MasinaMM.class},
        version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract MasinaDao masinaDao();

    private static volatile AppDatabase instance;

    public static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public static AppDatabase getInstance(Context context) {

        if (instance == null) {
            synchronized (AppDatabase.class) {

                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "baza_masini"
                    ).build();
                }
            }
        }

        return instance;
    }
}
