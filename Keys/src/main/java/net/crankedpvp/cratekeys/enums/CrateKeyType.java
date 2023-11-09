package net.crankedpvp.cratekeys.enums;


import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;

public enum CrateKeyType {

    ABYSS_KEY("Abyss", "&c", ""),
    MYTHIC_KEY("Mythic", "&e", ""),
    SEASON_KEY("Winter", "&b", "&3");

    @Getter
    private final String name;
    @Getter
    private final String prefix;
    private final String prefix2;

    CrateKeyType(String name, String prefix, String prefix2) {
        this.name = name;
        this.prefix = CC.translate(prefix);
        this.prefix2 = CC.translate(prefix2);

    }

    public String getPrefixedName() {
        if (this == SEASON_KEY) {
            StringBuilder prefix = new StringBuilder();
            boolean color = true;
            String currentColor;
            for (String letter : this.getName().split("")) {
                if (color) {
                    currentColor = this.prefix;
                    color = false;
                } else {
                    currentColor = this.prefix2;
                    color = true;
                }
                currentColor += "&l";
                prefix.append(currentColor).append(letter);
            }
            return CC.translate(prefix  + "&r&l" + " &f&lCrate Key");
        } else {
            return CC.translate(getPrefix() + CC.Bold + getName() + " &f&lCrate Key");
        }
    }
}
