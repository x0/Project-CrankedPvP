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

import java.util.Objects;
import java.util.StringJoiner;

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
                    player.sendMessage(CC.translate("  &d➥ &fKey: " + key2 + "&8| " + getStringOfWhateverDataTypeTheNbtTagIs(nbtItem, key, key2)));
                    //nbtItem.getCompound(key).getString(key2)));
                }
            }
        }
        player.sendMessage(CC.translate(" &5* &fNo Compound Keys"));
        for(String key : nbtItem.getKeys()) {
            if(nbtItem.getCompound(key) != null) continue;
            player.sendMessage(CC.translate("  &d➥ &fKey: " + key + "&8| &f" + getStringOfWhateverDataTypeTheNbtTagIs(nbtItem, null, key)));
                    //nbtItem.getString(key)));
        }
    }

    private String getStringOfWhateverDataTypeTheNbtTagIs(NBTItem nbtItem, String compoundKey, String key) {
        if(compoundKey == null) {
            if(!nbtItem.hasKey(key)) return "";
            if(nbtItem.getString(key) != null && !Objects.equals(nbtItem.getString(key), "")) return "String: " + nbtItem.getString(key);
            if(nbtItem.getInteger(key) != null && !Objects.equals(String.valueOf(nbtItem.getInteger(key)), "")) return "Integer:" + nbtItem.getInteger(key);
            if(nbtItem.getBoolean(key) != null && !Objects.equals(String.valueOf(nbtItem.getBoolean(key)), "")) return "Boolean:" + nbtItem.getBoolean(key);
            if(nbtItem.getFloat(key) != null && !Objects.equals(String.valueOf(nbtItem.getFloat(key)), "")) return "Float:" + nbtItem.getFloat(key);
            if(nbtItem.getLong(key) != null && !Objects.equals(String.valueOf(nbtItem.getLong(key)), "")) return "Long:" + nbtItem.getLong(key);
            if(nbtItem.getStringList(key) != null) {
                StringJoiner stringJoiner = new StringJoiner(", ");
                for(String s : nbtItem.getStringList(key)) {
                    stringJoiner.add(s);
                }
                return "String List: " + stringJoiner;
            }
        } else {
            if(!nbtItem.getCompound(compoundKey).hasKey(key)) return "";
            if(nbtItem.getCompound(compoundKey).getString(key) != null && !Objects.equals(nbtItem.getString(key), "")) return "String:" + nbtItem.getCompound(compoundKey).getString(key);
            if(nbtItem.getCompound(compoundKey).getInteger(key) != null && !Objects.equals(String.valueOf(nbtItem.getInteger(key)), "")) return "Integer:" + nbtItem.getCompound(compoundKey).getInteger(key);
            if(nbtItem.getCompound(compoundKey).getBoolean(key) != null && !Objects.equals(String.valueOf(nbtItem.getBoolean(key)), "")) return "Boolean:" + nbtItem.getCompound(compoundKey).getBoolean(key);
            if(nbtItem.getCompound(compoundKey).getFloat(key) != null && !Objects.equals(String.valueOf(nbtItem.getFloat(key)), "")) return "Float:" + nbtItem.getCompound(compoundKey).getFloat(key);
            if(nbtItem.getCompound(compoundKey).getLong(key) != null && !Objects.equals(String.valueOf(nbtItem.getLong(key)), "")) return "Long:" + nbtItem.getCompound(compoundKey).getLong(key);
            if(nbtItem.getCompound(compoundKey).getStringList(key) != null) {
                StringJoiner stringJoiner = new StringJoiner(", ");
                for(String s : nbtItem.getCompound(compoundKey).getStringList(key)) {
                    stringJoiner.add(s);
                }
                return "String List: " + stringJoiner;
            }
        }
        return "";
    }
}
