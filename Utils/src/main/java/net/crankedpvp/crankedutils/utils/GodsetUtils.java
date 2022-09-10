package net.crankedpvp.crankedutils.utils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GodsetUtils {

    public final static Map<String, List<String>> enchantments = new HashMap<>();


    static  {

        enchantments.put("boots", Arrays.asList(
                "enlighted",
                "gears",
                "springs",
                "rocketescape",
                "valor",
                "angelic",
                "tank",
                "armored",
                "poisoned",
                "metaphysical"
        ));

        enchantments.put("leggings", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "cactus",
                "voodoo",
                "obsidianshield",
                "wither"
        ));

        enchantments.put("chestplate", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "overload",
                "deathbringer",
                "curse"
        ));

        enchantments.put("helmet", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "smokebomb",
                "drunk",
                "deathgod",
                "dodge",
                "implants",
                "endershift"
        ));

        enchantments.put("sword", Arrays.asList(
                "rage",
                "doublestrike",
                "divineimmolation",
                "enrage",
                "iceaspect",
                "dominate",
                "block",
                "assassin",
                "execute",
                "silence",
                "solitude",
                "lifesteal",
                "paralyze",
                "inversion"
        ));

        enchantments.put("axe", Arrays.asList(
                "rage",
                "bleed",
                "cleave",
                "hex"
        ));
    }
}
