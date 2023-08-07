package net.crankedpvp.grindingsword.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.grindingsword.GrindingSwordPlugin;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.struct.Enchant;
import net.crankedpvp.grindingsword.struct.EnchantRegister;
import net.crankedpvp.grindingsword.struct.GrindingSword;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.shards.data.ShardsUser;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GrindingSwordInventory {

    private final Gui grindingSwordInventory;
    private final GrindingSword grindingSword;
    private final EnchantRegister enchantRegister;

    public Gui getUI() {
        return this.grindingSwordInventory;
    }

    public GrindingSwordInventory(ItemStack itemStack) {
        this.enchantRegister = GrindingSwordPlugin.getInstance().getEnchantRegister();
        this.grindingSword = new GrindingSword(itemStack);
        this.grindingSwordInventory = new Gui(3, "Grinding Sword");
        this.grindingSwordInventory.setDefaultClickAction(event -> event.setCancelled(true));


        this.addEnchantsToInventory();
    }

    private void addEnchantsToInventory() {
        for(Enchant enchant : this.enchantRegister.getEnchants()) {
            this.addEnchantToInventory(enchant);
        }
    }

    private void addEnchantToInventory(Enchant enchant) {
        List<String> lore = new ArrayList<>(Arrays.asList(enchant.getGuiLore()));
        lore.add("");
        lore.add("&7Current Level: " + this.grindingSword.getEnchantLevel(enchant) + "&f/&7" + enchant.getMaxLevel());
        lore.add("");
        int cost = this.grindingSword.getEnchantLevel(enchant) >= enchant.getMaxLevel() ? 0 : enchant.getPrices()[this.grindingSword.getEnchantLevel(enchant)];
        lore.add("&b&lCOST &f" + cost + " Shards");
        ItemStack itemStack = new ItemBuilder(enchant.getGuiMaterial(), enchant.getGuiName(), lore).colorize().build();
        this.grindingSwordInventory.updateItem(enchant.getGuiPosition(), new GuiItem(itemStack, event -> {
            if(this.grindingSword.getEnchantLevel(enchant) >= enchant.getMaxLevel()) return;
            Player player = (Player) event.getWhoClicked();
            ShardsUser shardsUser = ShardsAPI.getShardsUser(player);
            if(!shardsUser.canAfford(cost)) {
            //if(!XPUtils.hasEnoughExperience(player, cost)) {
                player.sendMessage(CC.translate("&6&lGrinding &8" + Arrow.arrow() + " &cYou are missing " + (cost - shardsUser.getBalance()) + " shards"));
                SoundUtils.tryPlayErrorSound(player);
                return;
            }

            shardsUser.removeShards(cost);
            //XPUtils.removeExperience(player, cost);
            player.sendMessage(CC.translate("&6&lGrinding &8" + Arrow.arrow() + " &aYour " + StringUtils.fixName(enchant.getId()) + " enchant has been upgraded"));
            SoundUtils.tryPlaySuccessSound(player);
            this.grindingSword.upgradeEnchant(enchant);
            this.addEnchantToInventory(enchant);
            player.setItemInHand(this.grindingSword.buildNewSword());
            //this.grindingSwordInventory.update();

            CacheStorage cacheStorage = CacheStorage.getCacheStorage();
            cacheStorage.putPlayerInCache(player, this.grindingSword);
        }));
    }

}
