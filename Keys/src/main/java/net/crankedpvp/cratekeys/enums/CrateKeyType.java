package net.crankedpvp.cratekeys.enums;


import net.crankedpvp.crankedutils.utils.CC;

public enum CrateKeyType {
    COMMON_KEY("Common", "&7", ""),
    RARE_KEY("Rare", "&b", ""),
    LEGENDARY_KEY("Legendary", "&6", ""),
    MYTHIC_KEY("Mythic", "&e", ""),
    SEASON_KEY("Autumn", "&6", "&2"),
    BOSS_KEY("Boss", "&4", "");
    private final String name;

    private final String prefix;

    private final String prefix2;

    CrateKeyType(String name, String prefix, String prefix2) {
        this.name = name;
        this.prefix = CC.translate(prefix);
        this.prefix2 = CC.translate(prefix2);

    }

    public String getName() {
        return this.name;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getPrefixedName() {
        if (this == SEASON_KEY) {
            StringBuilder prefix = new StringBuilder();
            boolean color = true;
            String currentColor;
            for (String letter : this.getName().split("")) {
                letter = letter.toUpperCase();
                if (color) {
                    currentColor = this.prefix;
                    color = false;
                } else {
                    currentColor = this.prefix2;
                    color = true;
                }
                currentColor += "&l&n";
                prefix.append(currentColor).append(letter);
            }
            return CC.translate(prefix  + "&r&l" + " &f&lCrate Key");
        } else {
            return CC.translate(getPrefix() + CC.Bold + getName() + " &f&lCrate Key");
        }
    }
}
