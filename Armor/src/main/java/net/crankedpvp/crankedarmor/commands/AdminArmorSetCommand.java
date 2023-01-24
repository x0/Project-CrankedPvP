package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.inventory.ArmorSetsInventory;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.language.LanguageHandler;
import net.crankedpvp.crankedarmor.struct.*;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedarmor.struct.config.ArmorConfigManager;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.GodsetUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Command("ca")
@Alias({"sets", "na", "crankedarmor", "armorset", "armorsets"})
public class AdminArmorSetCommand extends CommandBase {

    private final ArmorConfigManager armorConfigManager;
    private final LanguageHandler languageHandler;

    public AdminArmorSetCommand(CrankedArmor plugin) {
        this.armorConfigManager = plugin.getArmorConfigManager();
        this.languageHandler = plugin.getLanguageHandler();
    }

    @Default
    public void mainCommand(CommandSender sender)  {
        if(sender.hasPermission("cranked.admin")) {
            Language.ADMIN_COMMAND_HELP.send(sender);
            return;
        }

        Player player = (Player)sender;

        ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
        armorSetsInventory.getUI().open(player);
    }

    @SubCommand("sets")
    @Alias("view")
    public void setsCommand(CommandSender sender) {
        if(!(sender instanceof Player)) return;
        Player player = (Player)sender;
        ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
        armorSetsInventory.getUI().open(player);
    }

    @SubCommand("hook")
    @WrongUsage("&cUsage: /ca hook <type> [player]")
    @Permission("cranked.admin")
    public void hookCommand(final CommandSender commandSender, @Completion("#sets") final ArmorSet armorSet, @Completion("#players") @Optional Player player) {
        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        if(!(armorSet instanceof Weapon)) {
            commandSender.sendMessage(CC.translate("&3&lSets &8➥ &cThis armor set has no weapon(s) attached"));
            return;
        }

        if (player == null && commandSender instanceof Player) {
            player = (Player) commandSender;
        }

        if (player != null) {
            player.getInventory().addItem(armorSet.tryBuildHook());
        }
    }

    @SubCommand("ehook")
    @WrongUsage("&cUsage: /ca ehook <type> [player]")
    @Permission("cranked.admin")
    public void ehookCommand(final CommandSender commandSender, @Completion("#sets") final ArmorSet armorSet, @Completion("#players") @Optional Player player) {
        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        if(!(armorSet instanceof Weapon)) {
            commandSender.sendMessage(CC.translate("&3&lSets &8➥ &cThis armor set has no weapon(s) attached"));
            return;
        }

        if (player == null && commandSender instanceof Player) {
            player = (Player) commandSender;
        }

        if (player != null) {
            player.getInventory().addItem(this.applyEnchants(armorSet.tryBuildHook(), false));
        }
    }

    @SubCommand("weapon")
    @Alias({"sword", "axe", "bow"})
    @WrongUsage("&cUsage: /ca weapon <type> [player]")
    @Permission("cranked.admin")
    public void weaponCommand(final CommandSender commandSender, @Completion("#sets") final ArmorSet armorSet, @Completion("#players") @Optional Player player) {
        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        if(!(armorSet instanceof Weapon)) {
            commandSender.sendMessage(CC.translate("&3&lSets &8➥ &cThis armor set has no weapon(s) attached"));
            return;
        }

        if (player == null && commandSender instanceof Player) {
            player = (Player) commandSender;
        }

        if (player != null) {
            player.getInventory().addItem(this.getWeaponFromSet(armorSet));
        }
    }


    @SubCommand("eweapon")
    @Alias({"esword", "eaxe", "ebow"})
    @WrongUsage("&cUsage: /ca eweapon <type> [player]")
    @Permission("cranked.admin")
    public void enchantedWeaponCommand(final CommandSender commandSender, @Completion("#sets") final ArmorSet armorSet, @Optional @Completion("#players") Player player) {
        if (player == null && commandSender instanceof Player) {
            player = (Player) commandSender;
        }
        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        if(!(armorSet instanceof Weapon)) {
            commandSender.sendMessage(CC.translate("&3&lSets &8➥ &cThis armor set has no weapon(s) attached"));
            return;
        }


        if (player != null) {
            player.getInventory().addItem(applyEnchants(this.getWeaponFromSet(armorSet), false));
        }
    }


    /*
    @SubCommand("eweapon")
    @WrongUsage("&cUsage: /ca eweapon <type> <player> [random-level-enchantments]")
    @Permission("cranked.admin")
    public void enchantedWeaponCommand(final CommandSender commandSender, @Completion("#sets") final ArmorSet armorSet, @Completion("#players") Player player, @Completion("#boolean") @Optional Boolean random) {
        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        if(!(armorSet instanceof Weapon)) {
            commandSender.sendMessage(CC.translate("&3&lSets &8➥ &cThis armor set has no weapon(s) attached"));
            return;
        }

        if (player == null && commandSender instanceof Player) {
            player = (Player) commandSender;
        }

        if (player != null) {
            boolean finalRandom = random != null && random;
            player.getInventory().addItem(applyEnchants(this.getWeaponFromSet(armorSet), finalRandom));
        }
    }

     */

