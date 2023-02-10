package net.crankedpvp.staritems;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.HookUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.staritems.inventory.StarItemsInventory;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class StarItemsAPI {

    public static final ItemStack starItemExtractor = buildStarItemExtractor();

    private static ItemStack buildStarItemExtractor() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.FEATHER, "&6&lStar Item Extractor",
                "&7Drag n Drop onto an item that",
                "&7has a star item equipped to",
                "&7remove the star item from it");
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "starItemExtractor");
        return nbtItem.getItem();
    }

    public static boolean playerHasStarItemEquipped(Player player) {
        return Objects.requireNonNull(getPlayersEquippedStarItems(player)).size() > 0;
    }

    public static List<StarItem> getPlayersEquippedStarItems(Player player) {
        List<StarItem> starItems = new ArrayList<>();
        for(ItemStack armorContent : player.getInventory().getArmorContents()) {
            if(!itemHasStarItemEquipped(armorContent)) continue;
            if(isFounderStar(armorContent)) {
                return new ArrayList<>(StarItemsPlugin.getInstance().getStarItemManager().getStarItems());
            }
            starItems.add(getEquippedStarItem(armorContent));
        }
        return starItems;
    }

    private static boolean isFounderStar(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        return nbtItem.getString("starItem").equals("founderStar");
    }

    public static StarItem getEquippedStarItem(ItemStack itemStack) {
        if(!itemHasStarItemEquipped(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        return StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtItem.getString("starItem"));
    }

    public static boolean itemHasStarItemEquipped(ItemStack itemStack) {
        if(itemStack == null || itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        return nbtItem.hasKey("starItem");
    }

    public static boolean isStarItem(ItemStack itemStack) {
        if(itemStack == null) return false;
        if(itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        if(!nbtItem.hasKey("cosmicType")) return false;
        if(!nbtItem.getString("cosmicType").equals("staritem")) return false;
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return false;
        if(!StarItemsPlugin.getInstance().getStarItemManager().isStarItem(nbtCompound.getString("starItemType"))) return false;
        StarItem starItem = StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtCompound.getString("starItemType"));
        return starItem != null;
    }

    public static StarItem getStarItemFromItemStack(ItemStack itemStack) {
        if(!isStarItem(itemStack)) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!StarItemsPlugin.getInstance().getStarItemManager().isStarItem(nbtCompound.getString("starItemType"))) return null;
        return StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(nbtCompound.getString("starItemType"));
    }

    public static void refreshStarItemForPlayer(Player player) {
        if(!playerHasStarItemEquipped(player)) {
            StarItemsPlugin.getInstance().getStarItemManager().removeFromCacheCompletely(player);
            return;
        }
        List<StarItem> starItems = getPlayersEquippedStarItems(player);
        StarItemsPlugin.getInstance().getStarItemManager().addToCache(player, starItems);
    }

    public static List<StarItem> getStarItemFromCache(Player player) {
        Map<Player, List<StarItem>> cachedPlayers = StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers();
        if(!cachedPlayers.containsKey(player)) return new ArrayList<>();
        return cachedPlayers.get(player);
    }

    public static boolean playerHasStarItemInCache(Player player) {
        return StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().containsKey(player);
    }

    public static boolean playerHasStarItem(Player player, StarItem starItem) {
        if(!playerHasStarItemInCache(player)) return false;
        return getStarItemFromCache(player).contains(starItem);
    }

    public static boolean playerHasStarItem(Player player, String starItemString) {
        StarItem starItem = StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID(starItemString);
        if(starItem == null) return false;
        if(!playerHasStarItem(player, starItem)) return false;
        return getStarItemFromCache(player).contains(starItem);
    }

    public static boolean isStarItemExtractor(ItemStack itemStack) {
        if(itemStack == null) return false;
        if(itemStack.getType() == Material.AIR) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return false;
        return nbtItem.getString("crankedCustomItem").equals("starItemExtractor");
    }

    public static ItemStack buildGoldenKnife() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_SWORD);
        itemBuilder.setDurability((short) 31);
        itemBuilder.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1000);
        itemBuilder.setName("&8» &6&lThe Golden Knife &8«");
        itemBuilder.setLore(
                "",
                "&fVanquish the soul of anything that",
                "&fyou strike, in a fair exchange for",
                "&fthis divine blade.",
                "",
                "&7&oThis item is Unrepairable"
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "goldenKnife");
        return nbtItem.getItem();
    }

    public static ItemStack buildHook() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_HOE,  "&8» &b&lThe Diamond Hook &8«");
        itemBuilder.addEnchantment(Enchantment.DAMAGE_ALL, 5);
        itemBuilder.addEnchantment(Enchantment.DURABILITY, 3);
        return HookUtils.applyHookData(itemBuilder.colorize().build());
    }

    public static boolean isGoldenKnife(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equals("goldenKnife");
    }

    public static boolean isDeathNote(ItemStack itemStack) {
        if(ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equals("deathNote");
    }

    public static void addItemToStarItemsUI(ItemStack itemStack) {
        StarItemsPlugin.getInstance().getStarItemsInventory().getUI().addItem(new GuiItem(itemStack, event -> {
            if(event.getWhoClicked().hasPermission("cranked.admin"))  {
                event.getWhoClicked().getInventory().addItem(event.getCurrentItem().clone());
            }
        }));
    }

    public static StarItemsInventory getStarItemsUI() {
        return StarItemsPlugin.getInstance().getStarItemsInventory();
    }


    public static ItemStack buildDeathNote() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.PAPER);
        itemBuilder.setName("&8» &8&lDeath Note &8«");
        itemBuilder.setLore(
                "",
                "&7One death granted from the shingami world.",
                "",
                "&fChoose the player you wish to",
                "&fvanquish by typing their name",
                "&fafter using this divine note.",
                "",
                "&7&oThis item has ONE use."
        );
        NBTItem nbtItem = new NBTItem(itemBuilder.colorize().build());
        nbtItem.setString("crankedCustomItem", "deathNote");
        return nbtItem.getItem();
    }
}
