package net.crankedpvp.underworld.listeners;

import com.lunarclient.bukkitapi.LunarClientAPI;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketCooldown;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.items.HealingGemBuilder;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.player.HealingGemCooldown;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.utils.UnderworldUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.*;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static net.crankedpvp.underworld.utils.WaveSpawnerUtils.getTierFromLevel;

public class UnderworldPlayerListeners implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;
    private final ConfigManager config;

    public UnderworldPlayerListeners(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
        this.config = plugin.getConfigManager();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (this.underworldPlayerManager.getCacheKeys().contains(event.getPlayer().getUniqueId())) return;
        this.underworldPlayerManager.getOrCreate(event.getPlayer());
    }

    @EventHandler
    public void onPlayerInteractWithHealingGem(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        Player player = event.getPlayer();

        if (!UnderworldUtils.isHealingGem(player.getItemInHand())) return;

        event.setCancelled(true);

        if (CooldownUtils.isCooldownActive(player, HealingGemCooldown.COOLDOWN_NAME)) {
            player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Your &cDraculas Lifesteal &7is on cooldown for another &c" + CooldownUtils.getFormattedCooldown(player, HealingGemCooldown.COOLDOWN_NAME) + "&7."));
            return;
        }

        HealingGemBuilder healingGemBuilder = new HealingGemBuilder(player.getItemInHand());
        CrankedUtils.getInstance().getDamageHandler().healEntity(player, healingGemBuilder.getHealAmount(), "HealingGem");
        player.getWorld().playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 1.0f, 1.0f);
        player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Your &cDraculas Lifesteal &7has &chealed &7you by &c" + healingGemBuilder.getHealAmount() + " ❤"));

        new ParticleBuilder(ParticleEffect.HEART, player.getLocation().add(0, 1.5, 0))
                .setAmount(200)
                .setSpeed(0.1f)
                .display(player);

        CooldownUtils.registerCooldown(player, new HealingGemCooldown(healingGemBuilder.getCooldown()));
        LunarClientAPI.getInstance().sendPacket(player, new LCPacketCooldown("draculaslifesteal", TimeUnit.SECONDS.toMillis(healingGemBuilder.getCooldown()), Material.SKULL_ITEM.getId()));
    }

    @EventHandler
    public void onPlayerAttackMobWithHealingGem(EntityDamageByEntityEvent event) {
        if(event.getEntity() instanceof Player && !(event.getEntity() instanceof LivingEntity)) return;
        if(!(event.getDamager() instanceof Player)) return;
        Player player = ((Player) event.getDamager());
        if (!player.getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(event.getEntity());
        if(boss == null) return;
        if (!(boss instanceof UnderworldBoss)) return;

        if (!UnderworldUtils.isHealingGem(player.getItemInHand())) return;

        if (CooldownUtils.isCooldownActive(player, HealingGemCooldown.COOLDOWN_NAME)) {
            player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Your &cDraculas Lifesteal &7is on cooldown for another &c" + CooldownUtils.getFormattedCooldown(player, HealingGemCooldown.COOLDOWN_NAME) + "&7."));
            return;
        }

        HealingGemBuilder healingGemBuilder = new HealingGemBuilder(player.getItemInHand());
        CrankedUtils.getInstance().getDamageHandler().healEntity(player, healingGemBuilder.getHealAmount() >> 1, "HealingGem");
        LivingEntity bossEntity = (LivingEntity) event.getEntity();
        CrankedUtils.getInstance().getDamageHandler().damage(bossEntity, boss.getMaxHealth() / 2, "DraculaLifesteal");
        if(!bossEntity.isDead()) boss.updateBossDisplayNameAndHealthDisplay(bossEntity);
        player.getWorld().playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 1.0f, 1.0f);
        player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7Your &cDraculas Lifesteal &7has sucked &chalf &7of your opponents health and healed you slightly"));

        new ParticleBuilder(ParticleEffect.HEART, player.getLocation().add(0, 1.5, 0))
                .setAmount(200)
                .setSpeed(0.1f)
                .display(player);

        CooldownUtils.registerCooldown(player, new HealingGemCooldown(healingGemBuilder.getCooldown()));
        LunarClientAPI.getInstance().sendPacket(player, new LCPacketCooldown("draculaslifesteal", TimeUnit.SECONDS.toMillis(healingGemBuilder.getCooldown()), Material.SKULL_ITEM.getId()));
    }

    @EventHandler
    public void onPlayerChangeWorld(PlayerChangedWorldEvent event) {
        if (event.getFrom().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) {
            this.underworldPlayerManager.getOrCreate(event.getPlayer()).removeGear();
            PotionEffectUtils.clearPlayerEffects(event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerInteractWithArmorInHand(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;


        Player player = event.getPlayer();

        if (player.hasPermission("cranked.admin")) {
            return;
        }

        if (ItemUtils.isArmor(player.getItemInHand())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onCommandInUnderworld(PlayerCommandPreprocessEvent event) {
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        Player player = event.getPlayer();

        if (player.hasPermission("cranked.admin")) {
            return;
        }

        String command = event.getMessage().replace("/", "");
        List<String> whitelistedCommands = this.config.getConfig(ConfigManager.ConfigFile.SETTINGS).getConfigurationSection("underworld").getStringList("whitelisted-commands");
        List<String> blacklistedCommands = this.config.getConfig(ConfigManager.ConfigFile.SETTINGS).getConfigurationSection("underworld").getStringList("blacklisted-commands");

        if (blacklistedCommands.stream().anyMatch(command::equals)) {
            event.setCancelled(true);
            player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7That command is &cnot &7allowed while in the underworld."));
            return;
        }

        if (whitelistedCommands.stream().anyMatch(command::startsWith)) return;

        event.setCancelled(true);
        player.sendMessage(CC.translate("&c&lUnderworld &8➥ &7That command is &cnot &7allowed while in the underworld."));
    }

    @EventHandler
    public void onClickArmorAndSwordInUnderworld(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        if (!player.getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        if (player.hasPermission("cranked.admin")) return;

        if (event.getSlotType() == InventoryType.SlotType.ARMOR) {
            event.setCancelled(true);
            return;
        }

        if (event.getSlotType() == InventoryType.SlotType.QUICKBAR && (event.getSlot() == 0 || event.getSlot() == 8)) {
            event.setCancelled(true);
            return;
        }

        if (event.getAction() == InventoryAction.HOTBAR_SWAP && (event.getHotbarButton() == 0 || event.getHotbarButton() == 8)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDropItemInUnderworld(PlayerDropItemEvent event) {
        if (!event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;
        if (event.getPlayer().hasPermission("cranked.admin")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onPlayerDeathUpdateUnderworldBanTime(PlayerDeathEvent event) {
        if (!event.getEntity().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) return;

        event.getDrops().clear();

        /*if (event.getEntity().hasPermission("cranked.admin")) {
            event.getEntity().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You were &c&lNOT&r&7 banned from the underworld because you have the \"cranked.admin\" permission."));
            return;
        }*/

        //this.underworldPlayerManager.getOrCreate(event.getEntity()).updateBanTime();
        //event.getEntity().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You are now &cbanned&7 from the Underworld for &c" + TimeUtils.formatSeconds(UnderworldPlayer.BAN_LENGTH_IN_MS/1000) + "&7."));
    }

    @EventHandler
    public void onPlayerLevelUp(UnderworldPlayerLevelUpEvent event) {
        event.getUnderworldPlayer().setWaveSpawnerTier(getTierFromLevel(event.getUnderworldPlayer().getLevel()));
        if (!event.getUnderworldPlayer().isInUnderworld()) return;
        Player player = event.getUnderworldPlayer().getPlayer();
        event.getUnderworldPlayer().giveGear();
        PotionEffectUtils.bless(player);
        player.sendMessage(CC.translate("&4&lUnderworld &8" + Arrow.arrow() + "&7 You have leveled up! You are now &clevel " + event.getUnderworldPlayer().getLevel()));
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2f, 2f);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onJoinBless(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTaskLater(UnderworldPlugin.getInstance(), () -> {
            if (event.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME)) {
                PotionEffectUtils.bless(event.getPlayer());
            }
        }, 1L);
    }
}
