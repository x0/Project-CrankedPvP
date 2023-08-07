package net.crankedpvp.grindingsword.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.grindingsword.GrindingSwordAPI;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.UUID;

@Getter @Setter
public class GrindingSword {

    private final UUID swordUUID;
    private final Map<Enchant, Integer> enchantLevelsMap;

    private final ItemStack itemStack;

    public GrindingSword(ItemStack itemStack) {
        this.itemStack = itemStack;
        this.swordUUID = GrindingSwordAPI.getGrindingSwordUUID(itemStack);
        this.enchantLevelsMap = GrindingSwordAPI.getEnchantsOnGrindingSword(itemStack);
    }

    public int getEnchantLevel(Enchant enchant) {
        if(!hasEnchant(enchant)) return 0;
        return enchantLevelsMap.get(enchant);
    }

    public boolean hasEnchant(Enchant enchant) {
        return enchantLevelsMap.containsKey(enchant);
    }

    public void upgradeEnchant(Enchant enchant) {
        if(!hasEnchant(enchant)) {
            enchantLevelsMap.put(enchant, 1);
            return;
        }
        int level = enchantLevelsMap.get(enchant);
        enchantLevelsMap.put(enchant, level+1);
    }

    public ItemStack buildNewSword() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_SWORD, "&4&lGrinding&8 &8➥ &f&lSword",
                "", "&7&oAn upgradeable sword used to",
                "&7&omake the most out of grinding...",
                "",
                "&4Enchantments:");
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.setUnbreakable(true);

        this.enchantLevelsMap.forEach((enchant, level) -> itemBuilder.addLoreLine(" &f• &c" + StringUtils.fixName(enchant.getId()) + " " + RomanNumeral.convertToRoman(level)));
        itemBuilder.addLoreLine("");
        itemBuilder.addLoreLine("&7&nShift Right-Click&r &7to &fupgrade &7this weapon");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "grindingSword");
        nbtItem.setString("grindingSwordUUID", UUID.randomUUID().toString());
        nbtItem.addCompound("grindingSwordEnchants");
        this.enchantLevelsMap.forEach((enchant, level) -> nbtItem.getCompound("grindingSwordEnchants").setInteger(enchant.getId(), level));

        return nbtItem.getItem();
    }
}
