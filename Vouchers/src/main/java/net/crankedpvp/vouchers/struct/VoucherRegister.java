package net.crankedpvp.vouchers.struct;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.vouchers.VouchersPlugin;
import org.apache.commons.lang.Validate;
import org.bukkit.Material;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class VoucherRegister {

    private final VouchersPlugin plugin;
    public VoucherRegister(VouchersPlugin plugin) {
        this.plugin = plugin;
        this.vouchers = Maps.newConcurrentMap();
    }

    @Getter
    private final Map<String, Voucher> vouchers;

    public void initializeVouchers() {
        File[] files = (new File(this.plugin.getDataFolder(), "Vouchers")).listFiles();
        assert files != null;
        Arrays.stream(files)
                .filter(file -> !file.getName().startsWith("-"))
                .forEach(file -> {
                    try {
                        initialize(file.getName().replace(".yml", ""));
                    } catch (NullPointerException exception) {
                        System.out.println("[Vouchers] Failed to register voucher: " + file.getName().replace(".yml", ""));
                    }
                });
    }

    public void initialize(String name) {
        File file = new File(this.plugin.getDataFolder(), "Vouchers/" + name + ".yml");
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
        String displayName = yamlConfiguration.getString("Item.Display.Name");
        List<String> displayLore = yamlConfiguration.getStringList("Item.Display.Lore");
        boolean glowing = yamlConfiguration.contains("Item.Display.Glowing") && yamlConfiguration.getBoolean("Item.Display.Glowing");
        List<String> executeCommands = yamlConfiguration.getStringList("Misc.Commands");
        List<String> blockedPermissions = yamlConfiguration.getStringList("Misc.BlockedPermissions");
        List<String> messages = yamlConfiguration.getStringList("Misc.Messages");
        Material material = Material.valueOf(yamlConfiguration.getString("Item.Material").toUpperCase());
        Voucher voucher = new Voucher(name, material, displayName, displayLore, glowing, executeCommands, blockedPermissions, messages);
        register(voucher);
    }



    public void createDefaultConfig(String name) {
        File file = new File(this.plugin.getDataFolder(), "Vouchers/" + name + ".yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.set("Item.Display.Name", "&7[Default Voucher Name]");
        yamlConfiguration.set("Item.Display.Lore", Arrays.asList("Lore Line One", "Lore Line Two"));
        yamlConfiguration.set("Item.Display.Glowing", true);
        yamlConfiguration.set("Item.Material", Material.ENDER_CHEST.name());
        yamlConfiguration.set("Misc.Commands", Arrays.asList("command to execute on %player%", "command to execute on %player% 2"));
        yamlConfiguration.set("Misc.BlockedPermissions", Arrays.asList("luckperms.rank.example"));
        yamlConfiguration.set("Misc.Messages", Arrays.asList("message 1"));
        try {
            yamlConfiguration.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void reloadVoucher(String voucher) {
        if (isVoucher(voucher)) {
            removeVoucher(voucher);
            initialize(voucher);
        } else {
            System.out.println("[-] Failure reloading voucher, " + voucher);
        }
    }

    public void register(Voucher voucher) {
        try {
            this.vouchers.put(voucher.getId(), voucher);
            this.plugin.getLogger().info("Successfully registered voucher: " + voucher.getId());
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register voucher, " + voucher.getId());
        }
    }

    public boolean isVoucher(String name) {
        return (getVoucher(name) != null);
    }

    public Voucher getVoucher(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.vouchers.get(name);
    }

    public void clearVouchersMap() {
        this.vouchers.clear();
    }

    public void removeVoucher(String voucher) {
        this.vouchers.remove(voucher);
    }

    public Collection<Voucher> getVoucherObjects() {
        return Collections.unmodifiableCollection(this.vouchers.values());
    }

    public Voucher select(Collection<Voucher> voucherCollection) {
        return (voucherCollection.size() > 0) ? ImmutableList.copyOf(voucherCollection).get(ThreadLocalRandom.current().nextInt(voucherCollection.size())) : null;
    }

    public static boolean isVoucher(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if (nbtItem.hasNBTData()) {
            if (nbtItem.hasKey("crankedCustomItem")) {
                return nbtItem.getString("crankedCustomItem").equalsIgnoreCase("voucher");
            }
        }
        return false;
    }

    public void deleteConfig(String name) {
        File file = new File(this.plugin.getDataFolder(), "Vouchers/" + name + ".yml");
        if (file.exists())
            file.delete();
    }
}
