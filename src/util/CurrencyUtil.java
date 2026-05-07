package util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Utility class for formatting Vietnamese Dong (VNĐ) currency
 * Format: 123.456.789 VNĐ (with thousand separator as dot)
 */
public final class CurrencyUtil {

    private static final DecimalFormatSymbols VN_SYMBOLS = new DecimalFormatSymbols(new Locale("vi", "VN"));
    private static final DecimalFormat VN_CURRENCY = new DecimalFormat("#,##0", VN_SYMBOLS);

    static {
        VN_SYMBOLS.setGroupingSeparator('.');
    }

    private CurrencyUtil() {
    }

    /**
     * Format amount to Vietnamese Dong currency format
     * 
     * @param amount the amount to format
     * @return formatted string like "123.456.789 VNĐ"
     */
    public static String formatVND(long amount) {
        return formatVND((double) amount);
    }

    /**
     * Format amount to Vietnamese Dong currency format
     * 
     * @param amount the amount to format
     * @return formatted string like "123.456.789 VNĐ"
     */
    public static String formatVND(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            return "0 VNĐ";
        }
        long roundedAmount = Math.round(amount);
        return VN_CURRENCY.format(roundedAmount) + " VNĐ";
    }

    /**
     * Format amount to Vietnamese Dong currency format without suffix "VNĐ"
     * 
     * @param amount the amount to format
     * @return formatted string like "123.456.789"
     */
    public static String formatVNDNumber(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            return "0";
        }
        long roundedAmount = Math.round(amount);
        return VN_CURRENCY.format(roundedAmount);
    }

    /**
     * Parse VND string and return amount
     * 
     * @param vndString string like "123456789" or with separators
     * @return parsed amount
     */
    public static long parseVND(String vndString) {
        if (vndString == null || vndString.trim().isEmpty()) {
            return 0;
        }
        try {
            // Remove "VNĐ", spaces, and thousand separators
            String cleaned = vndString.replaceAll("[^0-9]", "");
            return Long.parseLong(cleaned);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
