package net.crankedpvp.crankedpets.struct;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public abstract class Pet implements Listener {

    @Getter
    private final DamageHandler damageHandler;

    public Pet() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
    }

    public abstract String getName();

    public abstract String getDisplayName();

    public abstract String getTexture();

    public abstract List<String> getPerks();

    public List<String> getLore() {
        return null;
    }
    //make abstract if want to use ^

    public abstract PetType getPetType();

    public abstract int getCooldownInSeconds();

    public abstract void procAbility(Player player);

    public String getID() {
        return this.getName().toLowerCase(Locale.ROOT).replace(" ", "");
    }


    public ItemStack getItem() {
        if (!(this instanceof PassivePet)) {
            ItemStack skull = SkullUtils.getSkull(this.getTexture());
            skull = new ItemBuilder(skull).setName(this.getDisplayName() + " &7[Level 100]")
                    //.addLore(this.getLore())
                    .addLoreLine(this.getPetType().getName() + " Pet")
                    .addLore("")
                    .addLore("&f&lAbility:")
                    .addLore(this.getPerks())
                    .addLore("")
                    .addLore("&f&lCooldown:")
                    .addLore("&7" + TimeUtils.formatSeconds(this.getCooldownInSeconds()))
                    .addLore("")
                    .addLore("&a&lACTIVE")
                    .colorize()
                    .build();
            NBTItem wrapper = new NBTItem(skull);
            wrapper.setString("cosmicType", "pet");
            NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
            cosmicData.setString("petType", this.getID());
            //cosmicData.setLong("lastUsed", -1L);

            return wrapper.getItem();
        }
        ItemStack skull = SkullUtils.getSkull(this.getTexture());
        skull = new ItemBuilder(skull).setName(this.getDisplayName() + " &7[Level 100]")
                .addLore(this.getPetType().getName() + " Pet")
                .addLore("")
                .addLore("&f&lAbility:")
                .addLore(this.getPerks())
                .addLore("")
                .addLore("&e&lPASSIVE")
                .colorize()
                .build();
        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "pet");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("petType", this.getID());
        //cosmicData.setLong("lastUsed", -1L);
        return wrapper.getItem();
    }
}
