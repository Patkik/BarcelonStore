package com.example.barcelonstore.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;

import com.example.barcelonstore.data.local.entity.SaleEntity;

@Dao
public interface SaleDao {
    @Insert
    long insert(SaleEntity sale);
}