package net.crankedpvp.crankedarmor.struct.cache;

import lombok.Setter;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.HashMap;

@Getter
@Setter
public class ArmorSetCache extends Cache {

    private final HashMap<ArmorSet, Integer> armorSets;
    private ArmorSet currentArmorSet;
    private final Player player;

    public ArmorSetCache(Player player) {
        super("armor_set");
        this.player = player;
        this.armorSets = new HashMap<>();
        this.currentArmorSet = null;
    }

    public void addArmorSet(ArmorSet type) {
        if (!this.armorSets.containsKey(type)) {
            this.armorSets.put(type, 1);

            if (this.armorSets.get(type) == 4) {
                this.currentArmorSet = type;
                for (String s : type.getEquipMessage()) {
                    this.player.sendMessage(s);
                    type.onEquip(player);
                }
            }
        } else {
            this.armorSets.put(type, this.armorSets.get(type) + 1);
            if (this.armorSets.containsKey(type) && this.armorSets.get(type) == 4 || (this.armorSets.containsKey(type) && this.armorSets.get(type) == 4)) {
                this.currentArmorSet = type;

                for (String s : type.getEquipMessage()) {
                    this.player.sendMessage(s);
                    type.onEquip(player);
                }
            }
        }

    }

    public void removeArmorSet(ArmorSet type) {
        if (this.armorSets.containsKey(type)) {
            int amount = this.armorSets.get(type);
            if (amount - 1 == 0) {
                this.armorSets.remove(type);
            } else {
                this.armorSets.put(type, this.armorSets.get(type) - 1);
            }

            if (this.currentArmorSet != null) {
                this.currentArmorSet.onUnequip(player);
            }

            if (this.armorSets.containsKey(type) && this.armorSets.get(type) != 4) {
                this.currentArmorSet = null;

            }

        }

    }

    public void clear() {
        this.currentArmorSet = null;
        this.armorSets.clear();
    }

    public boolean hasFullArmorSet() {
        return this.currentArmorSet != null;
    }
}