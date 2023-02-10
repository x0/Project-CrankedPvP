package net.crankedpvp.staritems.staritems;

import com.golfing8.winespigot.event.PlayerUpdateSpeedEvent;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.shards.events.PlayerShardBalanceUpdateEvent;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;

public class FlamingHollow extends StarItem {
    @Override
    public String getName() {
        return "Flaming Hollow";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.JACK_O_LANTERN;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.JACK_O_LANTERN;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lFlaming Hollow";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fHarness the power of this pumpkin,",
                "&fbecome an unstoppable scarecrow",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to freezes",
                "Permanent Speed IV effect"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onEquip(Player player) {
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "Flaming Hollow");
        PotionEffectUtils.bless(player);
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "Flaming Hollow");
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(victim.getWalkSpeed() == 0.2F) return;
    }

    @EventHandler
    public void walkSpeedChangeEvent(PlayerUpdateSpeedEvent event) {
        if(event.getPlayer() == null) return;
        if(!StarItemsAPI.playerHasStarItem(event.getPlayer(), this)) return;
        if(event.getNewSpeed() == 0.2F) return;
        event.setCancelled(true);
    }

}