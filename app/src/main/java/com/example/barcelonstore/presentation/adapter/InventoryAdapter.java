package com.example.barcelonstore.presentation.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.barcelonstore.R;
import com.example.barcelonstore.databinding.ItemInventoryBinding;
import com.example.barcelonstore.domain.models.InventoryItem;
import com.example.barcelonstore.presentation.util.MoneyFormatters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.InventoryViewHolder> {
    public interface OnCartActionListener {
        void onAdd(InventoryItem item);

        void onRemove(InventoryItem item);
    }

    private final OnCartActionListener listener;
    private final List<InventoryItem> items = new ArrayList<>();
    private Map<String, Integer> quantities = new HashMap<>();

    public InventoryAdapter(OnCartActionListener listener) {
        this.listener = listener;
    }

    public void submitItems(List<InventoryItem> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    public void submitQuantities(Map<String, Integer> newQuantities) {
        quantities = newQuantities == null ? new HashMap<>() : new HashMap<>(newQuantities);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public InventoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemInventoryBinding binding = ItemInventoryBinding.inflate(inflater, parent, false);
        return new InventoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull InventoryViewHolder holder, int position) {
        holder.bind(items.get(position), quantities.getOrDefault(items.get(position).getId(), 0), listener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class InventoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemInventoryBinding binding;

        InventoryViewHolder(ItemInventoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(InventoryItem item, int selectedQuantity, OnCartActionListener listener) {
            binding.textName.setText(item.getName());
            binding.textPrice.setText(binding.getRoot().getContext().getString(
                    R.string.label_price,
                    MoneyFormatters.formatCurrency(item.getUnitPriceMinor(), java.util.Locale.getDefault())
            ));
            binding.textStock.setText(binding.getRoot().getContext().getString(
                    R.string.label_stock,
                    item.getStockCount()
            ));
            binding.textQuantity.setText(String.valueOf(selectedQuantity));
            binding.buttonAdd.setOnClickListener(view -> listener.onAdd(item));
            binding.buttonRemove.setOnClickListener(view -> listener.onRemove(item));
        }
    }
}