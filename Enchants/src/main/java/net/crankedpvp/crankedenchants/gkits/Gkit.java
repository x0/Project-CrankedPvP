package net.crankedpvp.crankedenchants.gkits;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.Pair;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;


@RequiredArgsConstructor
public class Gkit {

    @Getter
    private final String name;
    @Getter
    private final long cooldown;
    @Getter
    private final Map<Pair<ItemStack, Double>, ConfigEnchants> lootList;
    @Getter
    private final List<Pair<String, Double>> commandsList;
    private final ItemStack guiItem;
    @Getter
    private final boolean showInUI;

    public String getID() {
        return this.getName().replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public String getPermission() {
        return "gkit." + this.getID();
    }

    public ItemStack getGkitGem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND, "&f&lHeroic Kit: &c\"&l" + this.name + "&c\"");
        itemBuilder.setLore(
                "&7Right-Click this gem to unlock the",
                "&7heroic " + this.name + " /gkit kit."
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().setGlowing().build());
        NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
        cosmicData.setString("gkitType", this.getID());
        return nbtItem.getItem();
    }

    public void supplyKit(Player player) {
        List<ItemStack> items = new ArrayList<>();

        this.lootList.forEach((itemStackChancePair, configEnchants) -> {
            if (Math.random() < itemStackChancePair.getRight()) {
                if (configEnchants == null) {
                    items.add(itemStackChancePair.getLeft());
                    return;
                }

                EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStackChancePair.getLeft());

                configEnchants.getEnchants().forEach((enchantment, minMaxValue) -> enchantedItemBuilder.addEnchantment(enchantment, minMaxValue.getRandomLevel()));

                items.add(enchantedItemBuilder.build());
            }
        });

        for (Pair<String, Double> command : this.commandsList) {
            if (Math.random() < command.getRight())
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.getLeft().replace("{player}", player.getName()));
        }


        InventoryUtils.giveItemToPlayer(player, items);
    }

    public List<ItemStack> getItems() {
        List<ItemStack> items = new ArrayList<>();

        this.lootList.forEach((itemStackChancePair, configEnchants) -> {
            if (configEnchants == null) {
                items.add(itemStackChancePair.getLeft());
                return;
            }

            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStackChancePair.getLeft());

            configEnchants.getEnchants().forEach((enchantment, minMaxValue) -> enchantedItemBuilder.addEnchantment(enchantment, enchantment.getMax()));

            items.add(enchantedItemBuilder.build());

        });
        return items;
    }

    public ItemStack getGuiItem(Player player) {
        User user = CrankedEnchants.getInstance().getUserManager().getUserOrCreate(player.getUniqueId());
        List<String> newLore = new ArrayList<>();
        for (String lore : this.guiItem.getItemMeta().getLore()) {
            lore = lore.replace("{unlocked}", player.hasPermission(getPermission()) ? "&a&lUNLOCKED": "&c&lLOCKED");
            lore = lore.replace("{time}", TimeUtils.formatSeconds(user.getSecondsTillKitAvailable(this)));
            newLore.add(lore);
        }
        return new ItemBuilder(guiItem.clone()).setLore(newLore).colorize().build();
    }

}
