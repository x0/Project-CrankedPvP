package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.SoulModeCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SoulEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import net.crankedpvp.crankedenchants.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Phoenix extends ArmorIncomingPVPDamageEventEnchant implements SoulEnchant {

    @ConfigValue
    private int cooldown = 160;
    @ConfigValue
    private String titleMessage = "&c&l** PHOENIX **";
    @ConfigValue
    private String nearbyPlayersMessage = "&c&l*** PHOENIX SOUL (&7{player}, -{soul-cost} souls&c&l) ***";
    @ConfigValue
    private String subTitleMessage = "&7You have &n{souls-left}&7 souls left.";
    @ConfigValue
    private String outOfSoulsMessage = "&c&l** OUT OF SOULS **";
    @ConfigValue
    private List<String> procMessage = Arrays.asList("&r ", "&6&l***&r &nPHOENIX SOUL&r &6&l***", "&c&l- {soul-cost} Soul Gems", "&7&n{souls-left}&7 souls left.", "&r ");
    private final SoulManager soulManager;
    private final ParticleBuilder particle;



    public Phoenix() {
        super("Phoenix", EnchantTier.SOUL, false, 3, EnchantType.BOOTS, "Passive soul enchantment. An attack that would normally kill", "you will instead heal you to full HP. Can only be activated", "once every couple minutes.");
        this.soulManager = CrankedEnchants.getInstance().getSoulManager();
        this.particle = new ParticleBuilder(ParticleEffect.FLAME)
                .setAmount(50)
                .setOffsetY(2)
                .setSpeed(0.1f);
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.isDead()) return;
        if (victim.getHealth() <= 0) return;
        if (victim.getHealth() - event.getFinalDamage() > 0.0) return;
        if (super.isOnCooldown(victim)) return;

        int soulCost = this.getSoulCost();
        SoulModeCache soulModeCache = this.soulManager.getSoulModeCache(victim);

        if (!soulModeCache.hasEnoughSouls(soulCost)) {
            super.sendMessage(victim, this.outOfSoulsMessage);
            return;
        }

        soulModeCache.getSoulGemBuilder().removeSouls(soulCost);
        soulModeCache.updateSoulGem();
        super.getDamageHandler().healEntity(victim, victim.getMaxHealth(), this.getName());

        super.sendMessage(victim, this.procMessage, str -> str.replace("{soul-cost}", String.valueOf(soulCost)).replace("{souls-left}", String.valueOf(soulModeCache.getSouls())));
        TitleUtils.sendTitle(victim, CC.translate(this.titleMessage), CC.translate(this.subTitleMessage.replace("{souls-left}", String.valueOf(soulModeCache.getSouls()))), 3, 30, 3);
        victim.playSound(victim.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0f, 1.25f);

        for (Entity nearbyEntity : victim.getNearbyEntities(48.0, 48.0, 48.0)) {
            if (!(nearbyEntity instanceof Player)) continue;
            Player nearbyPlayer = (Player) nearbyEntity;
            super.sendMessage(nearbyPlayer, this.nearbyPlayersMessage, str -> str.replace("{player}", victim.getName()).replace("{soul-cost}", String.valueOf(soulCost)));
            nearbyPlayer.playSound(victim.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0f, 1.25f);
        }

        this.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayers(victim, 30));

        super.registerCooldown(victim, this.cooldown);

    }

    @Override
    public int getSoulCost() {
        return ThreadLocalRandom.current().nextInt(500, 8000);
    }
}
