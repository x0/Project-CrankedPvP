package net.crankedpvp.crankedcore.commands;

import de.tr7zw.nbtapi.NBTItem;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Command("checknbt")
@Alias({"nbtcheck", "printnbt"})
public class CheckNBTCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final Player player) {
        ItemStack itemStack = player.getItemInHand();
        if(ItemUtils.isAirOrNull(itemStack)) return;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return;
        player.sendMessage(CC.translate("&dNBT Tag Checker"));
        for(String key : nbtItem.getKeys()) {
            if(nbtItem.getCompound(key) != null) {
                player.sendMessage(CC.translate(" &5* &fCompound: " + key));
                for(String key2 : nbtItem.getCompound(key).getKeys()) {
                    player.sendMessage(CC.translate("  &➥* &fKey: " + key2 + "&8| &fString: " + nbtItem.getCompound(key).getString(key2)));
                }
            }
        }
        player.sendMessage(CC.translate(" &5* &fNo Compound Keys"));
        for(String key : nbtItem.getKeys()) {
            if(nbtItem.getCompound(key) != null) continue;
            player.sendMessage(CC.translate("  &d➥ &fKey: " + key + "&8| &fString: " + nbtItem.getString(key)));
        }
    }
}
