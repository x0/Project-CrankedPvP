package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Command("fix")
@Alias("repair")
public class FixCommand extends CommandBase {

    private final CrankedCore plugin;
    public FixCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        runFixCode(player);
    }

    @SubCommand("hand")
    public void handCommand(final Player player) {
        runFixCode(player);
    }

    @SubCommand("all")
    @Permission("cranked.fix.all")
    public void allCommand(final Player player) {
        if(player == null) return;

        List<ItemStack> items = new ArrayList<>();
        items.addAll(Arrays.asList(player.getInventory().getContents()));
        items.addAll(Arrays.asList(player.getInventory().getArmorContents()));

        for(ItemStack item : items) {
            if(ItemUtils.isAirOrNull(item)) continue;
            if(!isDamageable(item.getType())) continue;
            item.setDurability((short) 0);
        }

        player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0f, 1.0f);
        player.sendMessage(CC.translate("&c&lFix &8" + Arrow.arrow() + " &7All items in your inventory have been repaired"));
    }

    private void runFixCode(Player player) {
        if(player == null) return;

        ItemStack itemStack = player.getItemInHand();
        if(ItemUtils.isAirOrNull(itemStack)) {
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 1.0f);
            player.sendMessage(CC.translate("&c&lFix &8" + Arrow.arrow() + " &7You must be holding an item to fix"));
            return;
        }

        if(!isDamageable(itemStack.getType())) {
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 1.0f);
            player.sendMessage(CC.translate("&c&lFix &8" + Arrow.arrow() + " &7You cannot fix an item that cannot take damage"));
            return;
        }

        if(StarItemsAPI.isGoldenKnife(itemStack)) {
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 1.0f);
            player.sendMessage(CC.translate("&c&lFix &8" + Arrow.arrow() + " &7You cannot repair the &6&lGolden Knife"));
            return;
        }

        itemStack.setDurability((short) 0);
        player.playSound(player.getLocation(), Sound.LEVEL_UP, 2.0f, 1.0f);
        player.sendMessage(CC.translate("&c&lFix &8" + Arrow.arrow() + " &7Your item has been successfully repaired"));
    }

    private boolean isDamageable(Material material) {
        return material.getMaxDurability() > 0;
    }
}
