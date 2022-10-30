package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class BlurredSoaker extends StarItem implements Listener {
    @Override
    public String getName() {
        return "Blurred Soaker";
    }

    @Override
    public Material getMaterial() {
        return Material.SPONGE;
    }

    @Override
    public short getData() {
        return 1;
    }

    @Override
    public String getDisplayName() {
        return "&b&lBlurred Soaker";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fControl the power of this infinitely",
                "&fsoaking sponge and conquer with it.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Permanent Speed IV effect.", "+15% Damage while in water", "Immune to new debuffs while in water");
    }


    @EventHandler
    public void onPotionEffectWithBlurredSoaker(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (StarItemsAPI.getStarItemFromCache(player) != null && Objects.equals(StarItemsAPI.getStarItemFromCache(player), this)) {
            if(!player.getLocation().getBlock().isLiquid()) return;
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(attacker.getLocation().getBlock().isLiquid())
                super.getDamageHandler().increaseDamage(15, event, "BlurredSoaker");
        }
    }

    public void onEquip(Player player) {
        PotionEffectUtils.bless(player);
        PotionEffectUtils.addPotionEffect(player, PotionEffectType.SPEED, 4, "BlurredSoaker");
    }

    public void onUnequip(Player player) {
        PotionEffectUtils.removePotionEffect(player, "BlurredSoaker");
    }
}
