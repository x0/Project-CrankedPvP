package net.crankedpvp.crankedenchants.oldenchantments.soul;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.SoulModeCache;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.NaturesWrathCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SoulEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import net.crankedpvp.crankedenchants.tasks.NaturesWrathTask;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class NaturesWrath extends ArmorIncomingPVPDamageEventEnchant implements SoulEnchant {

    @ConfigValue
    private double procChance = 0.02;
    @ConfigValue
    private int cooldown = 200;
    @ConfigValue
    private List<String> procMessage = Arrays.asList("&r ", "&c&l** NATURE'S WRATH **", "&c&l- 75 Soul Gems", "&7&n{souls-left}&7 souls left.", "&r ");

    @ConfigValue
    private final String zeusBlockedMessage = "&b&l* ZEUS MASK [&7Blocked Natures Wrath&b&l] *";
    @ConfigValue
    private final String luciferSetBlockedMessage = "&5&l* LUCIFER SET [&7Blocked Natures Wrath&5&l] *";
    @ConfigValue
    private final String shackledBootsBlockedMessage = "&f&l* SHACKLED BOOTS [&7Blocked Natures Wrath&f&l] *";


    private final SoulManager soulManager;

    private final ParticleBuilder spellParticle;
    private final ParticleBuilder explosionParticle;
    private final ParticleBuilder lavaParticle;

    public NaturesWrath() {
        super("Natures Wrath", EnchantTier.SOUL, false, 4, GearType.ARMOR, "Passive Soul Enchantment. Temporarily freeze all enemies in a massive area around you,", "pushing them back and dealing massive nature damage.");
        this.soulManager = CrankedEnchants.getInstance().getSoulManager();
        this.explosionParticle = new ParticleBuilder(ParticleEffect.EXPLOSION_LARGE)
                .setAmount(5)
                .setOffsetY(0.5f)
                .setSpeed(0.15f);
        this.spellParticle = new ParticleBuilder(ParticleEffect.SPELL)
                .setAmount(50)
                .setOffsetY(0.5f)
                .setSpeed(0.15f);

        this.lavaParticle = new ParticleBuilder(ParticleEffect.LAVA)
                .setAmount(30)
                .setOffsetY(0.5f)
                .setSpeed(0.15f);
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.ENTITY_ATTACK && event.getCause() != EntityDamageEvent.DamageCause.PROJECTILE) return;
        if (super.isOnCooldown(victim)) return;
        if (Math.random() < this.procChance) {
            SoulModeCache soulModeCache = this.soulManager.getSoulModeCache(victim);

            if (!soulModeCache.hasEnoughSouls(this.getSoulCost())) {
                this.lavaParticle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayers(victim, 30));
                victim.playSound(victim.getLocation(), Sound.ITEM_BREAK, 0.7f, 0.4f);
                Language.OUT_OF_SOULS.send(victim);
                super.registerCooldown(victim, this.cooldown);
                return;
            }

            soulModeCache.getSoulGemBuilder().removeSouls(this.getSoulCost());
            soulModeCache.updateSoulGem();

            super.sendMessage(victim, this.procMessage, str -> str.replace("{souls-left}", String.valueOf(soulModeCache.getSouls())));

            int level = enchantInfo.getLevel();
            int radius = 8 + level * 5;

            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(victim);
            List<Player> affectedPlayers = new ArrayList<>();

            for (Entity nearbyEntity : victim.getNearbyEntities(radius, radius, radius)) {
                if (!(nearbyEntity instanceof Player)) continue;
                Player nearbyPlayer = ((Player) nearbyEntity);
                if (nearbyPlayer.getGameMode() != GameMode.SURVIVAL) continue;
                if (!PVPUtils.canPvPInRegion(nearbyPlayer)) continue;
                if(!victim.canSee(nearbyPlayer)) continue;


                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);

                if (fPlayer.getRelationTo(fPlayerNearby).isAtLeast(Relation.TRUCE)) continue;
                if (CrankedMasksAPI.hasMaskEquipped( fPlayerNearby.getPlayer(), CrankedMasks.getInstance().getMasksRegister().getMaskFromID("zeus"))) {
                    fPlayerNearby.getPlayer().sendMessage(zeusBlockedMessage);
                    continue;
                }

                if (Objects.equals(CrankedArmorAPI.getCurrentArmorSet(fPlayerNearby.getPlayer()), CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID("lucifer"))) {
                    fPlayerNearby.getPlayer().sendMessage(luciferSetBlockedMessage);
                    continue;
                }

                if(StarItemsAPI.playerHasStarItem(fPlayerNearby.getPlayer(), "shackledboots")) {
                    fPlayerNearby.getPlayer().sendMessage(shackledBootsBlockedMessage);
                    continue;
                }

                affectedPlayers.add(nearbyPlayer);
                this.spellParticle.setLocation(nearbyPlayer.getLocation()).display(PVPUtils.getNearbyPlayers(nearbyPlayer, 30));
                this.explosionParticle.setLocation(nearbyPlayer.getLocation()).display(PVPUtils.getNearbyPlayers(nearbyPlayer, 30));
                CacheUtils.getNaturesWrathCache(nearbyPlayer).applyNaturesWrathEffect(nearbyPlayer, level);
            }



            NaturesWrathTask naturesWrathTask = new NaturesWrathTask(affectedPlayers, level);
            naturesWrathTask.runTaskTimer(CrankedEnchants.getInstance(), 20L, 20L);

            super.registerCooldown(victim, this.cooldown);
        }
    }

    @EventHandler
    public void onPlayerLeaveWhileNatured(PlayerQuitEvent event) {
        NaturesWrathCache naturesWrathCache = CacheUtils.getNaturesWrathCache(event.getPlayer());
        if (naturesWrathCache.isAffected()) {
            naturesWrathCache.removeNaturesWrathEffect(event.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerDeathWhileNatured(PlayerDeathEvent event) {
        NaturesWrathCache naturesWrathCache = CacheUtils.getNaturesWrathCache(event.getEntity());
        if (naturesWrathCache.isAffected()) {
            naturesWrathCache.removeNaturesWrathEffect(event.getEntity());
        }
    }

    @EventHandler
    public void onPlayerLeaveWhileNatured(PlayerKickEvent event) {
        NaturesWrathCache naturesWrathCache = CacheUtils.getNaturesWrathCache(event.getPlayer());
        if (naturesWrathCache.isAffected()) {
            naturesWrathCache.removeNaturesWrathEffect(event.getPlayer());
        }
    }

    @Override
    public int getSoulCost() {
        return 75;
    }
}
