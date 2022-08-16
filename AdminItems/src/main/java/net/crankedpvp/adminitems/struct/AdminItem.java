package net.crankedpvp.adminitems.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class AdminItem implements Listener {

    public abstract String getName();

    public abstract String getDisplayName();

    public abstract List<String> getPerks();

    public abstract List<String> getLore();

    public abstract int getUses();

    public abstract ChatColor getColor();

    public abstract Material getMaterial();

    public abstract String getCooldownID();


    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public ItemStack getItem() {
        ItemStack item  = new ItemBuilder(getMaterial()).setName(this.getDisplayName())
                .addLore(this.getLore())
                .addLore("")
                .addLore(this.getColor() + "&l" + "Ability")
                .addLore(this.getPerks())
                .addLore("")
                .addLore(this.getColor() + "&l" + "Uses")
                .addLore("&f" +(this.getUses() == -1? "Unlimited": Integer.toString(this.getUses())))
                .colorize()
                .setGlowing()
                .build();
        NBTItem wrapper = new NBTItem(item);
        wrapper.setString("cosmicType", "adminItem");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("adminItemType", this.getID());
        cosmicData.setInteger("adminItemUses", this.getUses());
        return wrapper.getItem();
    }
}
