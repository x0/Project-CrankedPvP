package net.crankedpvp.crankedutils.utils;

import org.bukkit.ChatColor;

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

    private static final String[] suffix = new String[]{"","k", "m", "b", "t"};
    private static final int MAX_LENGTH = 4;

    public static String coolFormat(double number) {
        String r = new DecimalFormat("##0E0").format(number);
        r = r.replaceAll("E[0-9]", suffix[Character.getNumericValue(r.charAt(r.length() - 1)) / 3]);
        while(r.length() > MAX_LENGTH || r.matches("[0-9]+\\.[a-z]")){
            r = r.substring(0, r.length()-2) + r.substring(r.length() - 1);
        }
        return r;
    }

    public static double getValueFromFormat(String formatted_value) {
        String numb_val = ChatColor.stripColor(formatted_value.replaceAll(",", "").replace("$", "")).toLowerCase();
        numb_val = numb_val.replace("k", "000");
        numb_val = numb_val.replace("million", "000000");
        numb_val = numb_val.replace("billion", "000000000");
        numb_val = numb_val.replace("trillion", "000000000000");
        numb_val = numb_val.replace("mil", "000000");
        numb_val = numb_val.replace("bil", "000000000");
        numb_val = numb_val.replace("tril", "000000000000");
        numb_val = numb_val.replace("m", "000000");
        numb_val = numb_val.replace("b", "000000000");
        numb_val = numb_val.replace("t", "000000000000");
        try {
            return Long.parseLong(numb_val);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
