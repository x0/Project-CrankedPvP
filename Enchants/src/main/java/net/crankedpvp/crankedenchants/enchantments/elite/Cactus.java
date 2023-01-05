package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.RageStacksCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Silenceable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;
import xyz.xenondevs.particle.data.texture.BlockTexture;

public class Cactus extends ArmorIncomingPVPDamageEventEnchant implements Silenceable, Reloadable {

    @ConfigValue
    private final double damage = 0.5;
    private ParticleBuilder particle;

    @ConfigValue
    private final int particleAmount = 1000;
    @ConfigValue
    private final double particleYoffset = 0.7;
    @ConfigValue
    private final double particleSpeed = 0.05;

    public Cactus() {
        super("Cactus", EnchantTier.ELITE, false, 2, GearType.ARMOR, "Injures your attacker but does not", "affect your durability.");
        this.reloadValues();
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        Player attackerPlayer = ((Player) attacker);
        if(StarItemsAPI.playerHasStarItemInCache(attackerPlayer)) {
            if(StarItemsAPI.getStarItemFromCache(attackerPlayer).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("piclorammadness"))) return;
        }
        if (CrankedEnchantsAPI.hasEnchantment(attackerPlayer, "anticactus")) return;
        ArmorSet currentArmorSet = CrankedArmorAPI.getCurrentArmorSet(attackerPlayer);
        if(currentArmorSet != null)
            if(currentArmorSet.getID().equalsIgnoreCase("draco")) return;
        //super.getDamageHandler().removeHealth(attackerPlayer, 0.5, this.getName());
        this.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 30));
        attackerPlayer.playEffect(attackerPlayer.getLocation(), Effect.STEP_SOUND, Material.CACTUS);

        RageStacksCache attackerRageStack = CacheUtils.getRageStackCache(attackerPlayer);
        if (attackerRageStack.getRageStack() > 0) {
            attackerRageStack.resetRageStack();
        }
    }

    @Override
    public void reloadValues() {
        this.particle = new ParticleBuilder(ParticleEffect.BLOCK_DUST)
                .setParticleData(new BlockTexture(Material.CACTUS))
                .setAmount(particleAmount)
                .setOffsetY((float) particleYoffset)
                .setSpeed((float) particleSpeed);
    }
}
