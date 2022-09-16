package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.language.LanguageHandler;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedarmor.struct.config.ArmorConfigManager;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.GodsetUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.stream.Collectors;

@Command("ca")
@Alias({"na, crankedarmor", "armorset"})
public class AdminArmorSetCommand extends CommandBase {

    private final ArmorConfigManager armorConfigManager;
    private final LanguageHandler languageHandler;

    public AdminArmorSetCommand(CrankedArmor plugin) {
        this.armorConfigManager = plugin.getArmorConfigManager();
        this.languageHandler = plugin.getLanguageHandler();
    }

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender)  {
        Language.ADMIN_COMMAND_HELP.send(sender);
    }

    @SubCommand("set")
    @WrongUsage("&cUsage: /ca set <armorset> [player]")
    @Permission("cranked.admin")
    public void setCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") @Optional Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSet(player);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSet((Player) sender);
        }
    }

    @SubCommand("eset")
    @Alias("enchantedset")
    @WrongUsage("&cUsage: /ca eset <armorset> [player]")
    @Permission("cranked.admin")
    public void enchantedSetCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") @Optional Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.getSetItemsWithData()
                    .stream()
                    .map(this::applyEnchants)
                    .collect(Collectors.toList())
                    .forEach(itemStack -> player.getInventory().addItem(itemStack));
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSet((Player) sender);
        }
    }

    @SubCommand("lootbox")
    @WrongUsage("&cUsage: /ca lootbox <armorset> [player]")
    @Permission("cranked.admin")
    public void lootboxCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") @Optional Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSetLootbox(player);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSetLootbox((Player) sender);
        }
    }

    @SubCommand("reload")
    @WrongUsage("&cUsage: /ca reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        this.languageHandler.load();
        this.armorConfigManager.reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }

    @SubCommand("debug")
    @WrongUsage("&cUsage: /ca debug")
    @Permission("cranked.admin")
    public void debugCommand(Player sender) {
        ArmorSetCache armorSetCache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(sender).getCache("armor_set");
        armorSetCache.getArmorSets().forEach((armorset, amount) -> {
            System.out.println(armorset.getID() + " -> " + amount);
        });
        try {
            System.out.println(CrankedArmorAPI.getCurrentArmorSet(sender).getID());
        } catch(Exception e) {
            System.out.println("No Armor Set");
        }
    }



    private ItemStack applyEnchants(ItemStack itemStack) {
        EnchantRegister enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        for(String enchantName : GodsetUtils.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            Enchantment enchantment = enchantRegister.getEnchantmentFromID(enchantName);
            enchantedItemBuilder.addEnchantment(enchantment, enchantment.getMax());
        }

        enchantedItemBuilder.sortEnchantLore();
        enchantedItemBuilder.setProtected(true);

        return enchantedItemBuilder.build();
    }
}
