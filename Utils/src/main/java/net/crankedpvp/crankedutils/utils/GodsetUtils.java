package net.crankedpvp.crankedutils.utils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GodsetUtils {

    public final static Map<String, List<String>> enchantments = new HashMap<>();

    static {

        enchantments.put("boots", Arrays.asList(
                "enlighted",
                "rocketescape",
                "valor",
                "angelic",
                "tank",
                "armored",
                "poisoned",
                "metaphysical",
                "gears"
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
                "lucky"
        ));

        enchantments.put("chestplate", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "overload",
                "deathbringer",
                "leadership",
                "wither"
        ));

        enchantments.put("helmet", Arrays.asList(
                "enlighted",
                "valor",
                "angelic",
                "tank",
                "armored",
                "drunk",
                "deathgod",
                "implants",
                "endershift"
        ));

        enchantments.put("sword", Arrays.asList(
                "rage",
                "doublestrike",
                "divineimmolation",
                "enrage",
                "execute",
                "silence",
                "solitude",
                "lifesteal",
                "assassin"
        ));

        enchantments.put("axe", Arrays.asList(
                "rage",
                "bleed",
                "cleave",
                "barbarian",
                "devour",
                "insanity",
                "antigank",
                "silence",
                "solitude"
        ));

        enchantments.put("hoe", Arrays.asList(
                "rage",
                "bleed",
                "devour",
                "solitude",
                "execute",
                "enrage",
                "divineimmolation",
                "doublestrike",
                "silence"
        ));
    }
}



    /*
    static  {

        enchantments.put("boots", Arrays.asList(
                "abyss",
                "armored",
                "lifeessence",
                "angelic",
                "dodge",
                "metaphysical",
                "tank",
                "fearless",
                "reinforced",
                "speed"
        ));

        enchantments.put("leggings", Arrays.asList(
                "mirror",
                "rotanddecay",
                "armored",
                "deathbringer",
                "lifeessence",
                "dodge",
                "angelic",
                "tank",
                "platemail",
                "spiked"
        ));

        enchantments.put("chestplate", Arrays.asList(
                "fat",
                "armored",
                "diminish",
                "enlighted",
                "judgement",
                "lifeessence",
                "angelic",
                "backbone",
                "tank",
                "reinforced"
        ));

        enchantments.put("helmet", Arrays.asList(
                "cursedmark",
                "lucky",
                "armored",
                "drunk",
                "enlighted",
                "healthboost",
                "lifeessence",
                "angelic",
                "dodge",
                "tank"
        ));

        enchantments.put("sword", Arrays.asList(
                "rage",
                "crushing",
                "divineimmolation",
                "lifesteal",
                "silence",
                "eradicate",
                "petrify",
                "purge",
                "deathcurse",
                "iceaspect"
        ));

        enchantments.put("axe", Arrays.asList(
                "enforcer",
                "enrage",
                "dualwield",
                "assassin",
                "rage",
                "insanity",
                "execute",
                "crushing",
                "eradicate",
                "petrify"
        ));

        enchantments.put("hoe", Arrays.asList(
                "enforcer",
                "divineimmolation",
                "rage",
                "execute",
                "crushing",
                "silence",
                "assassin",
                "dualwield",
                "doublestrike",
                "cleave"
        ));
    }


     */
