package com.example.barcelonstore.presentation.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public final class MoneyFormatters {
    private MoneyFormatters() {
    }

    public static String formatCurrency(long minorUnits, Locale locale) {
        Locale safeLocale = locale == null ? Locale.getDefault() : locale;
        NumberFormat formatter = NumberFormat.getCurrencyInstance(safeLocale);
        return formatter.format(BigDecimal.valueOf(minorUnits, 2));
    }

    public static long parseMinorUnits(String rawValue, Locale locale) {
        if (rawValue == null || rawValue.trim().isEmpty()) {
            return 0L;
        }

        Locale safeLocale = locale == null ? Locale.getDefault() : locale;
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(safeLocale);
        char decimalSeparator = symbols.getDecimalSeparator();
        char groupingSeparator = symbols.getGroupingSeparator();

        StringBuilder normalized = new StringBuilder();
        boolean seenDecimal = false;

        for (char c : rawValue.trim().toCharArray()) {
            if (Character.isDigit(c)) {
                normalized.append(c);
                continue;
            }
            if (!seenDecimal && (c == decimalSeparator || c == '.')) {
                normalized.append('.');
                seenDecimal = true;
                continue;
            }
            if (c == groupingSeparator || Character.isWhitespace(c) || c == ',') {
                continue;
            }
        }

        if (normalized.length() == 0 || normalized.toString().equals(".")) {
            return 0L;
        }

        try {
            BigDecimal amount = new BigDecimal(normalized.toString());
            if (amount.signum() <= 0) {
                return 0L;
            }
            return amount
                    .movePointRight(2)
                    .setScale(0, RoundingMode.HALF_UP)
                    .longValueExact();
        } catch (Exception ignored) {
            return 0L;
        }
    }
}