    private ItemStack getWeaponFromSet(ArmorSet armorSet) {
        if(!(armorSet instanceof Weapon)) {
            return armorSet.applyData(armorSet.getArmorSet().get(ThreadLocalRandom.current().nextInt(4)));
        } else {
            if(armorSet instanceof Sword) {
                return armorSet.tryBuildSword();
            } else if(armorSet instanceof Axe) {
                return armorSet.tryBuildAxe();
            } else if(armorSet instanceof Bow) {
                return armorSet.tryBuildBow();
            }
        }
        return null;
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
    @WrongUsage("&cUsage: /ca eset <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void enchantedSetCommand(CommandSender commandSender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        List<ItemStack> items = armorSet.getSetItemsWithData()
                .stream()
                .map(item -> applyEnchants(item, false))
                .collect(Collectors.toList());

        if (player != null) {
            items.forEach(itemStack -> player.getInventory().addItem(itemStack));
            return;
        }

        if (commandSender instanceof Player) {
            Player sender = (Player) commandSender;
            items.forEach(itemStack -> sender.getInventory().addItem(itemStack));
        }
    }

    /*
    @SubCommand("eset")
    @Alias("enchantedset")
    @WrongUsage("&cUsage: /ca eset <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void enchantedSetCommand(CommandSender commandSender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") Player player, @Completion("#boolean") @Optional Boolean random) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        boolean finalRandom = random != null && random;

        List<ItemStack> items = armorSet.getSetItemsWithData()
                .stream()
                .map(item -> applyEnchants(item, finalRandom))
                .collect(Collectors.toList());

        if (player != null) {
            items.forEach(itemStack -> player.getInventory().addItem(itemStack));
            return;
        }

        if (commandSender instanceof Player) {
            Player sender = (Player) commandSender;
            items.forEach(itemStack -> sender.getInventory().addItem(itemStack));
        }
    }

     */

    @SubCommand("lootbox")
    @WrongUsage("&cUsage: /ca lootbox <armorset> [player]")
    @Permission("cranked.admin")
    public void lootboxCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if(player == null) player = (Player) sender;

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        armorSet.givePlayerArmorSetLootbox(player, false, false);
    }

    @SubCommand("elootbox")
    @Alias("enchantedlootbox")
    @WrongUsage("&cUsage: /ca elootbox <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void elootboxCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSetLootbox(player, true, false);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSetLootbox((Player) sender, true, false);
        }
    }

    /*
    @SubCommand("elootbox")
    @Alias("enchantedlootbox")
    @WrongUsage("&cUsage: /ca elootbox <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void lootboxCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") Player player, @Completion("#boolean") @Optional Boolean random) {

        if(random == null) random = false;

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSetLootbox(player, true, random);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSetLootbox((Player) sender, true, random);
        }
    }

     */

    @SubCommand("bundle")
    @WrongUsage("&cUsage: /ca bundle <armorset> [player]")
    @Permission("cranked.admin")
    public void bundleCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if(player == null) player = (Player) sender;

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        armorSet.givePlayerArmorSetBundle(player, false, false);
    }

    @SubCommand("ebundle")
    @Alias("enchantedbundle")
    @WrongUsage("&cUsage: /ca ebundle <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void ebundleCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSetBundle(player, true, false);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSetBundle((Player) sender, true, false);
        }
    }
/*
    @SubCommand("ebundle")
    @Alias("enchantedbundle")
    @WrongUsage("&cUsage: /ca ebundle <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void bundleCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") Player player, @Completion("#boolean") @Optional Boolean random) {

        if(random == null) random = false;

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerArmorSetBundle(player, true, random);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerArmorSetBundle((Player) sender, true, random);
        }
    }

 */

    @SubCommand("heroicarmor")
    @WrongUsage("&cUsage: /ca heroicarmor <armorset> <chance> [player]")
    @Permission("cranked.admin")
    public void heroicCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#range:1-100") final Integer chance, @Optional @Completion("#players") Player player) {

        if(player == null) player = (Player) sender;

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if(!(armorSet instanceof Heroic)) {
            SoundUtils.tryPlayErrorSound(player);
            player.sendMessage(CC.translate("&cThis set can not be heroicified"));
            return;
        }

        player.getInventory().addItem(armorSet.buildHeroicArmorUpgrade(chance));
        player.playSound(player.getLocation(), Sound.LAVA_POP, 2.0f, 2.0f);
        player.sendMessage(CC.translate("&aReceived heroic upgrade for " + armorSet.getNameWithColor() + " &aset"));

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

    private ItemStack applyEnchants(ItemStack itemStack, boolean random) {
        EnchantRegister enchantRegister = CrankedEnchants.getInstance().getEnchantRegister();
        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(itemStack);

        for(String enchantName : GodsetUtils.enchantments.get(itemStack.getType().name().split("_")[1].toLowerCase())) {
            Enchantment enchantment = enchantRegister.getEnchantmentFromID(enchantName);
            int level = random ? enchantment.getRandomLevel() : enchantment.getMax();
            enchantedItemBuilder.addEnchantment(enchantment, level);
        }

        enchantedItemBuilder.sortEnchantLore();
        enchantedItemBuilder.setProtected(true);

        return enchantedItemBuilder.build();
    }
}
