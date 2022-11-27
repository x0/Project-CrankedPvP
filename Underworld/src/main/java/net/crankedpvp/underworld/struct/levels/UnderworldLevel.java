package net.crankedpvp.underworld.struct.levels;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;

@Getter
@Builder
public class UnderworldLevel implements NewKeyToSave<Integer> {

    @NonNull
    private Integer level;

    @NonNull
    private Double requiredExp;

    @NonNull
    private final WaveSpawnerTier waveSpawnerTier;

    private UnderworldLevelRewards reward;

    public boolean hasReward() {
        return this.reward != null;
    }

    @Override
    public Integer getKey() {
        return this.level;
    }

    @Override
    public void setKey(Integer integer) {
        this.level = integer;
    }
}
