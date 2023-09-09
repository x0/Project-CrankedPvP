package net.crankedpvp.crankedarmor.armorsets.current;

import net.crankedpvp.crankedarmor.cooldowns.YijkiLightningCooldown;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Heroic;
import net.crankedpvp.crankedarmor.struct.Sword;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.annotations.ConfigValue;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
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

public class YijkiArmorSet extends ArmorSet implements Weapon, Sword, Listener, Heroic, Weighable {

    @ConfigValue
    private double damagePercentDecreaseFromPlayers = 25;

    @ConfigValue
    private double abilityChance = 3;
    @ConfigValue
    private int abilityCooldown = 60;


    @Override
    public String getName() {
        return "YIJKI";
    }

    @Override
    protected ItemStack getHelmet() {
        return (new ItemBuilder(Material.DIAMOND_HELMET))
                .setName(CC.translate("&f&lYijki Mask"))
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
                .setName(CC.translate("&f&lYijki Torso"))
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
                .setName(CC.translate("&f&lFabled Robes of Yijki."))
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
                .setName(CC.translate("&f&lYijki Footwraps"))
                /*
                .addLoreLine("")
                .addLoreLine(CC.translate("&7&oLight as feather, heavy as stone."))

                 */
                .addEnchantment(Enchantment.DEPTH_STRIDER, 3)

                .addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4)
                .addEnchantment(Enchantment.DURABILITY, 3).build();
    }

    @Override
    public List<String> getEquipMessage() {
        List<String> message = new ArrayList<>();
        message.add("");
        message.add(CC.translate("&f&lYijki Effects"));
        message.add(CC.translate("&f • &fEnemies deal 7.5% less damage to you."));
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
        lore.add(CC.translate("&f • &fEnemies deal 7.5% less damage to you."));
        lore.add(CC.translate("&f • &fRevenge of Yijki Passive Ability."));
        //lore.add(CC.translate("&7&o(Requires all 4 yijki items.)"));
        return lore;
    }

    public void onAttack(Player attacker, Entity attacked, EntityDamageByEntityEvent event) {

    }

    public void onAttacked(Player attacked, Entity attacker, EntityDamageByEntityEvent event) {
        super.getDamageHandler().reduceDamage(this.damagePercentDecreaseFromPlayers, event, "YijkiSet");

        if(CooldownUtils.isCooldownActive(attacked, "YijkiLightning")) return;
        if(Math.random() > abilityChance / 100) return;
        super.getDamageHandler().reduceDamage(50, event, "YijkiAbility");
        CooldownUtils.registerCooldown(attacked, new YijkiLightningCooldown("YijkiLightning", this.abilityCooldown));
        PVPUtils.strikeLightningCircle(attacked.getLocation());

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
        lore.add(CC.translate("&f • &fDeal +10% damage to enemies."));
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
        return "&f&lYijki Dagger";
    }

    @Override
    public int getWeight() {
        return 0;
    }
}
