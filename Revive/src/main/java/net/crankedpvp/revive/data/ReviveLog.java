package net.crankedpvp.revive.data;

import lombok.Getter;
import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.CollectType;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.revive.CrankedRevivePlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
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
    private String killerName;
    private final double lastDamage;
    private final Location location;
    private final LocalDateTime localDateTime;
    private final SetData setData;

    public ReviveLog(UUID uuid, long time, List<ItemStack> items, double lastDamage, Location location, SetData setData) {
        this.uuid = uuid;
        this.time = time;
        this.items = items;
        this.lastDamage = lastDamage;
        this.location = location;
        this.localDateTime = LocalDateTime.now(ZoneId.of("America/New_York"));
        this.setData = setData;
    }

    public void setKiller(String killerName) {
        this.killerName = killerName;
    }

    public void revivePlayer(Player whoRevived) {
        DateTimeFormatter formattedDate = DateTimeFormatter.ofPattern("EEE, MMM dd | HH:mm");
        String date = localDateTime.format(formattedDate);
        if(CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer() != null) {
            CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer().sendMessage(CC.translate("&a&l(!)&a A revive inventory has been added to your /collect"));
            whoRevived.sendMessage(CC.translate("&a&l(!)&a Successfully revived " + CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getPlayer().getName()));
        } else {
            whoRevived.sendMessage(CC.translate("&a&l(!)&a Successfully revived " + CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getUuid()));
        }
        CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(uuid).getReviveLogs().remove(this);
        CollectPlugin.getInstance().getCollectManager().getOrCreate(uuid.toString()).add(new CollectCategory(CollectType.REVIVE, items.toArray(new ItemStack[items.size() - 1]), "&c&lRevive Inventory &c&l(&7" + date + " EST&c&l)", System.currentTimeMillis()));
        CrankedRevivePlugin.getInstance().getAdminLogManager().addLog("&fRevived: &c" + Bukkit.getOfflinePlayer(this.uuid).getName() + "&7, " + "&fBy: &a" + whoRevived.getName() + "&7, " + "&fAt: &7" + this.localDateTime.format(DateTimeFormatter.RFC_1123_DATE_TIME));
    }


}
