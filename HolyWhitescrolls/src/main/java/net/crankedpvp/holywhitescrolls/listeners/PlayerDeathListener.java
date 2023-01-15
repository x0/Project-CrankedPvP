package net.crankedpvp.holywhitescrolls.listeners;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.arcade.ArcadeAPI;
import net.crankedpvp.crankedmasks.CrankedMasks;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollAPI;
import net.crankedpvp.holywhitescrolls.HolyWhitescrollsPlugin;
import net.crankedpvp.staritems.StarItemsAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerDeathListener implements Listener {

    private final HolyWhitescrollsPlugin plugin;
    private List<String> disabledWorlds = new ArrayList<>();
    public PlayerDeathListener(HolyWhitescrollsPlugin plugin) {
        this.plugin = plugin;
        disabledWorlds.add("world_nether");
        disabledWorlds.add("world_duels");
        disabledWorlds.add(ArcadeAPI.WORLD_NAME);
    }

    private final List<ItemStack> negatedItems = new ArrayList<>();

    @EventHandler(priority = EventPriority.LOWEST)
    public void playerDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if (disabledWorlds.contains(event.getEntity().getWorld().getName())) return;
        final Player victim = event.getEntity();
        final Player attacker = event.getEntity().getKiller();

        this.negatedItems.clear();

        List<ItemStack> holiedItems = new ArrayList<>(event.getDrops())
                .stream()
                .filter(HolyWhitescrollAPI::hasHolyWhitescroll)
                .collect(Collectors.toList());
        if(holiedItems.isEmpty()) return;
        event.getDrops().removeAll(holiedItems);
        List<ItemStack> finalHoliedItems = holiedItems.stream().map(HolyWhitescrollAPI::removeHolyWhitescrollFromItem).collect(Collectors.toList());

        if(StarItemsAPI.playerHasStarItemInCache(attacker)) {
            if(StarItemsAPI.playerHasStarItem(attacker, "galacticvisor")) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() > 0.75) continue; //75% chance to negate
                    tryAddNegatedItem(attacker, itemStack, "&d&l[&5&lGalactic Visor&d&l]");
                }
            }
            else if(StarItemsAPI.playerHasStarItem(attacker, "gloopgetaway")) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() > 0.1) continue; //10% chance to negate
                    tryAddNegatedItem(attacker, itemStack, "&2&l[&a&lGloop Getaway&2&l]");
                }
            }
            else if(StarItemsAPI.playerHasStarItem(attacker, "goldeneyebandage")) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() > 0.15) continue; //15% chance to negate
                    tryAddNegatedItem(attacker, itemStack, "&e&l[&6&lGolden Eye Bandage&e&l]");
                }
            }
            else if(StarItemsAPI.playerHasStarItem(attacker, "olympus")) {
                for(ItemStack itemStack : finalHoliedItems) {
                    if(Math.random() > 0.66) continue; //66% chance to negate
                    tryAddNegatedItem(attacker, itemStack, "&b&l[&3&lOlympus&b&l]");
                }
            }

        }

        if(CrankedMasksAPI.hasMaskEquipped(attacker, CrankedMasks.getInstance().getMasksRegister().getMaskFromID("monopoly"))) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.33) continue; //33% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&3&l[&b&lMonopoly Mask&3&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "hellforge")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.15) continue; //15% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&c&l[&4&lHELLFORGE&c&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "christmashook")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.35) continue; // 35% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&f&l[&c&lCHRISTMAS HOOK&f&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "shigenjo")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.15) continue; //15% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&3&l[&b&lSHIJENGO&3&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "deathraze")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.075) continue; //7.5% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&b&l[&3&lDEATHRAZE&b&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "nanoblackreaper")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.065) continue; //6.5% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&5&l[&d&lNANOBLACK&5&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "shuanggou")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.35) continue; //35% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&4&l[&c&lS&f&lh&c&lu&f&la&c&ln&f&lg &c&lG&f&lo&c&lu&4&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "retribution")) {
            for(ItemStack itemStack : finalHoliedItems) {
                if(Math.random() > 0.1) continue; //10% chance to negate
                tryAddNegatedItem(attacker, itemStack, "&c&l[&c&lRETRIBUTION&c&l]");
            }
        }

        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "witchsforgery")) {
            for(ItemStack itemStack : finalHoliedItems) {
                tryAddNegatedItem(attacker, itemStack, "&5&l[&d&lWITCH'S FORGERY&5&l]");
            }
        }

        finalHoliedItems.removeAll(this.negatedItems);
        event.getDrops().addAll(this.negatedItems);

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            finalHoliedItems.forEach(itemStack -> {
                victim.getInventory().addItem(itemStack);
                victim.sendMessage(CC.translate("&a&l+ &6&l*HOLY* PROTECTION &8➥ " + itemStack.getItemMeta().getDisplayName()));
            });
            this.negatedItems.forEach(itemStack -> {
                victim.sendMessage(CC.translate("&c&l- *HOLY* NEGATED &8➥ " + itemStack.getItemMeta().getDisplayName()));
            });
        }, 1L);
    }

    private void tryAddNegatedItem(Player player, ItemStack itemStack, String reason) {
        if(this.negatedItems.contains(itemStack)) return;
        this.negatedItems.add(itemStack);
        player.sendMessage(CC.translate("&c&l+ *HOLY* NEGATION " + reason + " &8➥ " + itemStack.getItemMeta().getDisplayName()));
    }


}
