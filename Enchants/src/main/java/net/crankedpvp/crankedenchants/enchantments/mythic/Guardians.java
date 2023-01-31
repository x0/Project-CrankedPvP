package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.custommobs.EntityTypes;
import net.crankedpvp.crankedenchants.struct.custommobs.GuardiansIronGolem;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;

public class Guardians extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.005;
    @ConfigValue
    private int cooldown = 200;

    private Player target;

    public Guardians() {
        super("Guardians", EnchantTier.MYTHIC, false, 10, GearType.ARMOR, "Chance to spawn iron golems to assist", "you in combat and watch over you.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
        this.target = (Player) attacker;

        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            Entity entity = EntityTypes.spawnEntity(new GuardiansIronGolem(victim.getWorld(), victim, target), victim.getLocation());
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), entity::remove, 400L);
            super.registerCooldown(victim, cooldown);
        }
    }

    @EventHandler
    public void onEntityTargetPlayer(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() != EntityType.IRON_GOLEM) return;
        if (!(event.getTarget() instanceof Player)) return;
        if (this.target == null) return;
        if (!event.getEntity().hasMetadata("guardian-target")) return;
        String uuid = String.valueOf(event.getEntity().getMetadata("guardian-target").get(0).asString());
        if (!uuid.equals(String.valueOf(this.target.getUniqueId()))) return;
        if (!this.target.getUniqueId().equals(event.getTarget().getUniqueId())) event.setCancelled(true);
    }
}
