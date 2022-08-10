package net.crankedpvp.revive.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.managers.ReviveManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Getter
public class ReviveLog implements Serializable {
    private final UUID uuid;
    private final long time;
    private final List<ItemStack> items;
    private final String killerName;
    private final double lastDamage;
    private final Location location;

    public ReviveLog(UUID uuid, long time, List<ItemStack> items, String killerName, double lastDamage, Location location) {
        this.uuid = uuid;
        this.time = time;
        this.items = items;
        this.killerName = killerName;
        this.lastDamage = lastDamage;
        this.location = location;
    }

    public ReviveLog(UUID uuid, long time, List<ItemStack> items , double lastDamage, Location location) {
        this.uuid = uuid;
        this.time = time;
        this.items = items;
        this.killerName = "none";
        this.lastDamage = lastDamage;
        this.location = location;
    }

    public void revivePlayer(Player whoRevived) {
        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of("America/New_York"));
        DateTimeFormatter DATE_FORMATED = DateTimeFormatter.ofPattern("EEE, MMM dd | HH:mm");
        String date = localDateTime.format(DATE_FORMATED);
        if (CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer() != null) {
            CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer().sendMessage(CC.translate("&a&l(!)&a A revive inventory has been added to your /collect"));
            whoRevived.sendMessage(CC.translate("&a&l(!)&a Successfully revived " + CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer().getName()));
        } else {
            whoRevived.sendMessage(CC.translate("&a&l(!)&a Successfully revived " + CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getUuid()));
        }
        CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getReviveLogs().remove(this);
        CollectPlugin.getInstance().getCollectManager().getOrCreate(uuid.toString()).add(new CollectCategory(CollectType.REVIVE, items.toArray(new ItemStack[items.size() - 1]), "&c&lRevive Inventory &c&l(&7" + date + " EST&c&l)", System.currentTimeMillis()));
    }


}
