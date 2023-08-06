package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.inventories.EnchanterUI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedenchants.language.LanguageHandler;
import net.crankedpvp.crankedenchants.struct.cache.SoulTrackerCache;
import net.crankedpvp.crankedenchants.struct.config.ConfigManager;
import net.crankedpvp.crankedenchants.struct.config.EnchantConfigManager;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.items.*;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import me.mattstudios.mf.annotations.*;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;
import xyz.xenondevs.particle.data.texture.BlockTexture;

@Command("ce")
public class AdminEnchantsCommand extends CommandBase {

    private final ConfigManager configManager;
    private final EnchantConfigManager enchantConfigManager;
    private final LanguageHandler languageHandler;

    public AdminEnchantsCommand(CrankedEnchants plugin) {
        this.enchantConfigManager = plugin.getEnchantConfigManager();
        this.languageHandler = plugin.getLanguageHandler();
        this.configManager = plugin.getConfigManager();
    }

    @Default
    public void mainCommand(CommandSender sender)  {
        if (sender instanceof Player) {
            Player player = (Player) sender;

            if (player.hasPermission("cranked.admin")) {
                Language.NE_COMMAND_HELP.send(sender);
                return;
            }

            EnchanterUI enchanterUI = new EnchanterUI();
            enchanterUI.getEnchantersUI().open(player);
            return;
        }

        Language.NE_COMMAND_HELP.send(sender);
    }

