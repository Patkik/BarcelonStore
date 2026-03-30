package com.example.barcelonstore.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.barcelonstore.data.local.entity.InventoryItemEntity;

import java.util.List;

@Dao
public interface InventoryDao {
    @Query("SELECT * FROM inventory_items ORDER BY name ASC")
    LiveData<List<InventoryItemEntity>> observeAll();

    @Query("SELECT * FROM inventory_items WHERE id = :id LIMIT 1")
    InventoryItemEntity findByIdSync(String id);

    @Query("UPDATE inventory_items SET stockCount = :stockCount WHERE id = :id")
    int updateStock(String id, int stockCount);

    @Query("SELECT COUNT(*) FROM inventory_items")
    int count();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<InventoryItemEntity> items);
}