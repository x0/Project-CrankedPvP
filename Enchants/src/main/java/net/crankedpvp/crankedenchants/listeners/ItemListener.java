package net.crankedpvp.crankedenchants.listeners;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.inventories.OmniBlackScrollUI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.cache.SoulModeCache;
import net.crankedpvp.crankedenchants.struct.cache.SoulTrackerCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.*;
import net.crankedpvp.crankedenchants.struct.souls.SoulManager;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ItemListener implements Listener {

    private final List<Player> renameTagList;

    private final SoulManager soulManager;

    public ItemListener(CrankedEnchants plugin) {
        this.renameTagList = new ArrayList<>();
        this.soulManager = plugin.getSoulManager();
    }

    @EventHandler
    public void onDustApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        if (!CrankedEnchantsAPI.isDust(event.getCursor()) || !CrankedEnchantsAPI.isEnchantBook(event.getCurrentItem()))
            return;

        event.setCancelled(true);

        BookBuilder bookBuilder = new BookBuilder(event.getCurrentItem());

        if (bookBuilder.getSuccessRate() == 100) return;

        DustBuilder dustBuilder = new DustBuilder(event.getCursor());

        if (dustBuilder.getEnchantTier() != bookBuilder.getBookEnchantment().getTier()) return;

        ItemStack itemStack = bookBuilder.addSuccessRate(dustBuilder.getPercent()).build();

        event.setCurrentItem(itemStack);

        if (event.getCursor().getAmount() > 1) {
            event.getCursor().setAmount(event.getCursor().getAmount() - 1);
        } else {
            event.setCursor(null);
        }
    }

    @EventHandler
    public void onInfernalDustApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        if (!CrankedEnchantsAPI.isInfernalDust(event.getCursor()) || !CrankedEnchantsAPI.isEnchantBook(event.getCurrentItem()))
            return;

        event.setCancelled(true);

        BookBuilder bookBuilder = new BookBuilder(event.getCurrentItem());

        if (bookBuilder.getSuccessRate() == 100) return;

        InfernalDustBuilder infernalDustBuilder = new InfernalDustBuilder(event.getCursor());

        if (infernalDustBuilder.getEnchantTier() != bookBuilder.getBookEnchantment().getTier()) return;

        ItemStack itemStack = bookBuilder.setSuccessRate(100).build();

        event.setCurrentItem(itemStack);

        if (event.getCursor().getAmount() > 1) {
            event.getCursor().setAmount(event.getCursor().getAmount() - 1);
        } else {
            event.setCursor(null);
        }
    }

    @EventHandler
    public void onHeroicBlackScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isHeroicBlackScroll(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        event.setCancelled(true);

        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());

        if (!enchantedItemBuilder.hasEnchantments()) {
            Language.DOESNT_HAVE_ANY_ENCHANTMENTS.send(player);
            return;
        }

        HeroicBlackScrollBuilder blackScrollBuilder = new HeroicBlackScrollBuilder(event.getCursor());
        Enchantment enchantToRemove = enchantedItemBuilder.selectRandomEnchantment();

        BookBuilder bookBuilder = new BookBuilder(enchantToRemove, Math.min(enchantedItemBuilder.getEnchantmentLevel(enchantToRemove), enchantToRemove.getMax()));

        enchantedItemBuilder.removeEnchantment(enchantToRemove);

        player.getInventory().addItem(bookBuilder.setSuccessRate(blackScrollBuilder.getPercent()).setDestroyRate(100 - blackScrollBuilder.getPercent()).build());

        event.setCurrentItem(enchantedItemBuilder.build());
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
    }

    @EventHandler
    public void onOmniBlackScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isOmniBlackScroll(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        event.setCancelled(true);

        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());

        if (!enchantedItemBuilder.hasEnchantments()) {
            Language.DOESNT_HAVE_ANY_ENCHANTMENTS.send(player);
            return;
        }

        OmniBlackScrollUI omniBlackScrollUI = new OmniBlackScrollUI(enchantedItemBuilder.getEnchantments(), event);
        omniBlackScrollUI.getGui().open(event.getWhoClicked());
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
    }

    @EventHandler
    public void onBlackScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isBlackScroll(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        event.setCancelled(true);

        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());

        if (!enchantedItemBuilder.hasEnchantments()) {
            Language.DOESNT_HAVE_ANY_ENCHANTMENTS.send(player);
            return;
        }



        if(enchantedItemBuilder.getEnchantments().keySet().stream().noneMatch(enchantment -> enchantment.getTier() != EnchantTier.HEROIC)) {
            Language.ONLY_HAS_HEROIC_ENCHANTMENTS.send(player);
            return;
        }

        BlackScrollBuilder blackScrollBuilder = new BlackScrollBuilder(event.getCursor());
        Enchantment enchantToRemove = enchantedItemBuilder.selectRandomEnchantment(EnchantTier.HEROIC);

        BookBuilder bookBuilder = new BookBuilder(enchantToRemove, Math.min(enchantedItemBuilder.getEnchantmentLevel(enchantToRemove), enchantToRemove.getMax()));

        enchantedItemBuilder.removeEnchantment(enchantToRemove);

        player.getInventory().addItem(bookBuilder.setSuccessRate(blackScrollBuilder.getPercent()).setDestroyRate(100 - blackScrollBuilder.getPercent()).build());

        event.setCurrentItem(enchantedItemBuilder.build());
        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
    }

    @EventHandler
    public void onOrbClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!CrankedEnchantsAPI.isEnchantmentOrb(event.getItem())) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onOrbApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isEnchantmentOrb(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());
        OrbBuilder orbBuilder = new OrbBuilder(event.getCursor());
        int slots = orbBuilder.getSlots();
        int success = orbBuilder.getSuccessRate();

        event.setCancelled(true);

        if (!orbBuilder.getOrbType().canBeAppliedToItem(event.getCurrentItem())) {
            return;
        }

        if (enchantedItemBuilder.getSlots() >= orbBuilder.getSlots()) {
            return;
        }

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));

        if (success < this.generateChance()) {
            return;
        }

        enchantedItemBuilder.updateSlotsLore(slots);
        enchantedItemBuilder.setSlots(slots);
        event.setCurrentItem(enchantedItemBuilder.build());
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    @EventHandler
    public void onWhiteScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isWhiteScroll(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());

        event.setCancelled(true);

        if (enchantedItemBuilder.isProtected()) {
            return;
        }

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));

        enchantedItemBuilder.setProtected(true);
        event.setCurrentItem(enchantedItemBuilder.build());
    }

    @EventHandler
    public void onWhiteScrollClick(PlayerInteractEvent event) {
        if (event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if (!CrankedEnchantsAPI.isWhiteScroll(event.getItem())) return;

        if(event.isCancelled()) return;
        event.setCancelled(true);
        event.getPlayer().updateInventory();
    }

    @EventHandler
    public void onTransmogScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
       // if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isTransmogScroll(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());

        event.setCancelled(true);

        if (!enchantedItemBuilder.hasEnchantments()) {
            return;
        }

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));

        event.setCurrentItem(enchantedItemBuilder.sortEnchantLore().addEnchantAmountToName().build());
    }

    @EventHandler
    public void onRandomizationScrollApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isRandomizationScroll(event.getCursor()) || !CrankedEnchantsAPI.isEnchantBook(event.getCurrentItem())) {
            return;
        }
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;

        BookBuilder bookBuilder = new BookBuilder(event.getCurrentItem());
        RandomizationScrollBuilder randomizationScrollBuilder = new RandomizationScrollBuilder(event.getCursor());

        event.setCancelled(true);

        if (bookBuilder.getBookEnchantment().getTier() != randomizationScrollBuilder.getTier()) return;

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));

        event.setCurrentItem(bookBuilder.setSuccessRate(this.generateChance()).setDestroyRate(this.generateChance()).build());
    }

    @EventHandler
    public void onSoulTrackerApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;

        //if(event.isCancelled()) return;
        //if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;

        if (!CrankedEnchantsAPI.isSoulTracker(event.getCursor()) || !ItemUtils.isWeapon(event.getCurrentItem())) {
            return;
        }
       // if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return;
        if(!InventoryClickUtils.canClickItem(event)) return;
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());
        SoulTrackerBuilder soulTrackerBuilder = new SoulTrackerBuilder(event.getCursor());

        event.setCancelled(true);

        if (enchantedItemBuilder.hasSoulTrackerAlreadyApplied()) {
            Language.ALREADY_HAS_SOUL_TRACKER.send(player);
            return;
        }

        event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));

        event.setCurrentItem(enchantedItemBuilder.applySoulTracker(soulTrackerBuilder).build());
        Language.SOUL_TRACKER_APPLIED.send(player, str -> str
                .replace("{soul-tracker}", soulTrackerBuilder.getEnchantTier().getColor() + "&l" + soulTrackerBuilder.getEnchantTier().getFormatedName())
                .replace("{item}", StringUtils.toNiceString(event.getCurrentItem().getType().name()))
        );
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        this.renameTagList.remove(event.getPlayer());
    }

    @EventHandler
    public void onLeave(PlayerKickEvent event) {
        this.renameTagList.remove(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        if (!this.renameTagList.contains(event.getPlayer())) return;
        event.setCancelled(true);

        Player player = event.getPlayer();

        if (player.getItemInHand() == null || player.getItemInHand().getType() == Material.AIR) {
            Language.EMPTY_HAND.send(player);
            return;
        }

        if (!ItemUtils.isEnchantable(event.getPlayer().getItemInHand())) return;

        this.renameTagList.remove(event.getPlayer());
        Language.SUCCESSFULLY_RENAMED.send(player, str -> str.replace("{new-name}", CC.translate(event.getMessage())));
        player.setItemInHand(new ItemBuilder(player.getItemInHand()).setName(event.getMessage()).colorizeName().build());
    }

    @EventHandler
    public void onPlayerDeathUpdateSoulTracker(PlayerDeathEvent event) {
        Player killer = event.getEntity().getKiller();

        if (killer == null) return;

        ItemStack itemStack = killer.getItemInHand();

        if (killer.getItemInHand() == null) return;
        if (!ItemUtils.isWeapon(itemStack)) return;

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        if (!enchantedItemBuilder.hasSoulTrackerAlreadyApplied()) return;

        SoulTrackerCache soulTrackerCache = CacheUtils.getSoulTrackerCache(killer);

        if (soulTrackerCache.isOnHarvestCooldown(event.getEntity())) {
            Language.SOUL_HARVEST_COOLDOWN.send(killer, str -> str
                    .replace("{player}", event.getEntity().getName())
                    .replace("{time}", TimeUtils.formatSeconds(soulTrackerCache.getSecondsLeftOnHarvestCooldown(event.getEntity())))
            );
            return;
        }

        soulTrackerCache.addHarvestCooldown(event.getEntity());

        enchantedItemBuilder.incrementHarvestedSouls();
        enchantedItemBuilder.updateSoulsHarvested();

        killer.setItemInHand(enchantedItemBuilder.build());
        killer.updateInventory();
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onRenameTagClick(PlayerInteractEvent event) {
        if (event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if (!CrankedEnchantsAPI.isRenameTag(event.getItem())) return;

        event.setCancelled(true);
        Player player = event.getPlayer();

        if (this.renameTagList.contains(player)) return;

        if (event.getItem().getAmount() > 1) {
            event.getItem().setAmount(event.getItem().getAmount() - 1);
        } else {
            player.setItemInHand(null);
        }

        this.renameTagList.add(player);
        Language.RENAME_TAG_CLICKED.send(player);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onSecretDustClick(PlayerInteractEvent event) {
        if (event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if (!CrankedEnchantsAPI.isSecretDust(event.getItem())) return;

        event.setCancelled(true);
        Player player = event.getPlayer();

        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            return;
        }

        if (event.getItem().getAmount() > 1) {
            event.getItem().setAmount(event.getItem().getAmount() - 1);
        } else {
            player.setItemInHand(null);
        }

        SecretDust secretDust = new SecretDust(event.getItem());
        player.getInventory().addItem(secretDust.getDust());
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onSoulPearlClick(PlayerInteractEvent event) {
        if (event.isCancelled()) return;
        if (event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if (!CrankedEnchantsAPI.isSoulPearl(event.getItem())) return;

        Player player = event.getPlayer();
        SoulModeCache soulModeCache = this.soulManager.getSoulModeCache(player);

        if (soulModeCache == null || soulModeCache.getSouls() < 5) {
            event.setCancelled(true);
            player.setItemInHand(event.getItem());
            player.updateInventory();
            Language.OUT_OF_SOULS.send(player);
            player.playSound(player.getLocation(), Sound.ITEM_BREAK, 0.7f, 0.4f);
            return;
        }

        if (player.getItemInHand() == null) {
            player.setItemInHand(new SoulPearlBuilder().build());
        } else {
            player.getItemInHand().setAmount(event.getItem().getAmount() + 1);
        }

        player.updateInventory();

        soulModeCache.getSoulGemBuilder().removeSouls(5);
        soulModeCache.updateSoulGem();
    }

    private int generateChance() {
        Random random = new Random();
        return random.nextInt(101);
    }
}
