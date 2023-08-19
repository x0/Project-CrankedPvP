package net.crankedpvp.monthlycrates.managers;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.inventory.MonthlyCrateInventory;
import net.crankedpvp.monthlycrates.struct.LootType;
import net.crankedpvp.monthlycrates.struct.MonthlyCrate;
import net.crankedpvp.monthlycrates.struct.Reward;
import net.crankedpvp.monthlycrates.utils.Base64;
import org.apache.commons.lang.Validate;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class MonthlyCrateManager {

    private final MonthlyCratesPlugin plugin;
    public MonthlyCrateManager(MonthlyCratesPlugin plugin) {
        this.plugin = plugin;
        this.monthlyCrates = Maps.newConcurrentMap();
        this.monthlyCrateBeingOpened = Maps.newConcurrentMap();
    }

    @Getter
    private final Map<String, MonthlyCrate> monthlyCrates;

    @Getter
    private final Map<UUID, MonthlyCrateInventory> monthlyCrateBeingOpened;

    public void initializeAll() {
        File[] files = (new File(this.plugin.getDataFolder(), "MonthlyCrates")).listFiles();
        assert files != null;
        Arrays.stream(files)
                .filter(file -> !file.getName().startsWith("-"))
                .filter(file -> file.getName().endsWith(".yml"))
                .forEach(file -> {
                    try {
                        initialize(file.getName().replace(".yml", ""));
                    } catch (NullPointerException exception) {
                        System.out.println("[MonthlyCrates] Failed to register monthlycrate: " + file.getName().replace(".yml", ""));
                    }
                });
    }

    public void initialize(String name) {
        File file = new File(this.plugin.getDataFolder(), "MonthlyCrates/" + name + ".yml");
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        String displayName = yamlConfiguration.getString("Item.Display.Name");
        List<String> displayLore = yamlConfiguration.getStringList("Item.Display.Lore");
        Material material = Material.valueOf(yamlConfiguration.getString("Item.Material").toUpperCase());
        boolean glowing = yamlConfiguration.getBoolean("Item.Glowing");
        List<Reward> rewards = getRewards(yamlConfiguration);
        int amountOfRewards = yamlConfiguration.contains("Reward.Amount") ? yamlConfiguration.getInt("Reward.Amount") : 0;
        MonthlyCrate monthlyCrate = new MonthlyCrate(name, displayName, displayLore, material, glowing, amountOfRewards, rewards);
        this.register(monthlyCrate);
        System.out.println("[MonthlyCrates] Registered monthlycrate: " + name);
    }

    private List<Reward> getRewards(FileConfiguration fileConfiguration) {
        List<Reward> rewards = new ArrayList<>();
        if (fileConfiguration.getConfigurationSection("rewards") == null) return rewards;
        fileConfiguration.getConfigurationSection("rewards").getKeys(false).forEach(key -> {
            ItemStack itemStack = null;
            try {
                itemStack = Base64.deserialize(fileConfiguration.getConfigurationSection("rewards." + key).getString("item").replace("\r\n", ""));
            } catch (IOException|ClassNotFoundException e) {
                e.printStackTrace();
            }
            Reward reward = new Reward(itemStack, fileConfiguration.getConfigurationSection("rewards." + key).getDouble("chance"), LootType.valueOf(fileConfiguration.getConfigurationSection("rewards." + key).getString("loot-type").toUpperCase()), fileConfiguration.getConfigurationSection("rewards."+key).getString("special-name"));
            rewards.add(reward);
            System.out.println("added reward: " + reward.getGetSpecialName());
        });
        return rewards;
    }

    public void createDefaultConfig(String name) {
        File file = new File(this.plugin.getDataFolder(), "MonthlyCrates/" + name + ".yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.set("Item.Display.Name", "&f&ki&r&5✧&f&ki&r &f&lCRANKED CRATE: &6&lExample &f&ki&r&5✧&f&ki&r");
        yamlConfiguration.set("Item.Display.Lore", Arrays.asList("&7&oUnlocked by %player% from &f&nbuy.crankedpvp.org",
                "",
                "&f&lADMIN ITEMS",
                "%admin-rewards% %color-&f&l%",
                "",
                "&e&lCOSMETIC ITEMS",
                "%cosmetic-rewards% %color-&e&l%",
                "",
                "&6&lTREASURE ITEMS",
                "%treasure-rewards% %color-&6&l%",
                "",
                "&d&lBONUS ITEMS",
                "%bonus-rewards% %color-&d&l%"));
        yamlConfiguration.set("Item.Material", Material.ENDER_CHEST.name());
        yamlConfiguration.set("Item.Glowing", true);
        yamlConfiguration.set("Reward.Amount", 9);
        try {
            yamlConfiguration.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void reloadMonthlyCrate(String monthlycrate) {
        if (isMonthlyCrate(monthlycrate)) {
            removeMonthlyCrate(monthlycrate);
            initialize(monthlycrate);
        } else {
            System.out.println("[-] Failure reloading monthlycrate, " + monthlycrate);
        }
    }

    public void register(MonthlyCrate monthlyCrate) {
        try {
            this.monthlyCrates.put(monthlyCrate.getId(), monthlyCrate);
            this.plugin.getLogger().info("Successfully registered monthlyCrate: " + monthlyCrate.getId());
        } catch (Exception var3) {
            System.err.println("&8(&c!&8) Failed to register monthlyCrate, " + monthlyCrate.getId());
        }
    }

    public boolean isMonthlyCrate(String name) {
        return (getMonthlyCrate(name) != null);
    }

    public MonthlyCrate getMonthlyCrate(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        return this.monthlyCrates.get(name);
    }

    public void clearMonthlyCrateMap() {
        this.monthlyCrates.clear();
    }

    public void removeMonthlyCrate(String monthlycrate) {
        this.monthlyCrates.remove(monthlycrate);
    }

    public Collection<MonthlyCrate> getMonthlyCrateObjects() {
        return Collections.unmodifiableCollection(this.monthlyCrates.values());
    }

    public MonthlyCrate select(Collection<MonthlyCrate> monthlyCrateCollection) {
        return (monthlyCrateCollection.size() > 0) ? ImmutableList.copyOf(monthlyCrateCollection).get(ThreadLocalRandom.current().nextInt(monthlyCrateCollection.size())) : null;
    }

    public static boolean isMonthlyCrate(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if (nbtItem.hasNBTData()) {
            if (nbtItem.hasKey("crankedCustomItem")) {
                return nbtItem.getString("crankedCustomItem").equalsIgnoreCase("monthlyCrate");
            }
        }
        return false;
    }

    public void deleteConfig(String name) {
        File file = new File(this.plugin.getDataFolder(), "MonthlyCrates/" + name + ".yml");
        if (file.exists())
            file.delete();
    }
}
