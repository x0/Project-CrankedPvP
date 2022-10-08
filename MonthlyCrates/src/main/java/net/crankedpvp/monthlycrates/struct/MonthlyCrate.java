package net.crankedpvp.monthlycrates.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.monthlycrates.utils.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter @AllArgsConstructor
public class MonthlyCrate {

    private final String id;
    private final String displayName;
    private final List<String> lore;
    private final Material material;
    private final boolean glowing;

    private final List<Reward> rewards;

    public List<String> getLore(String playerName) {
        List<String> newLore = new ArrayList<>();
        lore.forEach(line -> {
            if(line.contains("rewards%")) {
                String color = line.split("color-")[1].replace("%", "");
                LootType lootType = LootType.valueOf(line.split("-")[0].toUpperCase().replace("%", ""));
                newLore.addAll(getRewards().stream()
                        .filter(reward -> reward.getLootType() == lootType)
                        .map(Reward::getItemStack)
                        .filter(itemStack -> (itemStack.hasItemMeta() && itemStack.getItemMeta().hasDisplayName()))
                        .map(itemStack -> color + " * " + getStringLineByAmount(itemStack) + itemStack.getItemMeta().getDisplayName()).collect(Collectors.toList()));
            } else {
                newLore.add(line.replace("%player%", playerName));
            }
        });

        return newLore;
    }

    private String getStringLineByAmount(ItemStack itemStack) {
        return itemStack.getAmount() == 1 ? "" : itemStack.getAmount() + "x ";
    }

    public ItemStack createMonthlyCrate(int amount, Player player) {
        String playerName = (player == null) ? "Console" : player.getName();
        ItemBuilder itemBuilder = new ItemBuilder(material, amount, (short)0, displayName).setLore(getLore(playerName));
        if(glowing) itemBuilder.setGlowing();
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "monthlyCrate");
        nbtItem.setString("monthlyCrateType", getId());
        return nbtItem.getItem();
    }

    public ItemStack createMonthlyCrate(int amount) {
        return createMonthlyCrate(amount, null);
    }

    public ItemStack createMonthlyCrate() {
        return createMonthlyCrate(1);
    }

    public ItemStack getRandomItemWithBlacklist(List<LootType> blacklistedLootTypes) {
        Map<ItemStack, Double> rewards = new HashMap<>();
        this.rewards.stream()
                .filter(reward -> !blacklistedLootTypes.contains(reward.getLootType()))
                .forEach(reward -> rewards.put(reward.getItemStack(), reward.getChance()));
        return RandomUtils.getRandomItem(rewards);
    }

    public ItemStack getRandomItemWithWhitelist(List<LootType> whitelistedLootTypes) {
        Map<ItemStack, Double> rewards = new HashMap<>();
        this.rewards.stream()
                .filter(reward -> whitelistedLootTypes.contains(reward.getLootType()))
                .forEach(reward -> rewards.put(reward.getItemStack(), reward.getChance()));
        return RandomUtils.getRandomItem(rewards);

    }
}
