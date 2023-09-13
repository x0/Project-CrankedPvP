package net.crankedpvp.underworld.eventmanager.item;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.items.CustomItem;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class PersonalBoosterBuilder extends CustomItem {

    public PersonalBoosterBuilder(Player player, EventType eventType, double multiplier, int durationInSeconds) {
        super("personal_underworld_booster");

        ItemStack itemStack = new ItemBuilder(Material.EMERALD)
                .setName("&c&lUnderworld " + eventType.getName() + " Booster")
                .setLore(
                        "&7&oUsed to help travelers conquer",
                        "&7&othe underworld as tougher mobs",
                        "&7&obegin to wander the bloody grounds",
                        "",
                        "&c&lInformation",
                        " &c• &fType: &cPersonal",
                        " &c• &fEvent: &c" + eventType.getName(),
                        " &c• &fMultiplier: &c" + multiplier + "x",
                        " &c• &fDuration: &c" + TimeUtils.formatSeconds(durationInSeconds),
                        " &c• &fOwner: &c" + player.getName(),
                        "",
                        "&c&lWARNING &fDo not use this item before",
                        "&fa reboot as it will not be refunded."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setString("event-type", eventType.name());
        nbtItem.setDouble("multiplier", multiplier);
        nbtItem.setLong("duration", TimeUnit.SECONDS.toMillis(durationInSeconds));
        super.nbtItem = nbtItem;
        super.applyID();
    }
}
