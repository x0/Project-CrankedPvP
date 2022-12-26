package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Command("debugplayer")
public class DebugPlayerCommand extends CommandBase {

    @Default()
    @Permission("cranked.admin")
    public void defaultCommand(Player sender, @Optional @Completion("#players") Player player) {
        if (player == null) {
            checkPlayer(sender, sender);
        } else {
            checkPlayer(player, sender);
        }
    }

    public void checkPlayer(Player toCheck, Player sender) {
        CachedPlayer armorSetPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(toCheck);
        ArmorSetCache cache = (ArmorSetCache) (armorSetPlayer.hasCache("armor_set") ? armorSetPlayer.getCache("armor_set") : armorSetPlayer.registerCache(new ArmorSetCache(toCheck)));
        sender.sendMessage(CC.translate("&8----------------------------"));
        String set = cache.getCurrentArmorSet().getName() != null ? cache.getCurrentArmorSet().getName() : "none";
        sender.sendMessage(CC.translate("&dSet Information: &f" + set));
        for (Map.Entry<ArmorSet, Integer> entry : cache.getArmorSets().entrySet()) {
            sender.sendMessage(CC.translate("&d * &f" + entry.getKey().getName() + " &8: &7" + entry.getValue()));
        }

        if(StarItemsAPI.playerHasStarItemInCache(toCheck)) {
            sender.sendMessage(CC.translate("&cStar Items"));
            for(StarItem starItem : StarItemsAPI.getStarItemFromCache(toCheck)) {
                sender.sendMessage(CC.translate(" &c* &f" + starItem.getName()));
            }
        }

        ItemStack helmet = toCheck.getInventory().getHelmet();
        if(helmet != null && helmet.getType() != Material.AIR) {
            if(CrankedMasksAPI.itemHasMaskEquipped(helmet)) {
                sender.sendMessage(CC.translate("&bMask: &f" + Objects.requireNonNull(CrankedMasksAPI.getMasksOnItem(helmet)).stream().map(Mask::getName).collect(Collectors.joining(", "))));
            }
        }


        sender.sendMessage(CC.translate("&8----------------------------"));

    }
}