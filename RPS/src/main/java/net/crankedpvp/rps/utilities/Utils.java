// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.utilities;

import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import org.apache.commons.lang.Validate;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Utils {
    private Utils() {
        throw new UnsupportedOperationException();
    }

    public static String convertSeconds(int input) {
        Validate.isTrue(input > 0, "Why are you even trying to convert: " + input + "?");
        int days = (int)TimeUnit.SECONDS.toDays(input);
        StringBuilder builder = new StringBuilder(days > 0 ? Utils.pluralize("^# day^s", days) : "");
        int hours = (int)(TimeUnit.SECONDS.toHours(input) - TimeUnit.DAYS.toHours(days));
        builder.append(hours > 0 ? (builder.toString().equals("") ? "" : ", ") + Utils.pluralize("^# hour^s", hours) : "");
        int minutes = (int)(TimeUnit.SECONDS.toMinutes(input) - TimeUnit.HOURS.toMinutes(hours) - TimeUnit.DAYS.toMinutes(days));
        builder.append(minutes > 0 ? (builder.toString().equals("") ? "" : ", ") + Utils.pluralize("^# minute^s", minutes) : "");
        int seconds = (int)(TimeUnit.SECONDS.toSeconds(input) - TimeUnit.MINUTES.toSeconds(minutes) - TimeUnit.HOURS.toSeconds(hours) - TimeUnit.DAYS.toSeconds(days));
        builder.append(seconds > 0 ? (builder.toString().equals("") ? "" : ", ") + Utils.pluralize("^# second^s", seconds) : "");
        return builder.toString();
    }

    private static String pluralize(String text, int value) {
        return text.replace("^s", value > 1 ? "s" : "").replace("^#", String.valueOf(value));
    }

    public static String getMachineIP() {
        try {
            return new BufferedReader(new InputStreamReader(new URL("http://checkip.amazonaws.com").openStream())).readLine();
        }
        catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isDouble(String input) {
        return Doubles.tryParse(StringUtils.deleteWhitespace(input)) != null;
    }

    public static boolean isInt(String input) {
        return Ints.tryParse(StringUtils.deleteWhitespace(input)) != null;
    }

    public static boolean isLong(String input) {
        return Longs.tryParse(StringUtils.deleteWhitespace(input)) != null;
    }

    public static boolean isList(FileConfiguration file, String path) {
        return Utils.isList(file.get(path));
    }

    public static boolean isList(Object obj) {
        return obj instanceof ArrayList;
    }

    public static void bcMsg(String input) {
        Bukkit.broadcastMessage(Utils.colorize(input));
    }

    public static void bcMsg(List<String> input) {
        input.forEach(Utils::bcMsg);
    }

    @Deprecated
    public static void bcMsg(Object input) {
        Utils.bcMsg(String.valueOf(input));
    }

    public static void msgConsole(String message) {
        Bukkit.getConsoleSender().sendMessage(Utils.colorize(message));
    }

    public static void msgConsole(List<String> message) {
        message.forEach(Utils::msgConsole);
    }

    public static void msg(CommandSender target, String message) {
        Validate.notNull(target, "The commandsender can't be null");
        target.sendMessage(Utils.colorize(message));
    }

    public static void msg(CommandSender target, List<String> message) {
        Validate.notNull(target, "The commandsender can't be null");
        Utils.colorize(message).forEach(target::sendMessage);
    }

    public static void msg(CommandSender target, String[] message) {
        Validate.notNull(target, "The commandsender can't be null");
        target.sendMessage(Utils.colorize(message));
    }

    public static void msg(CommandSender target, String message, Map<String, String> map, boolean ignoreCase) {
        Utils.msg(target, Utils.placeHolder(message, map, ignoreCase));
    }

    public static void msg(CommandSender target, List<String> message, Map<String, String> map, boolean ignoreCase) {
        Utils.msg(target, Utils.placeHolder(message, map, ignoreCase));
    }

    public static void msg(CommandSender target, String[] message, Map<String, String> map, boolean ignoreCase) {
        Utils.msg(target, Utils.placeHolder(message, map, ignoreCase));
    }

    public static void msg(CommandSender target, FileConfiguration file, String path) {
        Utils.msg(target, null, false, file, path);
    }

    public static void msg(CommandSender target, Map<String, String> map, boolean replace, FileConfiguration file, String path) {
        Validate.notNull(file, "The file can't be null");
        Validate.notNull(file, "The path can't be null");
        if (Utils.isList(file, path)) {
            Utils.msg(target, file.getStringList(path), map, replace);
        } else {
            Utils.msg(target, file.getString(path), map, replace);
        }
    }

    public static String placeHolder(String str, Map<String, String> map, boolean ignoreCase) {
        Validate.notNull(str, "The string can't be null!");
        if (map == null) {
            return str;
        }
        for (Map.Entry<String, String> entr : map.entrySet()) {
            String string = str = ignoreCase ? Utils.replaceIgnoreCase(str, entr.getKey(), entr.getValue()) : str.replace(entr.getKey(), entr.getValue());
        }
        return str;
    }

    public static String[] placeHolder(String[] array, Map<String, String> map, boolean ignoreCase) {
        Validate.notNull(array, "The string array can't be null!");
        Validate.noNullElements(array, "The string array can't have null elements!");
        String[] newarr = Arrays.copyOf(array, array.length);
        if (map == null) {
            return newarr;
        }
        int i = 0;
        while (i < newarr.length) {
            newarr[i] = Utils.placeHolder(newarr[i], map, ignoreCase);
            ++i;
        }
        return newarr;
    }

    public static List<String> placeHolder(List<String> coll, Map<String, String> map, boolean ignoreCase) {
        Validate.notNull(coll, "The string collection can't be null!");
        Validate.noNullElements(coll, "The string collection can't have null elements!");
        if (map == null) {
            return coll;
        }
        return coll.stream().map(str -> Utils.placeHolder(str, map, ignoreCase)).collect(Collectors.toList());
    }

    public static boolean isStringAllowed(String message, boolean ignoreSpace) {
        return ignoreSpace ? StringUtils.isAlphanumericSpace(message) : StringUtils.isAlphanumeric(message);
    }

    public static String capitalize(String string, boolean reset) {
        Validate.notNull(string, "Null string object can't be capitalized!");
        return StringUtils.capitalize(reset ? string.toLowerCase() : string);
    }

    public static int getRandomInt(int lowerBound, int upperBound) {
        Validate.isTrue(upperBound > lowerBound, "uppderBound should be > lowerBound, min: " + lowerBound + ", max: " + upperBound);
        return ThreadLocalRandom.current().nextInt(lowerBound, upperBound + 1);
    }

    public static String colorize(String msg) {
        Validate.notNull(msg, "The string can't be null!");
        return ChatColor.translateAlternateColorCodes('&', msg);
    }

    public static String[] colorize(String[] array) {
        Validate.notNull(array, "The string array can't be null!");
        Validate.noNullElements(array, "The string array can't have null elements!");
        String[] newarr = Arrays.copyOf(array, array.length);
        int i = 0;
        while (i < newarr.length) {
            newarr[i] = Utils.colorize(newarr[i]);
            ++i;
        }
        return newarr;
    }

    public static List<String> colorize(List<String> coll) {
        Validate.notNull(coll, "The string collection can't be null!");
        Validate.noNullElements(coll, "The string collection can't have null elements!");
        coll.replaceAll(Utils::colorize);
        return coll;
    }

    public static String filterSpecialChars(String str) {
        return Objects.isNull(str) || StringUtils.deleteWhitespace(str).equals("") ? str : str.replaceAll("[^a-zA-Z0-9 ]", "");
    }

    public static int getPlayerPing(CommandSender player) {
        if (!(player instanceof Player)) {
            return 0;
        }
        try {
            Class<?> craftPlayer = Class.forName("org.bukkit.craftbukkit." + Utils.getServerVersion() + ".entity.CraftPlayer");
            Object converted = craftPlayer.cast(player);
            Method handle = converted.getClass().getMethod("getHandle");
            Object entityPlayer = handle.invoke(converted);
            Field pingField = entityPlayer.getClass().getField("ping");
            return pingField.getInt(entityPlayer);
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static String getServerVersion() {
        String pkg;
        String version;
        Pattern brand = Pattern.compile("(v|)[0-9][_.][0-9][_.][R0-9]*");
        return brand.matcher(version = (pkg = Bukkit.getServer().getClass().getPackage().getName()).substring(pkg.lastIndexOf(46) + 1)).matches() ? version : null;
    }

    public static Map<Integer, ItemStack> addItems(Inventory inv, ItemStack ... items) {
        ItemStack[] filteredItems = Stream.of(items).filter(Objects::nonNull).toArray(ItemStack[]::new);
        return inv.addItem(filteredItems);
    }

    public static String replaceIgnoreCase(String text, String searchString, String replacement) {
        int start;
        if (StringUtils.isEmpty(text) || StringUtils.isEmpty(searchString) || replacement == null) {
            return text;
        }
        int max = -1;
        String searchText = text.toLowerCase();
        int end = searchText.indexOf(searchString = searchString.toLowerCase(), start = 0);
        if (end == -1) {
            return text;
        }
        int replLength = searchString.length();
        int increase = replacement.length() - replLength;
        increase = increase < 0 ? 0 : increase;
        StringBuilder buf = new StringBuilder(text.length() + (increase *= 16));
        while (end != -1) {
            buf.append(text, start, end).append(replacement);
            start = end + replLength;
            if (--max == 0) break;
            end = searchText.indexOf(searchString, start);
        }
        return buf.append(text, start, text.length()).toString();
    }

    public static boolean isServerOld() {
        String version = Bukkit.getVersion();
        return version.contains("1.8");
    }

    public static ItemStack getMainItem(Player player) {
        ItemStack item = player.getItemInHand();
        return item == null || item.getType() == Material.AIR ? null : item;
    }

    public static boolean isSimilar(ItemStack stack, ItemStack stack2, boolean durability) {
        boolean a;
        boolean bl = a = stack2.getType() == stack.getType() && stack2.hasItemMeta() == stack.hasItemMeta() && (!stack2.hasItemMeta() || Bukkit.getItemFactory().equals(stack2.getItemMeta(), stack.getItemMeta()));
        return durability ? a : a && stack2.getDurability() == stack.getDurability();
    }

    public static String arrayToUpperCase(String name, String splitter) {
        String[] split = StringUtils.splitByWholeSeparator(name, splitter);
        StringBuilder buff = new StringBuilder();
        String[] stringArray = split;
        int n = split.length;
        int n2 = 0;
        while (n2 < n) {
            String str = stringArray[n2];
            buff.append(StringUtils.capitalize(str.toLowerCase()) + " ");
            ++n2;
        }
        return buff.substring(0, buff.toString().length() - 1);
    }

    public static void debug(JavaPlugin plugin, Map<String, String> map, String ... messages) {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println();
        String name = plugin.getDescription().getName() + " ";
        String desc = plugin.getDescription().getVersion();
        System.out.println("           " + name + desc);
        System.out.println();
        String[] stringArray = messages;
        int n = messages.length;
        int n2 = 0;
        while (n2 < n) {
            String msg = stringArray[n2];
            System.err.println(Utils.placeHolder(msg, map, false));
            ++n2;
        }
        System.out.println();
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }

    public static void debug(JavaPlugin plugin, String ... messages) {
        Utils.debug(plugin, null, messages);
    }

    public static double round(double value, int places) {
        if (places < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal bd = new BigDecimal(String.valueOf(value));
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
 