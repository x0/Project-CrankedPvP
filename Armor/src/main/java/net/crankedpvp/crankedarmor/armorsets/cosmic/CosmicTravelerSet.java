package net.crankedpvp.crankedarmor.armorsets.cosmic;

import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Axe;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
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

public class CosmicTravelerSet extends ArmorSet implements Weapon, Axe, Listener, Heroic, Weighable {

    @ConfigValue
    private double damagePercentIncreaseToPlayers = 30;


    @Override
    public String getName() {
        return "TRAVELER";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&5&lInterdimensional Hood"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe savage mask of the Yeti."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getChestplate() {
        return (new ItemBuilder(Material.DIAMOND_CHESTPLATE))
                .setName(CC.translate("&5&lChestplate of Ad Infinitum"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe impermable chestplate of the Yeti."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getLeggings() {
        return (new ItemBuilder(Material.DIAMOND_LEGGINGS))
                .setName(CC.translate("&5&lTimeless Robes"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oThe cosy yet monstrous legs of the Yeti."))

                 */
                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    protected ItemStack getBoots() {
        return (new ItemBuilder(Material.DIAMOND_BOOTS))
                .setName(CC.translate("&5&lWarp Speed Sandals"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oBigfoot has nothing on these boots."))

                 */
                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)

                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&5&lTraveler Effects"));
        message.add(CC.translate("&5 • &fDeal +30% damage to enemies."));
        message.add(CC.translate("&5 • &fTime Warp Ability"));
        message.add("");
        return message;
    }

    public List<String> getArmorLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7&oTravelling throughout galaxies"));
        lore.add(CC.translate("&7&ois not an easy as it may seem.."));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lTraveler Effects"));
        lore.add(CC.translate("&5 • &fDeal +30% damage to enemies."));
        lore.add(CC.translate("&5 • &fTime Warp Ability"));
        //lore.add(CC.translate("&7&o(Requires all 4 yeti items.)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {
        if (attacked instanceof Player) {
            super.getDamageHandler().increaseDamage(this.damagePercentIncreaseToPlayers, event, this.getName() + "Set");
        }
    }


    @Override
    public Material getDisplayMaterial() {
        return Material.WATCH;
    }

    @Override
    public String getDisplayName() {
        return "&5&lTravellr";
    }

    @Override
    public List<String> getWeaponLore() {
        List<String> lore = new ArrayList<>();
        lore.add(CC.translate(""));
        lore.add(CC.translate("&7The mythic, fabled magic axe"));
        lore.add(CC.translate("&7with the impossible power to"));
        lore.add(CC.translate("&7cut the very fabric of time"));
        lore.add(CC.translate(""));
        lore.add(CC.translate("&5&lTraveler Effects"));
        lore.add(CC.translate("&5 • &fDeal +10% damage to all enemies"));
        //lore.add(CC.translate("&7(&oRequires all 4 yeti set items.&7)"));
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
            super.getDamageHandler().increaseDamage(5, event, this.getName() + "Weapon");
        }

    }



    @Override
    public Color getColor() {
        return Color.fromRGB(179, 47, 255);
    }


    @Override
    public String getAxeName() {
        return "&5&lTime Splitter";
    }

    @Override
    public int getWeight() {
        return 5;
    }
}
