package net.crankedpvp.crankedcore.struct.kits;

import lombok.AllArgsConstructor;
import lombok.Getter;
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
        player.getInventory().addItem(this.lootList);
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
