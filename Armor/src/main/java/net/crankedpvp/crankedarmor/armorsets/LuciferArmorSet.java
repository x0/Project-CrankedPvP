package net.crankedpvp.crankedarmor.armorsets;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class LuciferArmorSet extends ArmorSet implements Weapon {

    private final double damagePercentIncreaseToPlayers = 25;
    private final double damagePercentDecreaseFromPlayers = 15;

    @Override
    public String getName() {
        return "LUCIFER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &5&lLucifer Horns &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &5&lLucifer's Wings &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &5&lLucifer Chaps &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &5&lLucifer Treads &8✧"))
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    //TODO effect

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&5&lLUCIFER SET BONUS"));
        message.add(CC.translate("&8 ● &5+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        message.add(CC.translate("&8 ● &5-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        message.add(CC.translate("&8 ● &5Immune to natures wrath"));
        message.add(CC.translate("&8 ● &5Immune to headless ability"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oCareful. Too much tequila can bring the"));
        lore.add(CC.translate("&7&odevil out of anyone. But, I will make"));
        lore.add(CC.translate("&7&oyou a believer, of course.."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lLUCIFER SET BONUS"));
        lore.add(CC.translate("&8 ● &5+" + (int) this.damagePercentIncreaseToPlayers + "% Outgoing Damage."));
        lore.add(CC.translate("&8 ● &5-" + (int) this.damagePercentDecreaseFromPlayers + "% Incoming Damage."));
        lore.add(CC.translate("&8 ● &5Immune to natures wrath"));
        lore.add(CC.translate("&8 ● &5Immune to headless ability"));
        return lore;
    }



    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, "LuciferSet");
        }
    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        if (attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "LuciferSet");
        }
    }

    @Override
    public Material getDisplayMaterial() {
        return Material.REDSTONE;
    }

    @Override
    public String getDisplayName() {
        return "&5&lLucifer";
    }


    @Override
    public String getWeaponName() {
        return "&5&lLucifer Scythe";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oMost of the time, you have to make"));
        lore.add(CC.translate("&7&oa choice. At a certain point of the man"));
        lore.add(CC.translate("&7&oyou want to be and that's so hard."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lLUCIFER WEAPON BONUS"));
        lore.add(CC.translate("&8 ● &5+15% Outgoing Damage"));
        lore.add(CC.translate("&7(&oRequires all 4 lucifer set items.&7)"));
        return lore;
    }

    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_SWORD };
    }

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(15, event, "DracoWeapon");
        }

    }
}
