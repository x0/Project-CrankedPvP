package net.crankedpvp.crankedarmor.struct;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public abstract class ArmorSet implements Listener {

    @Getter
    private final DamageHandler damageHandler;

    public ArmorSet() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
    }

    public abstract String getName();

    protected abstract ItemStack getHelmet();

    protected abstract ItemStack getChestplate();

    protected abstract ItemStack getLeggings();

    protected abstract ItemStack getBoots();

    public abstract List<String> getEquipMessage();

    public abstract List<String> getArmorLore();

    public abstract void givePlayerArmorSetLootbox(Player player);

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {}

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {}

    public void onEquip(Player player) {}

    public void onUnequip(Player player) {}

    public List<ItemStack> getArmorSet() {
        return Arrays.asList(this.getHelmet(), this.getChestplate(), this.getLeggings(), this.getBoots());
    }

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public void givePlayerArmorSet(Player player) {
        getSetItemsWithData().forEach(itemStack -> player.getInventory().addItem(itemStack));
    }

    public List<ItemStack> getSetItemsWithData() {
        return this.getArmorSet().stream().map(this::applyData).collect(Collectors.toList());
    }

    public ItemStack applyData(ItemStack itemStack) {
        ItemBuilder itemBuilder = new ItemBuilder(itemStack).addLore(this.getArmorLore());
        NBTItem wrapper = new NBTItem(itemBuilder.build());
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("armorSetType", this.getName());
        return wrapper.getItem();
    }
}
