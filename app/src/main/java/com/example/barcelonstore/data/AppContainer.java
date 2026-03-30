package com.example.barcelonstore.data;

import android.content.Context;

import com.example.barcelonstore.data.local.AppDatabase;
import com.example.barcelonstore.data.repositories.RoomPosRepository;
import com.example.barcelonstore.domain.repositories.PosRepository;

public final class AppContainer {
    private static volatile PosRepository posRepository;

    private AppContainer() {
    }

    public static PosRepository providePosRepository(Context context) {
        if (posRepository == null) {
            synchronized (AppContainer.class) {
                if (posRepository == null) {
                    posRepository = new RoomPosRepository(AppDatabase.getInstance(context));
                }
            }
        }
        return posRepository;
    }
}