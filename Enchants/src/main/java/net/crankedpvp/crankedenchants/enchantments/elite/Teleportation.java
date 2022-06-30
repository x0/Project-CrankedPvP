package net.crankedpvp.crankedenchants.enchantments.elite;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.events.EnchantProcEvent;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

public class Teleportation extends Enchantment {

    public Teleportation() {
        super("Teleportation", EnchantTier.ELITE, false, 5, EnchantType.BOW, "When an ally or faction member is hit", "with your arrow, you teleport to them.");
    }

    @EventHandler
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player) || !(event.getDamager() instanceof Arrow)) return;

        Arrow arrow = (Arrow) event.getDamager();

        if (!(arrow.getShooter() instanceof Player)) return;

        Player victim = (Player) event.getEntity();
        Player attacker = (Player) arrow.getShooter();

        ItemStack itemStack = attacker.getItemInHand();

        if (!ItemUtils.isEnchantable(itemStack)) return;

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        if (!enchantedItemBuilder.hasEnchantment(this)) return;

        EnchantProcEvent procEvent = new EnchantProcOnEntityEvent(victim, attacker, this, enchantedItemBuilder.getEnchantmentLevel(this));
        Bukkit.getPluginManager().callEvent(procEvent);

        if (procEvent.isCancelled()) return;

        FPlayer fPlayerVictim = FPlayers.getInstance().getByPlayer(victim);
        FPlayer fPlayerAttacker = FPlayers.getInstance().getByPlayer(attacker);
        Relation relation = fPlayerVictim.getRelationTo(fPlayerAttacker);

        if (!relation.isAlly() && !relation.isTruce() && !relation.isMember()) return;

        attacker.teleport(victim.getLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
    }
}
