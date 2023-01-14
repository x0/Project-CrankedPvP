package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PotionEffectAddEvent;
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

    @EventHandler
    public void onPotionEffect(PotionEffectAddEvent event) {
        if(event.getEffect().getType() != PotionEffectType.SLOW) return;
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (StarItemsAPI.playerHasStarItem(player, this)) {
            event.setCancelled(true);
        }
    }


}