package net.crankedpvp.crankedcore.struct.kits;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Getter
@AllArgsConstructor
public class Kit implements NewKeyToSave<String>, Cloneable {

    private final ItemStack[] lootList;
    private final long cooldown;

    private String key;

    @Override
    public String getKey() {
        return this.key;
    }

    @Override
    public void setKey(String s) {
        this.key = s;
    }

    public void supplyKit(Player player) {
        for(ItemStack itemStack : lootList) {
            PlayerUtils.giveOrDropProtectedItem(player, itemStack, 5);
        }
        //player.getInventory().addItem(this.lootList);
    }

    public String getPermission() {
        return "cranked.kit." + key;
    }

    public String getDisplayName() {
        return StringUtils.toNiceString(getKey());
    }

    public boolean hasAccess(Player player) {
        return player.hasPermission(getPermission());
    }

    @Override
    public Kit clone() {
        try {
            return (Kit) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
