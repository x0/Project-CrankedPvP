package net.crankedpvp.crankedenchants.listeners;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.items.SoulGemBuilder;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class SoulListener implements Listener {
    
    private final SoulManager soulManager;

    public SoulListener(CrankedEnchants plugin) {
        this.soulManager = plugin.getSoulManager();
    }

    @EventHandler(priority= EventPriority.HIGHEST, ignoreCancelled=true)
    public void onInventoryCombineSoulGems(InventoryClickEvent event) {
        if (!CrankedEnchantsAPI.isSoulGem(event.getCursor())) return;
        if (!CrankedEnchantsAPI.isSoulGem(event.getCurrentItem())) return;

        Player player = (Player)event.getWhoClicked();

        if (event.getCurrentItem().getAmount() > 1) {
            event.setCancelled(true);
            return;
        }

        if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;


        SoulGemBuilder cursorSoulGem = new SoulGemBuilder(event.getCursor());
        SoulGemBuilder currentSoulGem = new SoulGemBuilder(event.getCurrentItem());

        int cursorSouls = cursorSoulGem.getSouls();

        event.setCancelled(true);

        if (event.getCursor().getAmount() > 1) {
            event.getCursor().setAmount(event.getCursor().getAmount() - 1);
        } else {
            player.setItemOnCursor(null);
        }
        soulManager.disableSoulMode(player);
        currentSoulGem.addSouls(cursorSouls);
        event.setCurrentItem(currentSoulGem.build());
        player.playSound(player.getLocation(), Sound.ANVIL_USE, 1.0f, 1.4f);
        player.updateInventory();

    }

    @EventHandler
    public void onInventoryClickSoulGem(InventoryClickEvent event) {
        if (event.getSlot() < 0) return;

        ItemStack currentItemStack = event.getCurrentItem();
        Player player = ((Player) event.getWhoClicked());

        if (!this.soulManager.isInSoulMode(player)) return;

        int slot = event.getSlot();

        if (CrankedEnchantsAPI.isSoulGem(currentItemStack) && (event.getAction().name().startsWith("PICKUP") || event.getAction().name().startsWith("DROP"))) {

            if (slot != this.soulManager.getSoulModeCache(player).getSlot()) {
                return;
            }

            this.soulManager.disableSoulMode(player);
            return;
        }

        if (event.getAction() != InventoryAction.HOTBAR_SWAP) return;

        int hotbarButton = event.getHotbarButton();

        if (hotbarButton == -1) return;
        if (hotbarButton == slot) return;

        ItemStack hotbarItemStack = player.getInventory().getItem(hotbarButton);
        boolean isHotBarItemSoulGem = CrankedEnchantsAPI.isSoulGem(hotbarItemStack);
        boolean isCurrentItemSoulGem = CrankedEnchantsAPI.isSoulGem(currentItemStack);
        boolean isHotBarSlotDifferentToCacheSlot = hotbarButton != this.soulManager.getSoulModeCache(player).getSlot();
        boolean isCurrentSlotDifferentToCacheSlot = slot != this.soulManager.getSoulModeCache(player).getSlot();

        if (isHotBarItemSoulGem && isCurrentItemSoulGem) {
            if (isCurrentSlotDifferentToCacheSlot && isHotBarSlotDifferentToCacheSlot)
                return;

            if (!(event.getClickedInventory() instanceof PlayerInventory)) {
                this.soulManager.disableSoulMode(player);
                return;
            }


            int newSlot = isCurrentSlotDifferentToCacheSlot ? slot : hotbarButton;
            this.soulManager.getSoulModeCache(player).setSlot(newSlot);
        }

        if (isHotBarItemSoulGem) {
            if (isHotBarSlotDifferentToCacheSlot)
                return;

            if (!(event.getClickedInventory() instanceof PlayerInventory)) {
                this.soulManager.disableSoulMode(player);
                return;
            }

            this.soulManager.getSoulModeCache(player).setSlot(slot);
        }

        if (isCurrentItemSoulGem) {
            if (isCurrentSlotDifferentToCacheSlot)
                return;

            if (!(event.getClickedInventory() instanceof PlayerInventory)) {
                this.soulManager.disableSoulMode(player);
                return;
            }

            this.soulManager.getSoulModeCache(player).setSlot(hotbarButton);
        }
    }

    @EventHandler
    public void onDropSoulsWhileInSoulMode(PlayerDropItemEvent event) {
        if (!CrankedEnchantsAPI.isSoulGem(event.getItemDrop().getItemStack())) return;
        Player player = event.getPlayer();
        int slot = player.getInventory().getHeldItemSlot();
        if (this.soulManager.isInSoulMode(player) && slot != this.soulManager.getSoulModeCache(player).getSlot()) {
            return;
        }
        this.soulManager.disableSoulMode(event.getPlayer());
    }

    @EventHandler
    public void onPlayerToggleSoulMode(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!event.hasItem()) return;
        if (!CrankedEnchantsAPI.isSoulGem(event.getItem())) return;
        Player player = event.getPlayer();
        int slot = player.getInventory().getHeldItemSlot();
        //if(event.isCancelled()) return;
        SoulGemBuilder soulGemBuilder = new SoulGemBuilder(event.getItem());

        if (!this.soulManager.isInSoulMode(player) && soulGemBuilder.getSouls() <= 0) {
            if(soulGemBuilder.getSouls() < 100000) {
                soulGemBuilder.setSouls(500000);
                this.soulManager.toggleSoulMode(player, soulGemBuilder, slot);
                return;
            }
            Language.OUT_OF_SOULS.send(player);
            player.playSound(player.getLocation(), Sound.ITEM_BREAK, 0.7f, 0.4f);
            return;
        }

        if (this.soulManager.isInSoulMode(player) && slot != this.soulManager.getSoulModeCache(player).getSlot()) {
            Language.CLICKED_WRONG_SOUL_GEM.send(player);
            return;
        }
        this.soulManager.toggleSoulMode(player, soulGemBuilder, slot);
    }

    @EventHandler
    public void onDisconnectWhileInSoulMode(PlayerQuitEvent event) {
        this.soulManager.disableSoulMode(event.getPlayer());
    }

    @EventHandler
    public void onDisconnectWhileInSoulMode(PlayerKickEvent event) {
        this.soulManager.disableSoulMode(event.getPlayer());
    }

    @EventHandler
    public void onPlayerDeathWhileInSoulMode(PlayerDeathEvent event) {
        this.soulManager.disableSoulMode(event.getEntity());
    }
}
