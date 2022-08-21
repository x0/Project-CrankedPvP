package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.LivingEntity;

@Getter @Setter
@AllArgsConstructor
public class BossInfo {

    private final Boss boss;
    private final LivingEntity livingEntity;
    private BossPhase bossPhase;
}
