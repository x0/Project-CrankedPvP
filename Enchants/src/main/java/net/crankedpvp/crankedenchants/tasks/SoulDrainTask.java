package net.crankedpvp.crankedenchants.tasks;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.cache.SoulModeCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.DrainSoulEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SoulEnchant;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.ArrayList;
import java.util.List;

public class SoulDrainTask extends BukkitRunnable {

    private final SoulManager soulManager;
    private final ParticleBuilder spellParticle;

    public SoulDrainTask(CrankedEnchants plugin) {
        this.soulManager = plugin.getSoulManager();
        this.spellParticle = new ParticleBuilder(ParticleEffect.SPELL)
                .setAmount(15)
                .setOffsetY(0.5f)
                .setSpeed(0.2f);
    }

    @Override
    public void run() {
        List<Player> ranOutOfSouls = new ArrayList<>();
        for (SoulModeCache soulModeCache : this.soulManager.getPlayersInSoulMode()) {
            Player player = soulModeCache.getPlayer();

            ItemStack itemStack = player.getInventory().getItem(soulModeCache.getSlot());

            if (!CrankedEnchantsAPI.isSoulGem(itemStack)) {
                this.soulManager.disableSoulMode(player);
                continue;
            }

            if (player.getItemInHand() == null) continue;
            if (!ItemUtils.isWeapon(player.getItemInHand())) continue;

            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(player.getItemInHand());
            int soulCost = 0;

            for (Enchantment enchantment : enchantedItemBuilder.getEnchantments().keySet()) {
                if (enchantment instanceof DrainSoulEnchant) {
                    DrainSoulEnchant soulEnchant = ((DrainSoulEnchant) enchantment);
                    soulCost += soulEnchant.getSoulCost();
                } else if (enchantment instanceof SoulEnchant) {
                    SoulEnchant soulEnchant = ((SoulEnchant) enchantment);
                    soulCost += soulEnchant.getSoulCost();
                }
            }

            if (soulCost == 0) continue;

            soulModeCache.getSoulGemBuilder().removeSouls(soulCost);
            player.playSound(player.getLocation(), Sound.EAT, 0.4F, 0.2F);
            this.spellParticle.setLocation(player.getLocation()).display(player);
            soulModeCache.updateSoulGem();

            if (soulModeCache.getSouls() % 100 == 0) {
                Language.SOUL_DRAIN_MESSAGE.send(player, s -> s.replace("{souls}", String.valueOf(soulModeCache.getSouls())));
            }

            if (soulModeCache.getSoulGemBuilder().getSouls() <= 0) {
                player.playSound(player.getLocation(), Sound.FIRE_IGNITE, 1.0F, 1.2F);
                soulModeCache.updateSoulGem();
                ranOutOfSouls.add(player);
            }
        }

        for (Player ranOutOfSoul : ranOutOfSouls) {
            this.soulManager.disableSoulMode(ranOutOfSoul);
        }
    }
}
