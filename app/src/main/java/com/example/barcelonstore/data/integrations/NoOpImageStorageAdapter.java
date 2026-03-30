package com.example.barcelonstore.data.integrations;

import com.example.barcelonstore.domain.integrations.ImageStorageAdapter;

public class NoOpImageStorageAdapter implements ImageStorageAdapter {
    @Override
    public String uploadItemImage(String localPath) {
        return localPath;
    }
}