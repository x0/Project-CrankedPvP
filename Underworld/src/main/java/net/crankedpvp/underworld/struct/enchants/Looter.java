package net.crankedpvp.underworld.struct.enchants;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.underworld.struct.events.UnderworldWaveSpawnerGetLootEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class Looter extends Enchantment {

    public Looter() {
        super("Looter", EnchantTier.UNDERWORLD, false, 5, GearType.CHESTPLATE, "Has a chance to get more essence from underworld chests");
    }

    @EventHandler
    public void onWaveSpawnerLootClaim(UnderworldWaveSpawnerGetLootEvent event) {
        if (!CrankedEnchantsAPI.hasEnchantment(event.getUnderworldPlayer().getPlayer(), "looter")) return;

        Player player = event.getUnderworldPlayer().getPlayer();
        int level = CrankedEnchantsAPI.getEnchantmentLevel(player, "looter");
        event.getUnderworldPlayer().addEssence(level);
        player.sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + "&7 Collected an extra &c" + level + " essence&7 thanks to the &cLooter enchantment"));
    }
}