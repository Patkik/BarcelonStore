package com.example.barcelonstore.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.barcelonstore.data.local.dao.InventoryDao;
import com.example.barcelonstore.data.local.dao.SaleDao;
import com.example.barcelonstore.data.local.entity.InventoryItemEntity;
import com.example.barcelonstore.data.local.entity.SaleEntity;

@Database(entities = {InventoryItemEntity.class, SaleEntity.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    public abstract InventoryDao inventoryDao();

    public abstract SaleDao saleDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "barcelon_store.db"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}