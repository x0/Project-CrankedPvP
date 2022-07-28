package net.crankedpvp.crankedutils.utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class NumberUtils {

    private static final NumberFormat nf = NumberFormat.getIntegerInstance();

    public static String formatMoney(double amount) {
        return new DecimalFormat("#,##0").format(new BigDecimal(amount));
    }

    public static String formatNum(int number) {
        return nf.format(number);
    }

    public static String formatNum(long number) {
        return nf.format(number);
    }

    public static String formatNum(double number) {
        return nf.format(number);
    }

    public static String formatNum(float number) {
        return nf.format(number);
    }

    public static double round (double value, int precision) {
        int scale = (int) Math.pow(10, precision);
        return (double) Math.round(value * scale) / scale;
    }
}
