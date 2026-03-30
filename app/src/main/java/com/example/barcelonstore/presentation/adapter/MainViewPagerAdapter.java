package com.example.barcelonstore.presentation.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.barcelonstore.presentation.home.HomeFragment;
import com.example.barcelonstore.presentation.activity.ActivityFragment;
import com.example.barcelonstore.presentation.analytics.AnalyticsFragment;

public class MainViewPagerAdapter extends FragmentStateAdapter {

    public MainViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HomeFragment();
            case 1:
                return new ActivityFragment();
            case 2:
                // Middle FAB
                return new Fragment();
            case 3:
                return new AnalyticsFragment();
            case 4:
                return new Fragment(); // Profile
            default:
                return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}