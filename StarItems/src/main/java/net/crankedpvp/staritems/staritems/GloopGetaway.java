package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.cooldowns.GloopGetawayCooldown;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GloopGetaway extends StarItem implements Listener {

    private final List<Player> gloopGetawayAbility = new ArrayList<>();

    @Override
    public String getName() {
        return "Gloop Getaway";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.SLIME_BLOCK;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SLIME_BLOCK;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&a&lGloop Getaway";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fAn informal variation of the slime",
                "&fthat allows you to passively escape",
                "&fat low HP",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("10% Holy White Scroll Negation", "Immune to fall damage", "Slime Fall Ability", "Gloop Getaway Ability");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(!this.gloopGetawayAbility.contains(attacker)) return;
            super.getDamageHandler().increaseDamage(10, event, "SlimeFallAbility");
        }
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(!(attacker instanceof Player)) return;
        if (event.isCancelled()) return;
        if (CooldownUtils.isCooldownActive(victim, "gloopGetawayAbility")) return;
        if(victim.getHealth() > victim.getMaxHealth() / 4) return;
        if(Math.random() > 0.05) return;
        CooldownUtils.registerCooldown(victim, new GloopGetawayCooldown("gloopGetawayAbility", 90));
        victim.setVelocity(new Vector(0, 12, 0));
        PotionEffectUtils.addPotionEffect(victim, PotionEffectType.REGENERATION, 3, "GloopGetawayAbility", 3);
        TitleUtils.sendTitle(victim, CC.translate("&a&lGloop Getaway"), CC.translate("&7&oIt's your time to escape..."), 1, 2, 1);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoinEvent(final PlayerJoinEvent event) {
        if(event.getPlayer() == null) return;
        this.gloopGetawayAbility.remove(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onEntityDamageEvent(final EntityDamageEvent event) {
        if(!(event.getEntity() instanceof Player)) return;
        final Player player = (Player) event.getEntity();
        if(event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            if(!StarItemsAPI.playerHasStarItemInCache(player)) return;
            if(!StarItemsAPI.getStarItemFromCache(player).contains(this)) return;
            event.setCancelled(true);
            if(Math.random() < 0.01) {
                this.gloopGetawayAbility.add(player);
                Bukkit.getScheduler().runTaskLater(super.getStarItemsPlugin(), () -> this.gloopGetawayAbility.remove(player), 5 * 20L);
            }
        }
    }
}
