package net.crankedpvp.crankedarmor.struct.cache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;

@Getter
@Setter
public class ArmorSetCache extends Cache {

    private final HashMap<ArmorSet, Integer> armorSets;
    private ArmorSet currentArmorSet;
    private final UUID uuid;

    public ArmorSetCache(Player player) {
        super("armor_set");
        this.uuid = player.getUniqueId();
        this.armorSets = new HashMap<>();
        this.currentArmorSet = null;
    }

    public void refresh() {
        Player player = Bukkit.getPlayer(uuid);
        if(player == null) return;

        this.clear();
        if(hasFullSetEquipped(player)) {
            for (ItemStack armorContent : player.getInventory().getArmorContents()) {
                if (CrankedArmorAPI.hasSetTypeOnItem(armorContent)) {
                    this.addArmorSet(CrankedArmorAPI.getSetTypeOnItem(armorContent));
                }
            }
        }
    }

    private boolean hasFullSetEquipped(Player player) {
        return Arrays.stream(player.getInventory().getArmorContents()).filter(itemStack -> !ItemUtils.isAirOrNull(itemStack)).count() == 4;
    }

    public void addArmorSet(ArmorSet type) {
        Player player = Bukkit.getPlayer(uuid);
        if (!this.armorSets.containsKey(type)) {
            this.armorSets.put(type, 1);

            if (this.armorSets.get(type) == 4) {
                this.currentArmorSet = type;
                for (String s : type.getEquipMessage()) {
                    player.sendMessage(s);
                }
                type.onEquip(player);
            }
        } else {
            this.armorSets.put(type, this.armorSets.get(type) + 1);
            if (this.armorSets.containsKey(type) && this.armorSets.get(type) == 4 || (this.armorSets.containsKey(type) && this.armorSets.get(type) == 4)) {
                this.currentArmorSet = type;

                for (String s : type.getEquipMessage()) {
                    player.sendMessage(s);
                }
                type.onEquip(player);
            }
        }

    }

    public void removeArmorSet(ArmorSet type) {
        if (this.armorSets.containsKey(type)) {
            Player player = Bukkit.getPlayer(uuid);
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