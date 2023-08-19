package net.crankedpvp.monthlycrates.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.monthlycrates.utils.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Getter
public class MonthlyCrate {

    private final String id;
    private final String displayName;
    private final List<String> lore;
    private final Material material;
    private final boolean glowing;

    private final int amountOfRewards;

    private final List<Reward> rewards;

    public MonthlyCrate(String id, String displayName, List<String> lore, Material material, boolean glowing, int amountOfRewards, List<Reward> rewards) {
        this.id = id;
        this.displayName = displayName;
        this.lore = lore;
        this.material = material;
        this.glowing = glowing;
        this.amountOfRewards = amountOfRewards;
        this.rewards = rewards;
    }

    public MonthlyCrate(String id, String displayName, List<String> lore, Material material, boolean glowing, List<Reward> rewards) {
        this.id = id;
        this.displayName = displayName;
        this.lore = lore;
        this.material = material;
        this.glowing = glowing;
        this.amountOfRewards = 9;
        this.rewards = rewards;
    }


    public List<String> getLore(String playerName) {
        List<String> newLore = new ArrayList<>();
        for(String line : lore) {
            if(line.contains("rewards%")) {
                LootType lootType = LootType.valueOf(line.split("-")[0].toUpperCase().replace("%", ""));
                Stream<Reward> rewardStream = this.rewards.stream().filter(reward -> reward.getLootType() == lootType);
                rewardStream.forEach(reward -> {
                    ItemStack itemStack = reward.getItemStack();
                    //String amount = itemStack.getAmount() <= 1 ? "&f&l* " : "&f&l* " + itemStack.getAmount() + "x &r";
                    String amount = "&f&l* " + itemStack.getAmount() + "x &r";
                    amount = CC.translate(amount);
                    if(reward.getGetSpecialName() == null || reward.getGetSpecialName().equals("null")) {
                        newLore.add(amount + reward.getItemStack().getItemMeta().getDisplayName());
                    } else {
                        newLore.add(amount + reward.getGetSpecialName());
                    }
                });
            } else {
                newLore.add(line.replace("%player%", playerName).replace("%amount%", String.valueOf(this.amountOfRewards)));
            }
        }
        return newLore;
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
