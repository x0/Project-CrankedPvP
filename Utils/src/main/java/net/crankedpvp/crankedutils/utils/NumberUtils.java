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

    private static String[] suffix = new String[]{"","k", "m", "b", "t"};
    private static int MAX_LENGTH = 4;

    public static String coolFormat(double number) {
        String r = new DecimalFormat("##0E0").format(number);
        r = r.replaceAll("E[0-9]", suffix[Character.getNumericValue(r.charAt(r.length() - 1)) / 3]);
        while(r.length() > MAX_LENGTH || r.matches("[0-9]+\\.[a-z]")){
            r = r.substring(0, r.length()-2) + r.substring(r.length() - 1);
        }
        return r;
    }
}
