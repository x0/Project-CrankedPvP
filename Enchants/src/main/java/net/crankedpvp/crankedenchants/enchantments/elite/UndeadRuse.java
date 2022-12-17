package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.custommobs.EntityTypes;
import net.crankedpvp.crankedenchants.struct.custommobs.UndeadRuseZombie;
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

public class UndeadRuse extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.005;
    @ConfigValue
    private int cooldown = 200;

    public UndeadRuse() {
        super("Undead Ruse", EnchantTier.ELITE, false, 10, GearType.ARMOR, "When hit you have a chance to spawn zombie hordes", "to distract and disorient your opponents.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;
/*        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            Player target = (Player) attacker;
            Entity entity = EntityTypes.spawnEntity(new UndeadRuseZombie(victim.getWorld(), victim, target), victim.getLocation());
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), entity::remove, 400L);
            super.registerCooldown(victim, cooldown);
        }*/
    }

    @EventHandler
    public void onEntityTargetPlayer(EntityTargetLivingEntityEvent event) {
/*        if (event.getEntityType() != EntityType.ZOMBIE) return;
        if (!(event.getTarget() instanceof Player)) return;
        if (!event.getEntity().hasMetadata("zombie-target")) return;
        String uuid = String.valueOf(event.getEntity().getMetadata("zombie-target").get(0).asString());
        if (!uuid.equals(event.getTarget().getUniqueId().toString())) event.setCancelled(true);*/
    }
}
