package net.crankedpvp.crankedenchants.struct.enchantstruct;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityDeathEvent;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;

public abstract class ArmorPlayerDeathEventEnchant extends Enchantment {

    public ArmorPlayerDeathEventEnchant(String name, EnchantTier tier, boolean stackable, int max, EnchantType type, String... description) {
        super(name, tier, stackable, max, type, description);
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();

        if (victim.getKiller() == null) return;
        Player killer = victim.getKiller();

        if (!CrankedEnchantsAPI.hasEnchantment(victim, this)) return;

        EnchantInfo info = CrankedEnchantsAPI.getEnchantmentInfo(victim, this);

        EnchantProcEvent procEvent = new EnchantProcOnEntityDeathEvent(killer, victim, this, info.getLevel());
        Bukkit.getPluginManager().callEvent(procEvent);

        if(procEvent.isCancelled()) return;

        this.runEntityDeathEvent(event, killer, victim, info);
    }

    public abstract void runEntityDeathEvent(PlayerDeathEvent event, Player killer, Player victim, EnchantInfo enchantInfo);
}
