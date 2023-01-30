package net.crankedpvp.customblocks.struct.impl;

import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.guis.AutoGrinderGui;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.CustomBlockType;
import net.crankedpvp.customblocks.struct.abilities.ActivateAble;
import net.crankedpvp.customblocks.struct.abilities.LevelAble;
import net.crankedpvp.customblocks.struct.abilities.TickAble;
import net.crankedpvp.customblocks.utils.config.ConfigManager;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class AutoGrinder extends CustomBlock implements LevelAble, TickAble, ActivateAble {
    private Integer exp;
    private Map<CrateKeyType, Integer> keys;
    private Integer level;
    private Long lastActivated;

    public AutoGrinder() {
        super(CustomBlockType.AUTO_GRINDER);
        this.level = 0;
        this.exp = 0;
        this.keys = new HashMap<>();
        this.lastActivated = 0L;
    }

    @SneakyThrows
    @Override
    public void onClick(Player clicker) {
        AutoGrinderGui autoGrinderGui = new AutoGrinderGui(clicker, this);
        autoGrinderGui.getGui().open(clicker);
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void setLevel(int lvl) {
        this.level = lvl;
    }

    @Override
    public void onTick() {
        if (!isActive()) return;
        double commonKeyChance = CustomBlocks.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getDouble("commonKeyChance") * 0.01 * level;
        double rareKeyChance = CustomBlocks.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getDouble("rareKeyChance") * 0.01 * level;
        double legendaryKeyChance = CustomBlocks.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getDouble("legendaryKeyChance") * 0.01 * level;

        int expPer = CustomBlocks.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("expPer") * level;
        exp += expPer;

        if (Math.random() < legendaryKeyChance) {
            if (keys.getOrDefault(CrateKeyType.LEGENDARY_KEY, 0) >= getMaxKeys(level)) return;
            addKey(CrateKeyType.LEGENDARY_KEY);
        } else if (Math.random() < rareKeyChance) {
            if (keys.getOrDefault(CrateKeyType.RARE_KEY, 0) >= getMaxKeys(level)) return;
            addKey(CrateKeyType.RARE_KEY);
        } else if (Math.random() < commonKeyChance) {
            if (keys.getOrDefault(CrateKeyType.COMMON_KEY, 0) >= getMaxKeys(level)) return;
            addKey(CrateKeyType.COMMON_KEY);
        }

    }

    @Override
    public boolean isActive() {
        return System.currentTimeMillis() < lastActivated + 3600000;
    }

    @Override
    public void activate(Player player) {
        this.lastActivated = System.currentTimeMillis();
    }

    @Override
    public double getActivationPrice() {
        return CustomBlocks.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("autoGrinderActivationPrice");
    }

    @Override
    public void setLastActivated(long lastActivated) {
        this.lastActivated = lastActivated;
    }

    public void addKey(CrateKeyType type) {
        if (!keys.containsKey(type)) {
            keys.put(type, 1);
        } else {
            int current = keys.get(type);
            keys.put(type, current + 1);
        }
    }

    public void removeKey(CrateKeyType type) {
        keys.put(type, keys.get(type)-1);
    }


    public double getUpgradePrice(int currentLevel) {
        switch (currentLevel) {
            case 1:
                return 50000000;
            case 2:
                return 100000000;
            case 3:
                return 250000000;
            case 4:
                return 500000000;
            case 5:
                return 1000000000;
        }
        return 5000000;
    }

    public int getMaxKeys(int level) {
        switch (level) {
            case 1:
                return 512;
            case 2:
                return 1024;
            case 3:
                return 2048;
            case 4:
                return 3456;
            case 5:
                return 5504;
        }
        return 512;
    }

}
