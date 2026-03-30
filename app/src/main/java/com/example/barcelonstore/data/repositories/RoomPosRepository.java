package com.example.barcelonstore.data.repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.example.barcelonstore.data.local.AppDatabase;
import com.example.barcelonstore.data.local.dao.InventoryDao;
import com.example.barcelonstore.data.local.dao.SaleDao;
import com.example.barcelonstore.data.local.entity.InventoryItemEntity;
import com.example.barcelonstore.data.local.entity.SaleEntity;
import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.InventoryItem;
import com.example.barcelonstore.domain.repositories.PosRepository;
import com.example.barcelonstore.presentation.util.MoneyFormatters;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RoomPosRepository implements PosRepository {
    private final AppDatabase database;
    private final InventoryDao inventoryDao;
    private final SaleDao saleDao;
    private final ExecutorService ioExecutor;

    public RoomPosRepository(AppDatabase database) {
        this.database = database;
        this.inventoryDao = database.inventoryDao();
        this.saleDao = database.saleDao();
        this.ioExecutor = Executors.newSingleThreadExecutor();
    }

    @Override
    public LiveData<List<InventoryItem>> observeInventory() {
        return Transformations.map(inventoryDao.observeAll(), entities -> {
            List<InventoryItem> items = new ArrayList<>();
            if (entities == null) {
                return items;
            }
            for (InventoryItemEntity entity : entities) {
                items.add(new InventoryItem(
                        entity.getId(),
                        entity.getName(),
                        entity.getStockCount(),
                    entity.getUnitPriceMinor()
                ));
            }
            return items;
        });
    }

    @Override
    public void seedInventoryIfEmpty() {
        ioExecutor.execute(() -> {
            if (inventoryDao.count() == 0) {
                List<InventoryItemEntity> seedItems = new ArrayList<>();
                seedItems.add(new InventoryItemEntity("rice", "Rice Sack", 20, 125000L));
                seedItems.add(new InventoryItemEntity("corn", "Corn Sack", 15, 98000L));
                seedItems.add(new InventoryItemEntity("feeds", "Feeds Sack", 30, 76000L));
                seedItems.add(new InventoryItemEntity("sugar", "Sugar Sack", 18, 134000L));
                seedItems.add(new InventoryItemEntity("flour", "Flour Sack", 10, 89000L));
                inventoryDao.insertAll(seedItems);
            }
        });
    }

    @Override
    public CheckoutResult processCheckout(List<CartEntry> cartEntries, CheckoutSummary summary) {
        final CheckoutResult[] result = new CheckoutResult[1];
        try {
            database.runInTransaction(() -> {
                for (CartEntry entry : cartEntries) {
                    InventoryItemEntity item = inventoryDao.findByIdSync(entry.getItemId());
                    if (item == null) {
                        throw new CheckoutException("Item not found: " + entry.getName());
                    }
                    if (entry.getQuantity() > item.getStockCount()) {
                        throw new CheckoutException("Insufficient stock for " + entry.getName());
                    }

                    int updatedStock = item.getStockCount() - entry.getQuantity();
                    inventoryDao.updateStock(entry.getItemId(), updatedStock);
                }

                SaleEntity sale = new SaleEntity(
                        buildItemsSnapshot(cartEntries),
                        summary.getTotalItems(),
                        summary.getSubtotalMinor(),
                        summary.getBargainDiscountMinor(),
                        summary.getTotalMinor(),
                        "Cash",
                        System.currentTimeMillis()
                );
                saleDao.insert(sale);
                result[0] = CheckoutResult.success();
            });
        } catch (CheckoutException exception) {
            return CheckoutResult.storageFailure();
        } catch (Exception exception) {
            return CheckoutResult.unknownFailure();
        }

        return result[0] == null ? CheckoutResult.unknownFailure() : result[0];
    }

    private String buildItemsSnapshot(List<CartEntry> cartEntries) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < cartEntries.size(); i++) {
            CartEntry entry = cartEntries.get(i);
            if (i > 0) {
                builder.append(" | ");
            }
            builder.append(String.format(
                    Locale.getDefault(),
                    "%s x%d @ %s",
                    entry.getName(),
                    entry.getQuantity(),
                    MoneyFormatters.formatCurrency(entry.getUnitPriceMinor(), Locale.getDefault())
            ));
        }
        return builder.toString();
    }

    private static class CheckoutException extends RuntimeException {
        CheckoutException(String message) {
            super(message);
        }
    }
}