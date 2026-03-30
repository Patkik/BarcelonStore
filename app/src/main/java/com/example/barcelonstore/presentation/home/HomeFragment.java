package com.example.barcelonstore.presentation.home;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.barcelonstore.R;
import com.example.barcelonstore.databinding.FragmentHomeBinding;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.presentation.adapter.InventoryAdapter;
import com.example.barcelonstore.presentation.util.MoneyFormatters;
import com.example.barcelonstore.presentation.viewmodel.MainViewModel;
import com.example.barcelonstore.presentation.viewmodel.MainViewModelFactory;
import com.example.barcelonstore.data.AppContainer;

import java.util.Locale;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private MainViewModel viewModel;
    private InventoryAdapter inventoryAdapter;
    private long currentAnimatedTotal = 0L;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Get the Activity's ViewModel directly, so they share state
        viewModel = new ViewModelProvider(
                requireActivity(),
                new MainViewModelFactory(requireActivity().getApplication(), AppContainer.providePosRepository(requireContext()))
        ).get(MainViewModel.class);

        inventoryAdapter = new InventoryAdapter(new InventoryAdapter.OnCartActionListener() {
            @Override
            public void onAdd(com.example.barcelonstore.domain.models.InventoryItem item) {
                viewModel.addQuantity(item);
            }

            @Override
            public void onRemove(com.example.barcelonstore.domain.models.InventoryItem item) {
                viewModel.removeQuantity(item);
            }
        });

        binding.recyclerInventory.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerInventory.setAdapter(inventoryAdapter);

        binding.inputBargain.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.onBargainChanged(s == null ? "" : s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        binding.buttonCheckout.setOnClickListener(v -> viewModel.checkout());

        viewModel.getInventory().observe(getViewLifecycleOwner(), inventoryAdapter::submitItems);
        viewModel.getCartQuantities().observe(getViewLifecycleOwner(), inventoryAdapter::submitQuantities);
        viewModel.getCheckoutSummary().observe(getViewLifecycleOwner(), this::renderSummary);
        viewModel.getCheckoutResult().observe(getViewLifecycleOwner(), this::renderCheckoutResult);
        viewModel.getCheckoutInFlight().observe(getViewLifecycleOwner(), isInFlight ->
                binding.buttonCheckout.setEnabled(!Boolean.TRUE.equals(isInFlight))
        );
    }

    private void renderSummary(CheckoutSummary summary) {
        if (summary == null) {
            return;
        }
        Locale locale = Locale.getDefault();
        binding.textSubtotal.setText(getString(
                R.string.summary_subtotal,
                MoneyFormatters.formatCurrency(summary.getSubtotalMinor(), locale)
        ));
        binding.textDiscount.setText(getString(
                R.string.summary_discount,
                MoneyFormatters.formatCurrency(summary.getBargainDiscountMinor(), locale)
        ));

        long targetTotal = summary.getTotalMinor();
        if (targetTotal != currentAnimatedTotal) {
            ValueAnimator animator = ValueAnimator.ofFloat(currentAnimatedTotal, targetTotal);
            animator.setDuration(400);
            animator.addUpdateListener(animation -> {
                float animatedValue = (float) animation.getAnimatedValue();
                binding.textTotal.setText(getString(
                        R.string.summary_total,
                        MoneyFormatters.formatCurrency((long) animatedValue, locale)
                ));
            });
            animator.start();
            currentAnimatedTotal = targetTotal;
        }

        binding.textItemCount.setText(getString(R.string.summary_items, summary.getTotalItems()));
    }

    private void renderCheckoutResult(CheckoutResult result) {
        if (result == null) {
            return;
        }
        if (result.isSuccess()) {
            binding.textCheckoutResult.setText(R.string.checkout_success);
            return;
        }

        if (result.getFailureCategory() == CheckoutResult.FailureCategory.VALIDATION) {
            switch (result.getValidationErrorCode()) {
                case EMPTY_CART:
                    binding.textCheckoutResult.setText(R.string.error_empty_cart);
                    return;
                case INVALID_QUANTITY:
                    binding.textCheckoutResult.setText(getString(
                            R.string.error_invalid_quantity,
                            safeItemName(result.getItemName())
                    ));
                    return;
                case EXCEEDS_STOCK:
                    binding.textCheckoutResult.setText(getString(
                            R.string.error_exceeds_stock,
                            safeItemName(result.getItemName())
                    ));
                    return;
                case NONE:
                default:
                    break;
            }
        }

        if (result.getFailureCategory() == CheckoutResult.FailureCategory.STORAGE) {
            binding.textCheckoutResult.setText(R.string.error_storage);
            return;
        }

        binding.textCheckoutResult.setText(R.string.error_unknown);
    }

    private String safeItemName(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            return getString(R.string.label_item);
        }
        return itemName;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}