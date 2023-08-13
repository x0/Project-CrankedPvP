package net.crankedpvp.crankedenchants.listeners;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.BookApplyEvent;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class BookListeners implements Listener {
    
    private final EnchantRegister enchantRegister;
    private ParticleBuilder critMagicParticle;
    private ParticleBuilder lavaParticle;
    private ParticleBuilder spellParticle;

    public BookListeners(CrankedEnchants plugin) {
        this.enchantRegister = plugin.getEnchantRegister();
        this.initParticles();

    }
    
    @EventHandler
    public void onRightClickRandomBook(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!CrankedEnchantsAPI.isRandomEnchantBook(event.getItem())) return;

        Player player = event.getPlayer();
        //if(event.isCancelled()) return;
        if (!InventoryUtils.hasAvailableSlot(player)) {
            Language.FULL_INVENTORY.send(player);
            player.playSound(player.getLocation(), Sound.VILLAGER_NO, 0.7f, 1.4f);
            return;
        }

        ItemStack itemStack = event.getItem();

        EnchantTier enchantTier = CrankedEnchantsAPI.getRandomEnchantBookTier(itemStack);

        Enchantment enchantment = this.enchantRegister.selectRandomEnchantment(enchantTier);

        if (enchantment == null) return;

        BookBuilder bookBuilder = new BookBuilder(enchantment);

        if (bookBuilder.getBookLevel() > enchantment.getMax()) {
            event.getPlayer().sendMessage(CC.translate("&d&lEnchantments&8 " + Arrow.arrow() + " &7You cannot apply books above the max level."));
        }

        ItemStack book = bookBuilder.build();
        EnchantTier tier = bookBuilder.getBookEnchantment().getTier();
        player.getInventory().addItem(book);


        player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 0.7f, 1.4f);
        Language.BOOK_OPEN.send(event.getPlayer(), str -> str.replace("{book-type}", tier.getColor() + tier.getFormatedName()).replace("{book}", tier.getColor() + bookBuilder.getBookEnchantment().getName()));

        if (itemStack.getAmount() > 1) {
            itemStack.setAmount(itemStack.getAmount() - 1);
        } else {
            event.getPlayer().setItemInHand(null);
        }

        player.updateInventory();
    }


    @EventHandler
    public void onBookRightClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!CrankedEnchantsAPI.isEnchantBook(event.getItem())) return;

        Language.BOOK_RIGHT_CLICK.send(event.getPlayer());
    }


    @EventHandler
    public void onBookApply(InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCursor() == null) return;
        Player player = (Player) event.getWhoClicked();
        if (player.getGameMode() != GameMode.SURVIVAL) return;
        //if(event.isCancelled()) return;
        if (event.getClickedInventory() != event.getWhoClicked().getInventory()) return;
        if (!CrankedEnchantsAPI.isEnchantBook(event.getCursor()) || !ItemUtils.isEnchantable(event.getCurrentItem())) return;
        if (player.getWorld().getName().contains("underworld")) return;

        if (event.getCurrentItem().getType() == Material.DIAMOND_HOE && event.getCurrentItem().getType() == Material.GOLD_HOE) {
            NBTItem nbtItem = new NBTItem(event.getCurrentItem());
            if (!nbtItem.hasKey("hookItem") || !nbtItem.getString("hookItem").equals("hookItem")) {
                return;
            }
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(event.getCurrentItem());
        BookBuilder bookBuilder = new BookBuilder(event.getCursor());
        Enchantment enchantment = bookBuilder.getBookEnchantment();
        int level = bookBuilder.getBookLevel();


        BookApplyEvent bookApplyEvent = new BookApplyEvent(bookBuilder, enchantedItemBuilder);
        Bukkit.getPluginManager().callEvent(bookApplyEvent);

        if (event.isCancelled()) {
            player.sendMessage(CC.translate(bookApplyEvent.getCancelMessage()));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 5.0F, 0.1F);
            event.setCancelled(true);
            return;
        }

        switch (this.applyEnchantment(enchantedItemBuilder, bookBuilder)) {
            case FAIL:
                event.setCancelled(true);
                event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 3.0F, 0.1F);
                break;
            case SUCCESS:
                event.setCancelled(true);
                enchantedItemBuilder.addEnchantment(enchantment, level);
                event.setCurrentItem(enchantedItemBuilder.build());
                event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
                player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0f, 0.75f);
                this.spellParticle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 20));
                this.critMagicParticle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 20));
                break;
            case DESTROY:
                event.setCancelled(true);
                event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
                event.setCurrentItem(null);
                player.playSound(player.getLocation(), Sound.LAVA_POP, 5.0F, 0.1F);
                this.lavaParticle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 20));
                break;
            case CONTAINS_HIGHER_LEVEL:
                event.setCancelled(true);
                Language.ALREADY_HAS_ENCHANTMENT.send(player);
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 5.0F, 0.1F);
                break;
            case CONTAINS_LOWER_LEVEL:
                event.setCancelled(true);
                enchantedItemBuilder.removeEnchantment(enchantment);
                enchantedItemBuilder.addEnchantment(enchantment, level);
                event.setCurrentItem(enchantedItemBuilder.build());
                event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
                player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0f, 0.75f);
                this.spellParticle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 20));
                this.critMagicParticle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 20));
                break;
            case INVALID_COUNT:
                event.setCancelled(true);
                break;
            case INVALID_TYPE:
                event.setCancelled(true);
                Language.INVALID_ITEM_TYPE_FOR_ENCHANT.send(player, str -> str.replace("{valid-type}", enchantment.getType().name().toLowerCase(Locale.ROOT)));
                break;
            case NOT_ENOUGH_SLOTS:
                event.setCancelled(true);
                Language.NOT_ENOUGH_SLOTS.send(player, str -> str.replace("{slots}", String.valueOf(enchantedItemBuilder.getSlots())));
                break;
            case PROTECTED:
                event.setCancelled(true);
                event.setCursor(ItemUtils.decreaseItemStackAmountByOne(event.getCursor()));
                enchantedItemBuilder.setProtected(false);
                event.setCurrentItem(enchantedItemBuilder.build());
                Language.ITEM_PROTECTED_BY_WHITE_SCROLL.send(player);
                break;
            case HEROIC_MISSING_BASE_ENCHANT:
                event.setCancelled(true);
                HeroicEnchantment heroicEnchantment = ((HeroicEnchantment) enchantment);
                Language.APPLY_HEROIC_MISSING_BASE_ENCHANT.send(player, str -> str.replace("{enchantment}", StringUtils.toNiceString(heroicEnchantment.getBaseEnchantment())));
                break;
        }
    }

    private EnchantResult applyEnchantment(EnchantedItemBuilder enchantedItemBuilder, BookBuilder bookBuilder) {
        Enchantment enchantment = bookBuilder.getBookEnchantment();

        if (enchantedItemBuilder.build().getAmount() > 1)
            return EnchantResult.INVALID_COUNT;

        if (!enchantment.getType().getItems().contains(enchantedItemBuilder.build().getType())) {
            return EnchantResult.INVALID_TYPE;
        }

        if (enchantedItemBuilder.hasEnchantment(enchantment)) {
            if (enchantedItemBuilder.getEnchantmentLevel(enchantment) < bookBuilder.getBookLevel()) {
                return EnchantResult.CONTAINS_LOWER_LEVEL;
            }
            return EnchantResult.CONTAINS_HIGHER_LEVEL;
        }

        if (enchantedItemBuilder.getAmountOfEnchantments() + 1 > enchantedItemBuilder.getSlots() && bookBuilder.getBookEnchantment().getTier() != EnchantTier.HEROIC) {
            return EnchantResult.NOT_ENOUGH_SLOTS;
        }

        if (enchantment instanceof HeroicEnchantment) {
            HeroicEnchantment heroicEnchantment = ((HeroicEnchantment) enchantment);
            if (!enchantedItemBuilder.getEnchantmentsAsString().containsKey(heroicEnchantment.getBaseEnchantment())) {
                return EnchantResult.HEROIC_MISSING_BASE_ENCHANT;
            }
        }

        if (bookBuilder.getSuccessRate() >= this.generateChance()) {
            return EnchantResult.SUCCESS;
        }

        if (bookBuilder.getDestroyRate() > this.generateChance()) {

            if (enchantedItemBuilder.isProtected()) {
                return EnchantResult.PROTECTED;
            }

            return EnchantResult.DESTROY;
        }

        return EnchantResult.FAIL;
    }

    private enum EnchantResult {
        SUCCESS, FAIL, DESTROY, INVALID_COUNT, INVALID_TYPE, CONTAINS_LOWER_LEVEL, CONTAINS_HIGHER_LEVEL, NOT_ENOUGH_SLOTS, PROTECTED, HEROIC_MISSING_BASE_ENCHANT
    }

    private int generateChance() {
        return ThreadLocalRandom.current().nextInt(1, 101);
    }

    private void initParticles() {
        this.lavaParticle = new ParticleBuilder(ParticleEffect.LAVA)
                .setAmount(30)
                .setOffsetY(0.5f)
                .setSpeed(0.15f);

        this.spellParticle = new ParticleBuilder(ParticleEffect.SPELL)
                .setAmount(30)
                .setOffsetY(1f)
                .setSpeed(0.1f);


        this.critMagicParticle = new ParticleBuilder(ParticleEffect.CRIT_MAGIC)
                .setAmount(30)
                .setOffsetY(1f)
                .setSpeed(0.1f);
    }
}
