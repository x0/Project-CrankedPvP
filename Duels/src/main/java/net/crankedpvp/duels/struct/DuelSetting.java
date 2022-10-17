package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

@Getter @AllArgsConstructor
public enum DuelSetting {

    RISK_INVENTORY("Risk Inventory", Material.PAPER, "&b&lRisk Inventory", Arrays.asList("&7Should your inventory be at", "&7risk in this duel?", "", "{enabled}"), false),
    ENDER_PEARLS("Ender Pearls", Material.ENDER_PEARL, "&5&lEnder Pearls", Arrays.asList("&7Should ender pearls be", "&7allowed in this duel?", "", "{enabled}"), true),
    GOLDEN_APPLES("Golden Apples", Material.GOLDEN_APPLE, "&e&lGolden Apples", Arrays.asList("&7Should golden apples be", "&7allowed in this duel?", "", "{enabled}"), true),
    DEATH_CERTIFICATES("Death Certificates", Material.PAPER, "&c&lDeath Certificates", Arrays.asList("&7Should the winner receive", "&7a death certificate from the", "&7loser in this duel?", "", "{enabled}"), true),
    POTIONS("Potions", Material.POTION, "&a&lPotions", Arrays.asList("&7Should potions be allowed", "&7in this duel?", "", "{enabled}"), true),
    FIX("Fix", Material.GOLD_HELMET, "&d&lFix", Arrays.asList("&7Should players be allowed to", "&7/fix their armor during the duel?", "", "{enabled}"), true),
    PETS("Pets", Material.SKULL_ITEM, "&e&lPets", Arrays.asList("&7Should players be allowed to", "&7bring inventory pets to the duel", "", "{enabled}"), true),
    FLY("Fly", Material.FEATHER, "&b&lFly", Arrays.asList("&7Should players be allowed to", "&7fly during the duel", "", "{enabled}"), false),
    FOOD_LOSS("Food Loss", Material.COOKED_BEEF, "&e&lFood Loss", Arrays.asList("&7Should players lose hunger", "&7during the duel?", "", "{enabled}"), false),
    HEALING("Healing", Material.GHAST_TEAR, "&c&lHealing", Arrays.asList("&7Should players be able to", "&7heal during the duel?", "", "{enabled}"), true),
    SOUL_GEMS("Soul Gems", Material.GHAST_TEAR, "&c&lSoul Gems", Arrays.asList("&7Should players be able to use", "&7soul gems during the duel?", "", "{enabled}"), true),
    BOWS("Bows", Material.BOW, "&6&lBows", Arrays.asList("&7Should players be able to use", "&7bows during the duel?", "", "{enabled}"), true),
    ARMOR("Armor", Material.DIAMOND_CHESTPLATE, "&b&lArmor", Arrays.asList("&7Should players be able to use", "&7armor during the duel?", "", "{enabled}"), true),
    WEAPONS("Weapons", Material.DIAMOND_SWORD, "&b&lWeapons", Arrays.asList("&7Should players be able to use", "&7weapons during the duel?", "", "{enabled}"), true),
    ;

    private final String settingName;
    private final Material displayMaterial;
    private final String displayName;
    private final List<String> displayLore;
    private final boolean defaultSetting;

}
