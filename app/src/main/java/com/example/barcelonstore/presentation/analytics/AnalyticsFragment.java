package com.example.barcelonstore.presentation.analytics;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.barcelonstore.databinding.FragmentAnalyticsBinding;

public class AnalyticsFragment extends Fragment {
    private FragmentAnalyticsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAnalyticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.recyclerCategories.setLayoutManager(new LinearLayoutManager(requireContext()));
        
        // Handle segmented control toggle
        binding.btnToggleCategories.setOnClickListener(v -> {
            binding.btnToggleCategories.setChecked(true);
            binding.btnToggleNature.setChecked(false);
            // Update chart/list
        });
        
        binding.btnToggleNature.setOnClickListener(v -> {
            binding.btnToggleNature.setChecked(true);
            binding.btnToggleCategories.setChecked(false);
            // Update chart/list
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}