    @SubCommand("book")
    @WrongUsage("&cUsage: /ce book <enchant> <level> [player]")
    @Permission("cranked.admin")
    public void bookCommand(CommandSender sender, @Completion("#enchants") Enchantment enchantment, Integer level, @Completion("#players") @Optional Player player) {

        if (enchantment == null) {
            Language.INVALID_ENCHANTMENT_NAME.send(sender);
            return;
        }

        if (level == null || level < 1 || level > enchantment.getMax()) {
            Language.INVALID_ENCHANTMENT_LEVEL.send(sender, s -> s.replace("{max}", String.valueOf(enchantment.getMax())));
            return;
        }

        ItemStack itemStack = new BookBuilder(enchantment, level)
                .setSuccessRate(100)
                .setDestroyRate(0)
                .build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("dust")
    @WrongUsage("&cUsage: /ce dust <tier> <percent> [player]")
    @Permission("cranked.admin")
    public void dustCommand(CommandSender sender, @Completion("#enum") EnchantTier tier, @Completion("#range:1-15") Integer percent, @Completion("#players") @Optional Player player) {
        if (tier == null) {
            return;
        }

        ItemStack itemStack = new DustBuilder(tier, percent).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("idust")
    @WrongUsage("&cUsage: /ce idust <tier> [player]")
    @Permission("cranked.admin")
    public void infernalDustCommand(CommandSender sender, @Completion("#enum") EnchantTier tier, @Completion("#players") @Optional Player player) {
        if (tier == null) {
            return;
        }

        ItemStack itemStack = new InfernalDustBuilder(tier).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("omniblackscroll")
    @Alias("obscroll")
    @WrongUsage("&cUsage: /ce omniblackscroll <percent> [player]")
    @Permission("cranked.admin")
    public void omniBlackScrollCommand(CommandSender sender, @Completion("#range:1-100") Integer percent, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new OmniBlackScrollBuilder(percent).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("blackscroll")
    @Alias("bscroll")
    @WrongUsage("&cUsage: /ce blackscroll <percent> [player]")
    @Permission("cranked.admin")
    public void blackScrollCommand(CommandSender sender, @Completion("#range:1-100") Integer percent, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new BlackScrollBuilder(percent).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("heroicblackscroll")
    @Alias({"hbscroll", "hblackscroll", "heroicbs", "heroicbscroll"})
    @WrongUsage("&cUsage: /ce heroicbs <percent> [player]")
    @Permission("cranked.admin")
    public void heroicBlackScrollCommand(CommandSender sender, @Completion("#range:1-100") Integer percent, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new HeroicBlackScrollBuilder(percent).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("soulgem")
    @Alias("sgem")
    @WrongUsage("&cUsage: /ce soulgem <souls> [player]")
    @Permission("cranked.admin")
    public void soulGemCommand(CommandSender sender, Integer souls, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new SoulGemBuilder(souls).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("orb")
    @Alias("eorb")
    @WrongUsage("&cUsage: /ce orb <slots> <success> <type> [player]")
    @Permission("cranked.admin")
    public void orbCommand(CommandSender sender, @Completion("#range:10-16") Integer slots, @Completion("#range:1-100") Integer success, @Completion("#enum") OrbBuilder.OrbType type, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new OrbBuilder(type, slots, success).build();

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("whitescroll")
    @Alias("wscroll")
    @WrongUsage("&cUsage: /ce whitescroll <amount> [player]")
    @Permission("cranked.admin")
    public void whiteScrollCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new WhiteScrollBuilder().build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("transmogscroll")
    @Alias({"tscroll", "transmog"})
    @WrongUsage("&cUsage: /ce transmogscroll <amount> [player]")
    @Permission("cranked.admin")
    public void transmogScrollCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new TransmogScrollBuilder().build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("randomizationscroll")
    @Alias({"rscroll"})
    @WrongUsage("&cUsage: /ce randomizationscroll <amount> <tier> [player]")
    @Permission("cranked.admin")
    public void randomizationScrollCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#enum") EnchantTier tier, @Completion("#players") @Optional Player player) {
        if (tier == null) {
            return;
        }

        ItemStack itemStack = new RandomizationScrollBuilder(tier).build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("nametag")
    @Alias("renametag")
    @WrongUsage("&cUsage: /ce nametag <amount> [player]")
    @Permission("cranked.admin")
    public void renameTagCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new ItemRenameTagBuilder().build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("soulpearl")
    @WrongUsage("&cUsage: /ce soulpearl <amount> [player]")
    @Permission("cranked.admin")
    public void soulPearlCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#players") @Optional Player player) {
        ItemStack itemStack = new SoulPearlBuilder().build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("soultracker")
    @WrongUsage("&cUsage: /ce soultracker <amount> <tier> [player]")
    @Permission("cranked.admin")
    public void soulTrackerCommand(CommandSender sender, @Completion("#range:1-64") Integer amount, @Completion("#enum") EnchantTier tier, @Completion("#players") @Optional Player player) {
        if (tier == null) {
            return;
        }

        ItemStack itemStack = new SoulTrackerBuilder(tier).build();

        itemStack.setAmount(amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("rbook")
    @Alias({"randombook", "randbook"})
    @WrongUsage("&cUsage: /ce rbook <tier> <amount> [player]")
    @Permission("cranked.admin")
    public void randomBookCommand(CommandSender sender, @Completion("#enum") EnchantTier tier, Integer amount, @Optional Player player) {

        if (amount == null) {
            amount = 1;
        }

        if (tier == null) {
            return;
        }

        ItemStack itemStack = EnchantTier.createMysteryBook(tier, amount);

        if (player != null) {
            player.getInventory().addItem(itemStack);
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), itemStack);
        }
    }

    @SubCommand("enchant")
    @Alias({"addenchant", "addenchantment"})
    @WrongUsage("&cUsage: /ce enchant <enchant> [level]")
    @Permission("cranked.admin")
    public void enchantCommand(Player sender, @Completion("#enchants") Enchantment enchantment, @Optional Integer level) {

        if (enchantment == null) {
            Language.INVALID_ENCHANTMENT_NAME.send(sender);
            return;
        }

        if (level == null) {
            level = enchantment.getMax();
        }

        if (level < 1) { // || level > enchantment.getMax()
            Language.INVALID_ENCHANTMENT_LEVEL.send(sender, s -> s.replace("{max}", String.valueOf(enchantment.getMax())));
            return;
        }

        if (sender.getItemInHand() == null || sender.getItemInHand().getType() == Material.AIR) {
            Language.EMPTY_HAND.send(sender);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(sender.getItemInHand());

        if (enchantedItemBuilder.hasEnchantment(enchantment)) {
            enchantedItemBuilder.removeEnchantment(enchantment);
        }

        enchantedItemBuilder.addEnchantment(enchantment, level);

        sender.setItemInHand(enchantedItemBuilder.build());
        sender.updateInventory();
    }

    @SubCommand("unenchant")
    @Alias({"removeenchant", "removeenchantment", "deenchant"})
    @WrongUsage("&cUsage: /ce unenchant <enchant>")
    @Permission("cranked.admin")
    public void unenchantCommand(Player sender, @Completion("#enchants") Enchantment enchantment) {

        if (sender.getItemInHand() == null || sender.getItemInHand().getType() == Material.AIR) {
            Language.EMPTY_HAND.send(sender);
            return;
        }

        EnchantedItemBuilder enchantedItemBuilder = new EnchantedItemBuilder(sender.getItemInHand());

        if (!enchantedItemBuilder.hasEnchantment(enchantment)) {
            return;
        }

        enchantedItemBuilder.removeEnchantment(enchantment);

        sender.setItemInHand(enchantedItemBuilder.build());
        sender.updateInventory();
    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        this.configManager.reloadFiles();
        this.languageHandler.load();
        this.enchantConfigManager.reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }

    @SubCommand("debug")
    @Permission("cranked.admin")
    public void debugCommand(Player sender) {
        for (Enchantment enchantment : CrankedEnchantsAPI.getEnchantments(sender)) {
            System.out.println(enchantment.getName());
        }
    }

    @SubCommand("particle")
    @Permission("cranked.admin")
    public void particleCommand(Player sender) {
        ParticleBuilder particle1 = new ParticleBuilder(ParticleEffect.BLOCK_DUST)
                .setParticleData(new BlockTexture(Material.DIAMOND_BLOCK))
                .setAmount(100)
                .setOffsetY(1)
                .setSpeed(0.15f);

        particle1.setLocation(sender.getLocation()).display(sender);

        SoulTrackerCache soulTrackerCache = CacheUtils.getSoulTrackerCache(sender);

        if (soulTrackerCache.isOnHarvestCooldown(sender)) {
            Language.SOUL_HARVEST_COOLDOWN.send(sender, str -> str
                    .replace("{player}", sender.getName())
                    .replace("{time}", TimeUtils.formatSeconds(soulTrackerCache.getSecondsLeftOnHarvestCooldown(sender)))
            );
            return;
        }

        soulTrackerCache.addHarvestCooldown(sender);
    }

    @SubCommand("test")
    @Permission("cranked.admin")
    public void testCommand(Player sender) {
        ItemStack itemStack = sender.getItemInHand();

        System.out.println(CrankedEnchantsAPI.itemHasEnchantment(itemStack, "gears"));
        System.out.println("level: " + CrankedEnchantsAPI.getEnchantmentLevelFromItem(itemStack, "gears"));
    }
}
