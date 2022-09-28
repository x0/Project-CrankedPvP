package net.crankedpvp.underworld.struct.wavespawner;

import lombok.Builder;
import lombok.Getter;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;

@Getter
@Builder
public class BossToSpawn {

    @Builder.Default
    private int min = 1;
    @Builder.Default
    private int max = 3;

    public Boss boss;

    public static class BossToSpawnBuilder {

        public BossToSpawnBuilder boss(String bossID) {
            boss = BossRegister.getInstance().getBossFromID(bossID);
            return this;
        }
    }
}
