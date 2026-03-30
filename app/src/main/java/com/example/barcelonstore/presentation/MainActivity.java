package com.example.barcelonstore.presentation;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.barcelonstore.R;
import com.example.barcelonstore.data.AppContainer;
import com.example.barcelonstore.databinding.ActivityMainBinding;
import com.example.barcelonstore.presentation.adapter.MainViewPagerAdapter;
import com.example.barcelonstore.presentation.viewmodel.MainViewModel;
import com.example.barcelonstore.presentation.viewmodel.MainViewModelFactory;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, windowInsets) -> {
            androidx.core.graphics.Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, 0, 0, insets.bottom); // Only pad bottom nav bar, keeping top transparent
            return WindowInsetsCompat.CONSUMED;
        });

        viewModel = new ViewModelProvider(
                this,
                new MainViewModelFactory(getApplication(), AppContainer.providePosRepository(this))
        ).get(MainViewModel.class);

        setupViewPager();
        setupBottomNav();
    }

    private void setupViewPager() {
        binding.viewPager.setAdapter(new MainViewPagerAdapter(this));
        binding.viewPager.setUserInputEnabled(false); // disable swipe to not mess up with FAB
        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                switch (position) {
                    case 0:
                        binding.bottomNavigationView.setSelectedItemId(R.id.nav_home);
                        break;
                    case 1:
                        binding.bottomNavigationView.setSelectedItemId(R.id.nav_activity);
                        break;
                    case 3:
                        binding.bottomNavigationView.setSelectedItemId(R.id.nav_analytics);
                        break;
                    case 4:
                        binding.bottomNavigationView.setSelectedItemId(R.id.nav_profile);
                        break;
                }
            }
        });
    }

    private void setupBottomNav() {
        binding.bottomNavigationView.setBackground(null);
        binding.bottomNavigationView.getMenu().getItem(2).setEnabled(false); // Disable middle item placeholder

        binding.bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    binding.viewPager.setCurrentItem(0, false);
                    return true;
                } else if (itemId == R.id.nav_activity) {
                    binding.viewPager.setCurrentItem(1, false);
                    return true;
                } else if (itemId == R.id.nav_analytics) {
                    binding.viewPager.setCurrentItem(3, false);
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    binding.viewPager.setCurrentItem(4, false);
                    return true;
                }
                return false;
            }
        });
    }
}