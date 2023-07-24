package net.crankedpvp.grindingsword.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;
import java.util.UUID;

@Getter @Setter @AllArgsConstructor
public class GrindingSword {

    private final UUID swordUUID;
    private final Map<Enchant, Integer> enchantLevelsMap;

    public int getEnchantLevel(Enchant enchant) {
        if(!hasEnchant(enchant)) return 0;
        return enchantLevelsMap.get(enchant);
    }

    public boolean hasEnchant(Enchant enchant) {
        return enchantLevelsMap.containsKey(enchant);
    }

    public void upgradeEnchant(Enchant enchant) {

    }
}
