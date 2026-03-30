package com.example.barcelonstore.presentation.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.barcelonstore.databinding.FragmentActivityBinding;

public class ActivityFragment extends Fragment {
    private FragmentActivityBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentActivityBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.recyclerTransactions.setLayoutManager(new LinearLayoutManager(requireContext()));
        
        // Custom curved spline line chart will be drawn by SplineLineChartView
        // Transactions list adapter would be set here
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}