package net.crankedpvp.underworld.struct.levels;

import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.utils.WaveSpawnerUtils;

public class UnderworldLevelManager extends NewSaveLoadManager<Integer, UnderworldLevel> {

    public UnderworldLevelManager() {
        super(UnderworldPlugin.getInstance(), UnderworldPlugin.getInstance().getGson(), "/level-data", UnderworldLevel.class);
        this.initLevels();
    }

    private void initLevels() {
        if (this.getCacheKeys().size() != 100) {
            for (int i = 1; i < 101; i++) {
                this.addToCache(UnderworldLevel.builder()
                        .level(i)
                        .requiredExp((double) (i * 215))
                        .waveSpawnerTier(WaveSpawnerUtils.getTierFromLevel(i))
                        .reward(new UnderworldLevelRewards())
                        .build());
            }
        }
    }

    @Override
    public String serialize(Integer integer) {
        return String.valueOf(integer);
    }

    @Override
    public Integer deserialize(String s) {
        return Integer.parseInt(s);
    }
}
