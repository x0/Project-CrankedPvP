package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

@Getter @AllArgsConstructor
public enum DuelSetting {

    RISK_INVENTORY("Risk Inventory", Material.PAPER, "&b&lRisk Inventory", Arrays.asList("{enabled}", "")),
    ENDER_PEARLS("Ender Pearls", Material.ENDER_PEARL, "&5&lEnder Pearls", Arrays.asList("{enabled}", "")),
    GOLDEN_APPLES("Golden Apples", Material.GOLDEN_APPLE, "&e&lGolden Apples", Arrays.asList("{enabled}", "")),
    ;

    private final String settingName;
    private final Material displayMaterial;
    private final String displayName;
    private final List<String> displayLore;

}
