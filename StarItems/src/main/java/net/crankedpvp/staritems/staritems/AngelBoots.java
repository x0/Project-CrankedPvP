package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class AngelBoots extends StarItem {
    @Override
    public String getName() {
        return "Angel Boots";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.GOLD_BOOTS;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.GOLD_BOOTS;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&b&lAngel Boots";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA developed pair of boots",
                "&fwhich allow for faster, cleaner",
                "&fmovement throughout the warzone",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Permanent Speed IV Effect", "Auto Bless", "-5% Incoming Damage");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.BOOTS;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "Angel Boots");
        PotionEffectUtils.bless(player);
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Angel Boots");
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(5, event, "Angel Boots");
        }
    }

    @EventHandler
    public void onPotionEffect(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (StarItemsAPI.playerHasStarItem(player, this)) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }
}
