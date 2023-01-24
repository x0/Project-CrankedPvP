package net.crankedpvp.crankedarmor.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.inventory.ArmorSetsInventory;
import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.language.LanguageHandler;
import net.crankedpvp.crankedarmor.listeners.HeroicUpgradeListener;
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

@Command("hca")
@Alias({"heroicarmor", "hsets", "hna", "hcrankedarmor", "harmorset", "harmorsets"})
public class HeroicArmorSetCommand extends CommandBase {

    private final ArmorConfigManager armorConfigManager;
    private final LanguageHandler languageHandler;

    public HeroicArmorSetCommand(CrankedArmor plugin) {
        this.armorConfigManager = plugin.getArmorConfigManager();
        this.languageHandler = plugin.getLanguageHandler();
    }

    @Default
    public void mainCommand(CommandSender sender)  {
        if(sender.hasPermission("cranked.admin")) {
            Language.ADMIN_COMMAND_HEROIC_HELP.send(sender);
            return;
        }

        Player player = (Player)sender;

        ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
        armorSetsInventory.getUI().open(player);
    }

    @SubCommand("armorupgrade")
    @Alias({"au"})
    @WrongUsage("&cUsage: /hca armorupgrade <armorset> <chance> [player]")
    @Permission("cranked.admin")
    public void heroicUpgradeCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#range:1-100") final Integer chance, @Optional @Completion("#players") Player player) {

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

    @SubCommand("weaponupgrade")
    @WrongUsage("&cUsage: /hca weaponupgrade <armorset> <chance> [player]")
    @Permission("cranked.admin")
    public void heroicWeaponUpgradeCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#range:1-100") final Integer chance, @Optional @Completion("#players") Player player) {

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

        player.getInventory().addItem(armorSet.buildHeroicWeaponUpgrade(chance));
        player.playSound(player.getLocation(), Sound.LAVA_POP, 2.0f, 2.0f);
        player.sendMessage(CC.translate("&aReceived heroic upgrade for " + armorSet.getNameWithColor() + " &aweapon"));

    }

    @SubCommand("hookupgrade")
    @WrongUsage("&cUsage: /hca hookupgrade <armorset> <chance> [player]")
    @Permission("cranked.admin")
    public void heroicHookUpgradeCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#range:1-100") final Integer chance, @Optional @Completion("#players") Player player) {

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

        player.getInventory().addItem(armorSet.buildHeroicHookUpgrade(chance));
        player.playSound(player.getLocation(), Sound.LAVA_POP, 2.0f, 2.0f);
        player.sendMessage(CC.translate("&aReceived heroic upgrade for " + armorSet.getNameWithColor() + " &ahook"));

    }


    @SubCommand("hook")
    @WrongUsage("&cUsage: /hca hook <type> [player]")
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
            player.getInventory().addItem(CrankedArmorAPI.heroifyHook(armorSet.tryBuildHook(), armorSet));
        }
    }

    @SubCommand("ehook")
    @WrongUsage("&cUsage: /hca ehook <type> [player]")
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
            player.getInventory().addItem(this.applyEnchants(CrankedArmorAPI.heroifyHook(armorSet.tryBuildHook(), armorSet), false));
        }
    }

    @SubCommand("weapon")
    @Alias({"sword", "axe", "bow"})
    @WrongUsage("&cUsage: /hca weapon <type> [player]")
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
            player.getInventory().addItem(CrankedArmorAPI.heroifyWeapon(this.getWeaponFromSet(armorSet), armorSet));
        }
    }

    @SubCommand("eweapon")
    @Alias({"esword", "eaxe", "ebow"})
    @WrongUsage("&cUsage: /hca eweapon <type> [player]")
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
            player.getInventory().addItem(applyEnchants(CrankedArmorAPI.heroifyWeapon(this.getWeaponFromSet(armorSet), armorSet), false));
        }
    }



    @SubCommand("set")
    @WrongUsage("&cUsage: /hca set <armorset> [player]")
    @Permission("cranked.admin")
    public void setCommand(CommandSender sender, @Completion("#sets") ArmorSet armorSet, @Completion("#players") @Optional Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(sender);
            return;
        }

        if (player != null) {
            armorSet.givePlayerHeroifiedArmorSet(player);
            return;
        }

        if (sender instanceof Player) {
            armorSet.givePlayerHeroifiedArmorSet((Player) sender);
        }
    }

    @SubCommand("eset")
    @Alias("enchantedset")
    @WrongUsage("&cUsage: /hca eset <armorset> <player> [random]")
    @Permission("cranked.admin")
    public void enchantedSetCommand(CommandSender commandSender, @Completion("#sets") ArmorSet armorSet, @Optional @Completion("#players") Player player) {

        if (armorSet == null) {
            Language.INVALID_ARMOR_SET.send(commandSender);
            return;
        }

        List<ItemStack> items = armorSet.getSetItemsWithData()
                .stream()
                .map(itemStack -> CrankedArmorAPI.heroifyArmor(itemStack, armorSet))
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
