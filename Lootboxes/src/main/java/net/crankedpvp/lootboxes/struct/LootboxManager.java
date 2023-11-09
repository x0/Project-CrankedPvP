package net.crankedpvp.lootboxes.struct;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.language.Config;
import net.crankedpvp.lootboxes.language.Language;
import net.crankedpvp.lootboxes.utils.ItemStackSerializer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class LootboxManager {

    private final CrankedLootboxes plugin;
    public LootboxManager(CrankedLootboxes plugin) {
        this.plugin = plugin;
    }

    public static boolean isLootbox(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.getOrCreateCompound("cosmicData").hasKey("customItem")) return false;
        return nbtItem.getCompound("cosmicData").hasKey("lootboxID");
    }

    public static boolean isLootboxHalfGenerator(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return (nbtItem.hasKey("leftOrRightHalf"));
    }

    public static boolean isLootboxHalf(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("halfLootbox")) return false;
        return nbtItem.hasKey("side");
    }

    public static boolean doesLootboxBroadcast(ItemStack itemStack) {
        if(!isLootbox(itemStack)) return false;
        if (itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getBoolean("broadcast");
    }

    public void createDefaultConfig(String name) {
        createDefaultConfig(name, 3);
    }

    public void createDefaultConfig(String name, int amountOfRewards) {
        File file = new File(this.plugin.getDataFolder(), "Lootboxes/" + name + ".yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        String[] colors = new String[]{"&a", "&b", "&c", "&d", "&e", "&2", "&3", "&4", "&5", "&6", "&9"};
        String color = colors[ThreadLocalRandom.current().nextInt(1, 10)];
        yamlConfiguration.set("Item.Display.Name", "&f&ki&r " + color + "&l" + StringUtils.toNiceString(name) + " &f&ki&r &f&lLootbox");
        yamlConfiguration.set("Item.Display.Header", Config.LOOTBOX_HEADER.getValuesAsList());
        yamlConfiguration.set("Item.Display.Footer", Config.LOOTBOX_FOOTER.getValuesAsList());
        yamlConfiguration.set("Item.Reward.Title", "" + Config.LOOTBOX_REWARD_TITLE.getValue());
        yamlConfiguration.set("Item.Reward.Line", "" + Config.LOOTBOX_REWARD_LINE.getValue());
        yamlConfiguration.set("Item.Jackpot.Title", "" + Config.LOOTBOX_JACKPOT_TITLE.getValue());
        yamlConfiguration.set("Item.Jackpot.Line", "" + Config.LOOTBOX_JACKPOT_LINE.getValue());
        yamlConfiguration.set("Item.Material", "" + Config.LOOTBOX_MATERIAL.getValue());
        yamlConfiguration.set("Item.Glowing", true);
        yamlConfiguration.set("Misc.Reward.Amount", amountOfRewards);
        yamlConfiguration.set("Misc.Reward.Type", "LOOTBOX");
        yamlConfiguration.set("Misc.View.Rewards", true);
        yamlConfiguration.set("Misc.Broadcast.Rewards", false);
        try {
            yamlConfiguration.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createDefaultConfigFromItemStack(ItemStack itemStack, String name, int amountOfRewards) {
        File file = new File(this.plugin.getDataFolder(), "Lootboxes/" + name + ".yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.set("Item.Display.Name", itemMeta.getDisplayName());
        yamlConfiguration.set("Item.Display.Header", itemMeta.getLore());
        yamlConfiguration.set("Item.Display.Footer", new ArrayList<>());
        yamlConfiguration.set("Item.Reward.Title", "" + Config.LOOTBOX_REWARD_TITLE.getValue());
        yamlConfiguration.set("Item.Reward.Line", "" + Config.LOOTBOX_REWARD_LINE.getValue());
        yamlConfiguration.set("Item.Jackpot.Title", "" + Config.LOOTBOX_JACKPOT_TITLE.getValue());
        yamlConfiguration.set("Item.Jackpot.Line", "" + Config.LOOTBOX_JACKPOT_LINE.getValue());
        yamlConfiguration.set("Item.Material", "" + itemStack.getType().name());
        yamlConfiguration.set("Item.Glowing", itemMeta.hasEnchants());
        yamlConfiguration.set("Misc.Reward.Amount", amountOfRewards);
        yamlConfiguration.set("Misc.Reward.Type", "LOOTBOX");
        yamlConfiguration.set("Misc.View.Rewards", true);
        yamlConfiguration.set("Misc.Broadcast.Rewards", false);
        try {
            yamlConfiguration.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createLootbox(String lootbox, Integer amountOfRewards) {
        createDefaultConfig(lootbox, amountOfRewards);
        this.initialize(lootbox);
    }

    public void createLootboxFromItemStack(ItemStack itemStack, String lootbox, Integer amountOfRewards) {
        createDefaultConfigFromItemStack(itemStack, lootbox, amountOfRewards);
        this.initialize(lootbox);
    }



    public void deleteConfig(String name) {
        File file = new File(this.plugin.getDataFolder(), "Lootboxes/" + name + ".yml");
        if (file.exists())
            file.delete();
    }

    public void reloadLootbox(String lootbox) {
        if (this.plugin.getLootboxRegister().isLootbox(lootbox)) {
            this.plugin.getLootboxRegister().removeLootbox(lootbox);
            initialize(lootbox);
        } else {
            System.out.println("[-] Failure reloading lootbox, " + lootbox);
        }
    }

    public void initializeAll() {
        File dataFolder = new File(this.plugin.getDataFolder(), "Lootboxes");
        Arrays.stream(Objects.requireNonNull(dataFolder.listFiles()))
                .filter(file -> !file.isDirectory())
                .filter(file -> !file.getName().startsWith("-"))
                .forEach(file -> {
                    try {
                        initialize(file.getName().replace(".yml", ""));
                    } catch (NullPointerException exception) {
                        System.out.println("[CrankedLootboxes] Failed to register lootbox: " + file.getName().replace(".yml", ""));
                    }
                });
    }

    public void initialize(String fileName) {
        File file = new File(this.plugin.getDataFolder(), "Lootboxes/" + fileName + ".yml");
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        try {
            yamlConfiguration.load(file);
        } catch (IOException |org.bukkit.configuration.InvalidConfigurationException e) {
            e.printStackTrace();
        }
        String name = yamlConfiguration.getString("Item.Display.Name");
        List<String> header = yamlConfiguration.getStringList("Item.Display.Header");
        List<String> footer = yamlConfiguration.getStringList("Item.Display.Footer");
        String rewardTitle = yamlConfiguration.getString("Item.Reward.Title");
        String rewardLine = yamlConfiguration.getString("Item.Reward.Line");
        String jackpotTitle = yamlConfiguration.getString("Item.Jackpot.Title");
        String jackpotLine = yamlConfiguration.getString("Item.Jackpot.Line");
        String mater = yamlConfiguration.getString("Item.Material");
        Material material = mater.contains("SKULL") ? Material.SKULL_ITEM : Material.valueOf(mater.toUpperCase());
        String skullValue = mater.contains(":") ? mater.split(":")[1] : "???";
        boolean glowing = yamlConfiguration.getBoolean("Item.Glowing");
        int rewardAmount = yamlConfiguration.getInt("Misc.Reward.Amount");
        boolean viewRewards = yamlConfiguration.getBoolean("Misc.View.Rewards");
        boolean broadcastRewards = yamlConfiguration.contains("Misc.Broadcast.Rewards") && yamlConfiguration.getBoolean("Misc.Broadcast.Rewards");
        RewardType rewardType = RewardType.valueOf(yamlConfiguration.getString("Misc.Reward.Type").toUpperCase());
        List<Reward> rewards = getRewards(yamlConfiguration);
        if(rewardType == RewardType.BUNDLE) rewardAmount = rewards.size();
        if(rewardType == RewardType.LUCKY_BLOCK) rewardAmount = 1;
        Lootbox lootbox = new Lootbox(file.getName().replace(".yml", ""), name, header, footer, rewardTitle, rewardLine, jackpotTitle, jackpotLine, material, glowing, viewRewards, broadcastRewards, rewardAmount, rewardType, skullValue, rewards);
        this.plugin.getLootboxRegister().register(lootbox);
    }

    private List<Reward> getRewards(FileConfiguration fileConfiguration) {
        List<Reward> rewards = new ArrayList<>();
        if (fileConfiguration.getConfigurationSection("rewards") != null)
            fileConfiguration.getConfigurationSection("rewards").getKeys(false).forEach(key -> {
                ItemStack itemStack = null;
                try {
                    itemStack = ItemStackSerializer.deserialize(fileConfiguration.getConfigurationSection("rewards." + key).getString("item").replace("\r\n", ""));
                } catch (IOException|ClassNotFoundException e) {
                    e.printStackTrace();
                }
                Reward reward = new Reward(itemStack, fileConfiguration.getConfigurationSection("rewards." + key).getDouble("chance"), fileConfiguration.getConfigurationSection("rewards." + key).getBoolean("jackpot"), fileConfiguration.getConfigurationSection("rewards." + key).getString("special-name"));
                rewards.add(reward);
            });
        return rewards;
    }

    public void addItem(Player player, String lootbox, double chance, boolean jackpot) {
        try {
            File file = new File(this.plugin.getDataFolder() + "/Lootboxes/" + lootbox + ".yml");
            if(file.exists()) {
                YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
                String itemName = ChatColor.stripColor(player.getItemInHand().getItemMeta().getDisplayName());
                String toBase64 = ItemStackSerializer.serialize(player.getItemInHand());
                if(!yamlConfiguration.contains("rewards") || !yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + player.getItemInHand().getAmount())) {
                    String name = itemName + player.getItemInHand().getAmount();
                    yamlConfiguration.set("rewards." + name + ".item", toBase64);
                    yamlConfiguration.set("rewards." + name + ".chance", chance);
                    yamlConfiguration.set("rewards." + name + ".jackpot", jackpot);
                    yamlConfiguration.set("rewards." + name + ".special-name", "&f&l* " + player.getItemInHand().getAmount() + "x " + player.getItemInHand().getItemMeta().getDisplayName());
                    yamlConfiguration.save(file);
                    player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_ADDITEM.getMessage().replace("%lootbox%", lootbox).replace("%item%", player.getItemInHand().getItemMeta().getDisplayName()));
                    player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0F, 2.0F);
                    reloadLootbox(lootbox);
                } else {
                    player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_ITEM_ALREADY_IN.getMessage().replace("%lootbox%", lootbox));
                    player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void removeItemFromLootbox(Player player, ItemStack itemStack, String lootbox) {
        try {
            File file = new File(this.plugin.getDataFolder() + "/Lootboxes/" + lootbox + ".yml");
            if (file.exists()) {
                YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
                String itemName = ChatColor.stripColor(itemStack.getItemMeta().getDisplayName());
                if (!yamlConfiguration.contains("rewards")) {
                    player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_ITEM_NOT_FOUND.getMessage().replace("%lootbox%", lootbox));
                    player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                    return;
                }
                if (yamlConfiguration.getConfigurationSection("rewards").getKeys(true).contains(itemName + itemStack.getAmount())) {
                    yamlConfiguration.set("rewards." + itemName + itemStack.getAmount(), null);
                    yamlConfiguration.save(file);
                    player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_REMOVE_ITEM.getMessage().replace("%lootbox%", lootbox).replace("%item%", itemStack.getItemMeta().getDisplayName()));
                    player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
                    reloadLootbox(lootbox);
                } else {
                    player.sendMessage(Language.PREFIX.getMessage() + Language.LOOTBOX_ITEM_NOT_FOUND.getMessage().replace("%lootbox%", lootbox));
                    player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void giveLootbox(Player player, Lootbox lootbox, int amount) {
        InventoryUtils.giveItemToPlayer(player, lootbox.createLootbox(amount));
    }

    public void giveLootbox(Player player, Lootbox lootbox) {
        giveLootbox(player, lootbox, 1);
    }

    public ItemStack getLootbox(Lootbox lootbox) {
        return getLootbox(lootbox, 1);
    }

    public ItemStack getLootbox(Lootbox lootbox, int amount) {
        return lootbox.createLootbox(amount);
    }

}
