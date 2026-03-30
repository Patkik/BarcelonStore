package com.example.barcelonstore.presentation.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.barcelonstore.domain.repositories.PosRepository;

public class MainViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final PosRepository repository;

    public MainViewModelFactory(Application application, PosRepository repository) {
        this.application = application;
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            return (T) new MainViewModel(application, repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}