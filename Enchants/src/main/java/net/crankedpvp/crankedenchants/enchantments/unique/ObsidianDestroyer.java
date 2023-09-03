package net.crankedpvp.crankedenchants.enchantments.unique;

import com.massivecraft.factions.*;
import net.coreprotect.CoreProtect;
import net.coreprotect.CoreProtectAPI;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ObsidianDestroyer extends Enchantment {

    private final CoreProtectAPI coreProtectAPI;

    public ObsidianDestroyer() {
        super("Obsidian Destroyer", EnchantTier.UNIQUE, false, 5, GearType.PICKAXE, "Chance to automatically break obsidian", "on swing.");
        this.coreProtectAPI = CoreProtect.getInstance().getAPI();
    }

    @EventHandler
    public void procObsidianBreaker(PlayerInteractEvent event) {
        if (event.isCancelled()) return;
        if (event.getAction() == Action.LEFT_CLICK_BLOCK && event.hasBlock() && event.getClickedBlock().getType() == Material.OBSIDIAN) {

            ItemStack itemStack = event.getPlayer().getItemInHand();

            if (itemStack == null) return;
            if (!this.getType().getItems().contains(itemStack.getType())) return;

            EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

            if (!enchantedItemBuilder.hasEnchantment(this)) return;
            FLocation breakLoc = new FLocation(event.getClickedBlock().getLocation());
            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(event.getPlayer());
            Faction faction = fPlayer.getFaction();

            if (faction.equals(Board.getInstance().getFactionAt(breakLoc)) || Board.getInstance().getFactionAt(breakLoc).isWilderness()) {
                if (faction.doesLocationHaveOwnersSet(breakLoc)) {
                    if (!faction.isPlayerInOwnerList(fPlayer, breakLoc)) {
                        return;
                    }
                }
                this.coreProtectAPI.logRemoval(event.getPlayer().getName(), event.getClickedBlock().getLocation(), event.getClickedBlock().getType(), event.getClickedBlock().getData());
                event.getClickedBlock().setTypeIdAndData(0, (byte) 0, true);
                event.getPlayer().getWorld().dropItem(event.getClickedBlock().getLocation(), new ItemStack(Material.OBSIDIAN));
            }
        }
    }
}
