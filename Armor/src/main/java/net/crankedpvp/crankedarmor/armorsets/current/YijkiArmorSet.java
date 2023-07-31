package net.crankedpvp.crankedarmor.armorsets.current;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class YijkiArmorSet extends ArmorSet implements Weapon, Sword, Listener, Heroic {

    private final double damagePercentDecreaseFromPlayers = 25;


    @Override
    public String getName() {
        return "YIJKI";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&8✧ &f&lYijki Mask &8✧"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oYijki face mask."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&8✧ &f&lYijki Torso &8✧"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe forbidden mantel of yijki."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&8✧ &f&lFabled Robes of Yijki. &8✧"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe fabled robes of yijki."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&8✧ &f&lYijki Footwraps &8✧"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oLight as feather, heavy as stone."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&f&lYijki Effects"));
        message.add(CC.translate("&f • &fEnemies deal 30% less damage to you."));
        message.add(CC.translate("&f • &fRevenge of Yijki Passive Ability."));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oFeeling threatened by the Yijki"));
        lore.add(CC.translate("&7&othat awaits you round the corner."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lYijki Effects"));
        lore.add(CC.translate("&f • &fEnemies deal 30% less damage to you."));
        lore.add(CC.translate("&f • &fRevenge of Yijki Passive Ability."));
        //lore.add(CC.translate("&7&o(Requires all 4 yijki items.)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "YijkiSet");

    }

    @Override
    public Material getDisplayMaterial() {
            return Material.NETHER_STALK;
    }

    @Override
    public String getDisplayName() {
        return "&f&lYijki";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7An absolute massive, corrupted"));
        lore.add(CC.translate("&7executioner blade imbued with"));
        lore.add(CC.translate("&7highly destructive dark magic."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&f&lYijki Effects"));
        lore.add(CC.translate("&f • &fDeal +10% damage to all enemies."));
        lore.add(CC.translate("&f • &f+25% Revenge of Yijki Ability."));
        //lore.add(CC.translate("&7(&oRequires all 4 yijki set items.&7)"));
        return lore;
    }

    /*
    @Override
    public Material[] getWeaponMaterials() {
        return new Material[] { Material.DIAMOND_AXE };
    }

     */

    @Override
    public void onWeaponAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(5, event, "YijkiWeapon");
        }

    }

    @Override
    public Color getColor() {
        return org.bukkit.Color.fromRGB(255, 255, 255);
    }

    @Override
    public String getSwordName() {
        return "&8✧ &f&lYijki Dagger &8✧";
    }
}
