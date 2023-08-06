package net.crankedpvp.adminweapons.adminweapons.madebyretards;

import net.crankedpvp.adminweapons.cooldowns.AbilityCooldown;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Kazeshini extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IArmorSet, IHeroic, Weighable {

    @Override
    public String getName() {
        return "Kazeshini";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&c&lヂ&f&ki&r &c&l&nK&f&l&na&c&l&nz&f&l&ne&c&l&ns&f&l&nh&c&l&ni&f&l&nn&c&l&ni&r &f&ki&r&c&lヂ&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                " &4• &f+12.5% Silence Duration",
                " &4• &f+12.5% Reaper Hell Trap Chance",
                " &4• &f3% Reaper's Hellrage Ability",
                "",
                "&7&oWhat was once known as the &c\'wind of death\'",
                "&7&oIs returning with a &f&onew name. &77oWill it be as",
                "&c&opowerful &7&oas it was before? Who knows, but &c&oimmortals",
                "&7&osay that it sounds as &4deadly &cas it is..."

        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            if(Math.random() > 0.03) return;
            if(CooldownUtils.isCooldownActive(attacker, "hellrageability")) return;
            CooldownUtils.registerCooldown(attacker, new AbilityCooldown("hellrageability", 90));
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.INCREASE_DAMAGE, 4, "HellrageAbility", 5);
            attacker.sendMessage(CC.translate("&4&lHellrage &8" + Arrow.arrow() + " &eYour &4hellrage &eability has given you &cStrength IV"));
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public boolean equipWhiteScroll() {
        return true;
    }

    @Override
    public boolean equipHolyWhiteScroll() {
        return true;
    }

    @Override
    public int equipWeaponOrb() {
        return 11;
    }

    @Override
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("reaper");
    }

    @Override
    public int getWeight() {
        return 25;
    }
}