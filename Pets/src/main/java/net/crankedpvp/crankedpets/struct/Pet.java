package net.crankedpvp.crankedpets.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class Pet implements Listener {

    public abstract String getName();

    public abstract String getDisplayName();

    public abstract String getTexture();

    public abstract List<String> getPerks();

    public abstract List<String> getLore();

    public abstract int getCooldownInSeconds();

    public abstract void procAbility(Player player);

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }

    public ItemStack getItem() {
        ItemStack skull = SkullUtils.getSkull(this.getTexture());
        skull = new ItemBuilder(skull).setName(this.getDisplayName())
                .addLore(this.getLore())
                .addLore("")
                .addLore("&f&lAbility:")
                .addLore(this.getPerks())
                .addLore("")
                .addLore("&f&lCooldown:")
                .addLore("&7" + TimeUtils.formatSeconds(this.getCooldownInSeconds()))
                .colorize()
                .build();
        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "pet");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("petType", this.getID());
        return wrapper.getItem();
    }
}
