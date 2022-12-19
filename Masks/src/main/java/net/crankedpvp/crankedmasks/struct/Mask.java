package net.crankedpvp.crankedmasks.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public abstract class Mask implements Listener {

    @Getter
    private final DamageHandler damageHandler;
    @Getter
    private final CrankedMasks crankedMasks;

    public Mask() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
        this.crankedMasks = CrankedMasks.getInstance();
    }

    public abstract String getName();

    public abstract String getDisplayName();

    public abstract String getTexture();


    public abstract List<String> getPerks();

    public abstract List<String> getLore();

    public void onAttack(Player attacker, Entity victim, EntityDamageByEntityEvent event)  {}

    public void onAttacked(Player victim, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public ItemStack apply(ItemStack item) {
        short durability = item.getDurability();
        short maxDurability = item.getType().getMaxDurability();
        item = new ItemBuilder(item).addLore("&7&lATTACHED: " + this.getDisplayName()).colorize().build();

        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("maskType", this.getID());
        return wrapper.getItem();
    }

    public ItemStack applyMulti(ItemStack item, List<Mask> masks) {
        short durability = item.getDurability();
        short maxDurability = item.getType().getMaxDurability();
        String multiMaskNames = masks.stream().map(Mask::getDisplayName).collect(Collectors.joining("&f&l, "));
        item = new ItemBuilder(item).addLore("&7&lATTACHED: " + multiMaskNames).colorize().build();

        NBTItem wrapper = new NBTItem(item);
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        String maskIds = masks.stream().map(Mask::getID).collect(Collectors.joining(","));
        cosmicData.setString("maskType", maskIds);
        return wrapper.getItem();
    }

    public ItemStack getItem() {
        ItemStack skull = SkullUtils.getSkull(this.getTexture());
        skull = new ItemBuilder(skull).setName(this.getDisplayName())
                .addLore(this.getLore())
                .addLore("")
                .addLore(this.getPerks())
                .addLore("")
                .addLore("&7&oAttach this mask to any helmet")
                .addLore("&7&oto give it a visual override!")
                .addLore("")
                .addLore("&7To attach, place this mask on a helmet.")
                .addLore("&7To unattach, right-click helmet while attached.")
                .colorize()
                .build();
        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "mask");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("maskType", this.getID());
        return wrapper.getItem();
    }

    public ItemStack buildMultiMask(List<Mask> masks) {
        ItemStack skull = SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjM4YzUzZTY2ZjI4Y2YyYzdmYjE1MjNjOWU1ZGUxYWUwY2Y0ZDdhMWZhZjU1M2U3NTI0OTRhOGQ2ZDJlMzIifX19");
        String multiMaskNames = masks.stream().map(Mask::getDisplayName).collect(Collectors.joining("&f&l, "));
        ItemBuilder itemBuilder = new ItemBuilder(skull).setName("&f&lMulti-Mask (" + multiMaskNames + "&f&l)").setLore("");

        masks.forEach(mask -> {
            itemBuilder.addLoreLine(mask.getDisplayName());
            mask.getPerks().forEach(itemBuilder::addLoreLine);
            itemBuilder.addLore("");
        });


        itemBuilder
            .addLore("&7&oAttach this mask to any helmet")
            .addLore("&7&oto give it a visual override!")
            .addLore("")
            .addLore("&7To attach, place this mask on a helmet.")
            .addLore("&7To unattach, right-click helmet while attached.");

        List<String> lore = itemBuilder.getLore();
        lore.removeIf(line -> line.contains(ChatColor.stripColor("Abilities:")));
        itemBuilder.setLore(lore);
        itemBuilder.colorize().build();

        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "mask");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        String maskIds = masks.stream().map(Mask::getID).collect(Collectors.joining(","));
        cosmicData.setString("maskType", maskIds);
        return wrapper.getItem();
    }
}
